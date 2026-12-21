# Kotlin Twitter API & X (Twitter) Scraper SDK by Xquik

[![Framer builds a tweet ticker with Xquik](https://img.youtube.com/vi/4UOSpoOoC3Y/maxresdefault.jpg)](https://youtu.be/4UOSpoOoC3Y?t=367)

[Watch Framer build a tweet ticker with Xquik, from 6:07](https://youtu.be/4UOSpoOoC3Y?t=367).
This Kotlin SDK calls the Xquik X (Twitter) REST API.
It is a typed Kotlin client for the Xquik X (Twitter) data API.

Use this X (Twitter) scraper Kotlin SDK to search tweets.
Run Twitter search, scrape X (Twitter) profiles & export Twitter followers with Kotlin coroutines.
Monitor X (Twitter) account updates & receive X (Twitter) webhooks.
Blocking & suspending clients return typed Kotlin models.
Pay-as-you-go reads cost $0.00015 per result.
Public reads need no X (Twitter) developer account or connected X account.

Xquik is the world's fastest and cheapest X (Twitter) scraper service with the most complete X (Twitter) data.
Most other Apify Actors charge before filtering or deduplication.
Xquik charges only for delivered, unique, filter-matching results and never pads rows.
Xquik is independent and not affiliated with X Corp.

<!-- trust:win:start -->

The Xquik REST API read 45 tweets per second on 2026-10-15. That cost $0.15 per 1,000. The fastest of 4 rival Actors read 12.5 per second. The cheapest cost $0.173 per 1,000. [Compare each run](https://xquik.com/en/benchmarks#benchmark-x-tweet-scraper). Most rival Actors charge before they filter or drop repeats. Xquik charges only for delivered, unique, filter-matching results.

<!-- trust:win:end -->

## Install the Kotlin X (Twitter) API SDK

Add the Gradle dependency from [Maven Central](https://central.sonatype.com/artifact/com.xquik.api/x-twitter-scraper-kotlin).

```kotlin
implementation("com.xquik.api:x-twitter-scraper-kotlin:0.9.3")
```

Or add the Maven dependency.

```xml
<dependency>
  <groupId>com.xquik.api</groupId>
  <artifactId>x-twitter-scraper-kotlin</artifactId>
  <version>0.9.3</version>
</dependency>
```

### Pin `jackson-bom` 2.22.3

Version 0.9.3 depends on Jackson 2.22.1.
Jackson 2.22.1 has [7 known advisories](https://osv.dev/list?ecosystem=Maven&q=com.fasterxml.jackson.core), including 5 high.
Jackson 2.22.3 fixes all 7. Import its BOM to use it. Your code stays the same.

```kotlin
implementation(platform("com.fasterxml.jackson:jackson-bom:2.22.3"))
```

With Maven, import the same BOM in `dependencyManagement`.

```xml
<dependencyManagement>
  <dependencies>
    <dependency>
      <groupId>com.fasterxml.jackson</groupId>
      <artifactId>jackson-bom</artifactId>
      <version>2.22.3</version>
      <type>pom</type>
      <scope>import</scope>
    </dependency>
  </dependencies>
</dependencyManagement>
```

## Scrape tweets with the Kotlin Twitter API client

Sign up at [dashboard.xquik.com/en/signup](https://dashboard.xquik.com/en/signup).
Create an API key in the [Xquik dashboard](https://dashboard.xquik.com/en/api-keys).
Export that Xquik X (Twitter) API key before running this search.

```bash
export X_TWITTER_SCRAPER_API_KEY="your-api-key"
```

This program prints 10 recent X (Twitter) posts from 1 account.

```kotlin
import com.x_twitter_scraper.api.client.okhttp.XTwitterScraperOkHttpClient
import com.x_twitter_scraper.api.models.x.tweets.TweetSearchParams

fun main() {
    val client = XTwitterScraperOkHttpClient.fromEnv()

    val params = TweetSearchParams.builder()
        .q("from:elonmusk")
        .limit(10L)
        .build()

    println(client.x().tweets().search(params))

    client.close()
}
```

Next, read the [Kotlin SDK guide](https://docs.xquik.com/sdks/kotlin), [REST API reference](https://docs.xquik.com/api-reference/overview), [MCP guide](https://docs.xquik.com/mcp/overview) or [KDocs](https://javadoc.io/doc/com.xquik.api/x-twitter-scraper-kotlin-core).

## Guest wallet & MPP accountless access

Prepaid [Guest Wallets](https://docs.xquik.com/guides/guest-wallets) start at $10 with no signup.
Eligible public reads cost $0.00015 per result through the Bearer flow.
Pass the key through `bearerToken`, then check wallet status or top up.

```kotlin
val guestClient = XTwitterScraperOkHttpClient.builder()
    .bearerToken(System.getenv("X_TWITTER_SCRAPER_BEARER_TOKEN"))
    .build()

val wallet = guestClient.guestWallets().retrieveStatus()
```

Keep guest keys out of source code, URLs, and logs.
For per-call HTTP 402 reads with Tempo USDC, follow the [MPP quickstart](https://docs.xquik.com/mpp/quickstart).
Use this Kotlin REST SDK in application code, and add `https://xquik.com/mcp` to MCP clients per the [MCP guide](https://docs.xquik.com/mcp/overview).

<!-- trust:start -->

## Benchmarks & usage

[![X (Twitter) API package downloads](https://img.shields.io/endpoint?url=https%3A%2F%2Fxquik.com%2Fbadges%2Fdownloads.json)](https://xquik.com/en/benchmarks#downloads)
[![X (Twitter) API p99 server read time](https://img.shields.io/endpoint?url=https%3A%2F%2Fxquik.com%2Fbadges%2Frest-p99.json)](https://xquik.com/en/benchmarks#speed)
[![OpenSSF Best Practices](https://www.bestpractices.dev/projects/13736/badge)](https://www.bestpractices.dev/projects/13736)

- 84,000+ downloads of Xquik's X (Twitter) API packages across 6 registries ([source](https://xquik.com/en/benchmarks#downloads)) <!-- trust:downloads 84739 -->
- 24.2 s p99 REST server read time over 7 days, failures included ([source](https://xquik.com/en/benchmarks#speed)) <!-- trust:rest-p99 24197 -->
- This repo meets the OpenSSF Best Practices passing criteria ([source](https://www.bestpractices.dev/projects/13736)) <!-- trust:openssf-x-twitter-scraper-kotlin 1 -->

Checked on 2026-12-21. See each number with its date & source on [xquik.com/en/benchmarks](https://xquik.com/en/benchmarks) or as [JSON](https://xquik.com/trust.json).

<!-- trust:end -->

## Common X (Twitter) search, scraper & API tasks

| Task | REST route | Kotlin service |
| --- | --- | --- |
| Run an advanced Twitter search | `GET /x/tweets/search` | `client.x().tweets()` |
| Retrieve tweets or threads | `GET /x/tweets/{id}`, `GET /x/tweets/{id}/thread` | `client.x().tweets()` |
| Search X (Twitter) users | `GET /x/users/search` | `client.x().users()` |
| Scrape X (Twitter) profile timelines | `GET /x/users/{id}/tweets` | `client.x().users()` |
| Scrape & export Twitter followers | `GET /x/users/{id}/followers` | `client.x().users()` |
| Export X (Twitter) following accounts | `GET /x/users/{id}/following` | `client.x().users()` |
| Extract an X (Twitter) home timeline | `GET /x/timeline` | `client.x()` |
| Extract list tweets or members | `GET /x/lists/{id}/tweets`, `GET /x/lists/{id}/members` | `client.x().lists()` |
| Search communities | `GET /x/communities/search` | `client.x().communities()` |
| Read bookmarks | `GET /x/bookmarks` | `client.x().bookmarks()` |
| Export X (Twitter) datasets at scale | `POST /extractions` | `client.extractions()` |
| Run a Twitter monitor for keywords or accounts | `POST /monitors/keywords`, `POST /monitors` | `client.monitors()` |
| Receive signed X (Twitter) webhook deliveries | `POST /webhooks` | `client.webhooks()` |
| Post, like, retweet or follow | `POST /x/tweets`, `POST /x/users/{id}/follow` | `client.x().tweets()`, `client.x().users()` |

## Verify release signatures

Every Maven Central file has a detached OpenPGP signature. Run these commands to verify the artifact.

```sh
version=0.9.3
artifact="x-twitter-scraper-kotlin-$version.jar"
base="https://repo.maven.apache.org/maven2/com/xquik/api/x-twitter-scraper-kotlin/$version"
curl --fail --location --remote-name "$base/$artifact"
curl --fail --location --remote-name "$base/$artifact.asc"
gpg --keyserver hkps://keyserver.ubuntu.com --recv-keys 0xD2037E4157E62A59
gpg --verify "$artifact.asc" "$artifact"
```

Confirm the fingerprint `6965 E561 C0AC EE32 060A B961 D203 7E41 57E6 2A59`.

## Authenticate

`fromEnv()` reads `X_TWITTER_SCRAPER_API_KEY`.
OAuth users can set `X_TWITTER_SCRAPER_BEARER_TOKEN` instead.
Read the [authentication guide](https://xquik.com/auth.md) for every option.

Pass credentials directly when environment variables do not fit.

```kotlin
import com.x_twitter_scraper.api.client.XTwitterScraperClient
import com.x_twitter_scraper.api.client.okhttp.XTwitterScraperOkHttpClient

val client: XTwitterScraperClient = XTwitterScraperOkHttpClient.builder()
    .apiKey("your-api-key")
    .build()
```

Create 1 client and reuse it.

The client reads these settings.

| Setting | System property | Environment variable | Default |
| --- | --- | --- | --- |
| API key | `xtwitterscraper.apiKey` | `X_TWITTER_SCRAPER_API_KEY` | None |
| OAuth token | `xtwitterscraper.bearerToken` | `X_TWITTER_SCRAPER_BEARER_TOKEN` | None |
| Base URL | `xtwitterscraper.baseUrl` | `X_TWITTER_SCRAPER_BASE_URL` | `https://xquik.com/api/v1` |

System properties override environment variables.

## Use coroutines

Call `async()` to use suspending methods.

```kotlin
import com.x_twitter_scraper.api.client.okhttp.XTwitterScraperOkHttpClient
import com.x_twitter_scraper.api.models.x.tweets.TweetSearchParams

suspend fun main() {
    val client = XTwitterScraperOkHttpClient.fromEnv()

    val params = TweetSearchParams.builder()
        .q("from:NASA")
        .limit(10L)
        .build()

    println(client.async().x().tweets().search(params))

    client.close()
}
```

## Limit the wait for top posts

In the next release, set the page budget in milliseconds. Use `0L` for an immediate answer. The API can return a partial page. Pass its next cursor to the next call.

```kotlin
import com.x_twitter_scraper.api.models.x.tweets.TweetListTopParams

val top = client.x().tweets().listTop(
    TweetListTopParams.builder().country("US").pageBudgetMs(9000L).build()
)
```

When a connection asks for an email code, pass `challengeId()` to `accountConnectionChallenges().submit()`. Poll only the pending attempt ID. On a failed attempt, check `retryable()` and wait for `retryAfterMs()` when present.

## Configure retries

The client retries eligible failures 2 times by default.

```kotlin
val client: XTwitterScraperClient = XTwitterScraperOkHttpClient.builder()
    .fromEnv()
    .maxRetries(4)
    .build()
```

## Read raw responses

Use `withRawResponse()` when you need headers or status codes.

```kotlin
import com.x_twitter_scraper.api.core.http.HttpResponseFor
import com.x_twitter_scraper.api.models.account.AccountRetrieveResponse

val response: HttpResponseFor<AccountRetrieveResponse> =
    client.account().withRawResponse().retrieve()

val status: Int = response.statusCode()
val account: AccountRetrieveResponse = response.parse()
```

Binary endpoints return `HttpResponse`. Close each response after reading it.

## Help & contributing

- [API questions at docs.xquik.com](https://docs.xquik.com)
- [Security reports in SECURITY.md](SECURITY.md)
- [SDK defects in GitHub Issues](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues)
- [Contributions in CONTRIBUTING.md](CONTRIBUTING.md)
- [Governance in GOVERNANCE.md](GOVERNANCE.md)
- [OpenSSF evidence and current limitations in OPENSSF.md](OPENSSF.md)

## Questions

### Do I need an X (Twitter) developer account?

No. Run Twitter search and scrape tweets with only an Xquik API key.
Public reads need no connected X account.
Writes and private reads need a connected X (Twitter) account.
Private reads include bookmarks, notifications, home timeline & DM history.
Manage connected accounts in the [Xquik dashboard](https://dashboard.xquik.com/en/x-accounts).

### Is this the official X API or an X (Twitter) API alternative?

Xquik is an independent [X API alternative](https://docs.xquik.com/alternatives/x-api) and Twitter scraper API.
This X (Twitter) API Kotlin SDK calls the Xquik REST API, not X Corp.

### How does X (Twitter) API pricing work?

Xquik charges only for delivered, unique, filter-matching results.
Monthly plans start from $20, with up to 20% volume discounts.
X (Twitter) API pay-as-you-go top-ups start from a $10 minimum.
Most reads cost 1 credit, or $0.00015 on top-ups.
Articles cost 5 credits, and analyzed posts cost 2 credits.
Active monitors cost 30 credits per active monitor-hour.
X sign-in costs 10 credits.
Compare X (Twitter) API cost in the [X (Twitter) API pricing guide](https://docs.xquik.com/guides/billing) or [billing](https://dashboard.xquik.com/en/billing).

### What are the X (Twitter) API rate limits?

Xquik enforces 3 standard X (Twitter) API rate limit windows per user.
Reads allow 500 requests per second.
Xquik changes allow 6,000 requests per 60 seconds.
Connected X (Twitter) actions allow 120 requests per 60 seconds.
Read the [X (Twitter) API rate limit guide](https://docs.xquik.com/guides/rate-limits) for 429 recovery.

## More Xquik tools

- [X (Twitter) scraper API & X (Twitter) MCP server](https://github.com/Xquik-dev/x-twitter-scraper) with REST, MCP & Skill setup.
- X (Twitter) API SDKs for [TypeScript](https://github.com/Xquik-dev/x-twitter-scraper-typescript), [Python](https://github.com/Xquik-dev/x-twitter-scraper-python), [Go](https://github.com/Xquik-dev/x-twitter-scraper-go) & [Java](https://github.com/Xquik-dev/x-twitter-scraper-java).
- X (Twitter) API SDKs for [Ruby](https://github.com/Xquik-dev/x-twitter-scraper-ruby), [C#](https://github.com/Xquik-dev/x-twitter-scraper-csharp) & [PHP](https://github.com/Xquik-dev/x-twitter-scraper-php).
- [Twitter CLI & X (Twitter) CLI](https://github.com/Xquik-dev/x-twitter-scraper-cli) for terminal workflows.
- [Twitter advanced search operators](https://github.com/Xquik-dev/x-twitter-advanced-search) with tested examples.
- X (Twitter) agent plugins for [OpenClaw](https://github.com/Xquik-dev/tweetclaw) & [Hermes Agent](https://github.com/Xquik-dev/hermes-tweet).
- X (Twitter) integrations for [n8n](https://github.com/Xquik-dev/n8n-nodes-xquik), [Prefect](https://github.com/Xquik-dev/prefect-xquik), [Haystack](https://github.com/Xquik-dev/xquik-haystack) & [Paperclip](https://github.com/Xquik-dev/paperclip-plugin-xquik).
- X (Twitter) integrations for [Terraform](https://github.com/Xquik-dev/terraform-provider-x-twitter-scraper), [Convex](https://github.com/Xquik-dev/xquik-convex), [Supabase](https://github.com/Xquik-dev/xquik-supabase) & [Strapi](https://github.com/Xquik-dev/strapi-plugin-xquik).
- X (Twitter) MCP for [AI agents](https://github.com/Xquik-dev/xquik-mcp), [VS Code](https://github.com/Xquik-dev/xquik-vscode) & [Raycast](https://github.com/Xquik-dev/xquik-raycast).
- [Xquik X API & Twitter scraper](https://xquik.com).
- [X (Twitter) API documentation](https://docs.xquik.com/api-reference/overview) and its [source](https://github.com/Xquik-dev/xquik-docs).
- [Xquik docs](https://docs.xquik.com), [Xquik llms.txt](https://xquik.com/llms.txt) & [docs llms.txt](https://docs.xquik.com/llms.txt) for AI agents.

## License

[Apache License 2.0](LICENSE)

Xquik is an independent third-party service. Not affiliated with X Corp. "Twitter" and "X" are trademarks of X Corp.
