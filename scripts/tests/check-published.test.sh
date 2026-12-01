#!/usr/bin/env bash

# SPDX-FileCopyrightText: 2026 Xquik contributors
#
# SPDX-License-Identifier: Apache-2.0

set -euo pipefail

# shellcheck source=scripts/tests/support.sh
source "$(dirname -- "${BASH_SOURCE[0]}")/support.sh"

readonly note='### Use the fixed Jackson

```kotlin
implementation(platform("com.fasterxml.jackson:jackson-bom:2.22.3"))
```

```xml
<dependencyManagement></dependencyManagement>
```
'

write_readme() {
    write_file README.md <<EOF
# An SDK

## Install the SDK

\`\`\`kotlin
implementation("com.example:sdk:1.0.0")
\`\`\`

\`\`\`xml
<dependency></dependency>
\`\`\`

$1
## Scrape tweets with the client

\`\`\`kotlin
import example.Client;
Client.run();
\`\`\`

## Use coroutines

\`\`\`kotlin
Client.suspend();
\`\`\`

## Verify Maven signatures

\`\`\`sh
version=1.0.0
\`\`\`
EOF
}

prepare_published() {
    copy_file scripts/check-published
    cp -R "$tests_root/published" "$sandbox_repo/published"
    write_readme "${1-$note}"
    stub gradlew <<'EOF'
#!/bin/sh
echo "$*" >>"$FAKE_LOGS/gradlew"
cat "$2/build.gradle.kts" "$2/pom.xml" "$2/src/main/kotlin/ReadmeSearch.kt" "$2/src/main/kotlin/ReadmeCoroutines.kt" >>"$FAKE_LOGS/project"
version="${FAKE_JACKSON:-2.22.3}"
for name in core databind datatype-jdk8 datatype-jsr310 module-kotlin; do
    echo "JACKSON jackson-$name-$version.jar"
done
echo "REQUEST GET /api/v1/x/tweets/search?q=from%3ANASA&limit=10 "
echo "TWEET ${FAKE_TWEET:-4772c3bcc39f6520f09f9a80}"
echo "MONITOR 2026-11-30T10:00Z [tweet.new]"
echo "ERROR NotFoundException 404"
EOF
    fake curl <<'EOF'
#!/bin/sh
previous=""
for argument in "$@"; do
    [ "$previous" != "--output" ] || echo "Not the Maven archive." >"$argument"
    previous="$argument"
done
echo "$*" >>"$FAKE_LOGS/curl"
EOF
    commit_repo
}

test_the_customer_project_holds_the_lines_of_the_readme() {
    prepare_published

    run_in_repo scripts/check-published

    assert_contains "$(log_of project)" 'implementation("com.example:sdk:1.0.0")' "the Gradle build"
    assert_contains "$(log_of project)" 'implementation(platform("com.fasterxml.jackson:jackson-bom:2.22.3"))' "the Gradle build"
    assert_contains "$(log_of project)" "<dependencyManagement></dependencyManagement>" "the Maven build"
    assert_contains "$(log_of project)" "<dependency></dependency>" "the Maven build"
    assert_contains "$(log_of project)" "Client.run();" "the README program"
    assert_contains "$(log_of project)" "Client.suspend();" "the README coroutine program"
    assert_not_contains "$(log_of project)" "go here" "the marks"
}

test_an_archive_with_another_checksum_is_never_run() {
    prepare_published

    run_in_repo scripts/check-published

    assert_equal 1 "$run_status" "the exit code"
    assert_equal "The Maven 3.9.16 archive does not have the pinned SHA-512. Nothing in it was run." "$run_stderr" "stderr"
    assert_equal "" "$(temp_entries)" "the entries left in TMPDIR"
}

test_a_readme_without_the_note_stops_before_any_build() {
    prepare_published ""

    run_in_repo scripts/check-published

    assert_equal 1 "$run_status" "the exit code"
    assert_contains "$run_stderr" "README.md has no kotlin block 2 under its heading that starts with Install." "stderr"
    assert_equal "" "$(log_of gradlew)" "the Gradle calls"
}

test_a_readme_that_names_another_version_stops_before_any_build() {
    prepare_published
    sed -i.bak 's/^version=1.0.0$/version=0.9.9/' "$sandbox_repo/README.md"

    run_in_repo scripts/check-published

    assert_equal 1 "$run_status" "the exit code"
    assert_equal "README.md names version 0.9.9 in its signature commands, but its install line names 1.0.0. Make them equal, then rerun." "$run_stderr" "stderr"
    assert_equal "" "$(log_of gradlew)" "the Gradle calls"
}

test_a_jackson_note_for_another_version_stops_before_any_build() {
    prepare_published "Version 0.9.9 depends on Jackson 2.22.1.

$note"

    run_in_repo scripts/check-published

    assert_equal 1 "$run_status" "the exit code"
    assert_equal "README.md names version 0.9.9 in its Jackson note, but its install line names 1.0.0. Make them equal, then rerun." "$run_stderr" "stderr"
    assert_equal "" "$(log_of gradlew)" "the Gradle calls"
}

test_preparing_puts_the_readme_into_the_project_and_builds_nothing() {
    prepare_published

    run_in_repo scripts/check-published --prepare

    assert_equal 0 "$run_status" "the exit code"
    assert_contains "$(cat "$sandbox_repo/published/build.gradle.kts")" 'implementation("com.example:sdk:1.0.0")' "the Gradle build"
    assert_contains "$(cat "$sandbox_repo/published/src/main/kotlin/ReadmeSearch.kt")" "Client.run();" "the README program"
    assert_equal "" "$(log_of gradlew)$(log_of curl)" "the builds and downloads"
}

test_an_unknown_option_stops_with_the_usage_line() {
    prepare_published

    run_in_repo scripts/check-published --force

    assert_equal 2 "$run_status" "the exit code"
    assert_equal "Unknown option --force. Run scripts/check-published or scripts/check-published --prepare." "$run_stderr" "stderr"
}

test_a_build_that_resolves_another_jackson_fails() {
    prepare_published
    run_env+=("FAKE_JACKSON=2.22.1")

    run_in_repo scripts/check-published

    assert_equal 1 "$run_status" "the exit code"
    assert_equal "The customer project built with Gradle did not print JACKSON jackson-core-2.22.3.jar." "$run_stderr" "stderr"
    assert_equal "" "$(log_of curl)" "the downloads"
}

test_a_program_that_reads_another_text_fails() {
    prepare_published
    run_env+=("FAKE_TWEET=47723f3f65203f")

    run_in_repo scripts/check-published

    assert_equal 1 "$run_status" "the exit code"
    assert_equal "The customer project built with Gradle did not print TWEET 4772c3bcc39f6520f09f9a80." "$run_stderr" "stderr"
}

run_tests
