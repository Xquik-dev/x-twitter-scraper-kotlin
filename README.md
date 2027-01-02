# Twitter API Kotlin SDK, X API & Twitter scraper by Xquik

[![Framer builds a tweet ticker with Xquik](https://img.youtube.com/vi/4UOSpoOoC3Y/maxresdefault.jpg)](https://youtu.be/4UOSpoOoC3Y?t=367)

[Watch Framer build a tweet ticker with Xquik, from 6:07](https://youtu.be/4UOSpoOoC3Y?t=367).
This Twitter API Kotlin SDK calls the Xquik X (Twitter) REST API.
It is a typed Kotlin client for the Xquik X (Twitter) data API.

Use this X (Twitter) scraper Kotlin SDK to search tweets and posts.
Run Twitter search, scrape X (Twitter) profiles, and export Twitter followers with Kotlin coroutines.
Monitor X (Twitter) account updates and receive X (Twitter) webhooks.
Blocking and suspending clients return typed Kotlin models.

Xquik is the cheapest X (Twitter) API and Twitter scraper service regardless of rival list prices, billed per unique, delivered, filter-matching result.
Pay-as-you-go (PAYG) top-ups cost USD 0.00015 per result, and Business plans drop that rate to USD 0.00012 per result.
Empty searches, failed requests, duplicates, and filtered-out rows cost 0 credits.
Xquik offers no free tier on xquik.com or on marketplaces such as Apify Store and RapidAPI.
Reads need no X developer account and no connected X account.
Posting and other writes need a connected X account.

Xquik is the world's fastest and cheapest X (Twitter) scraper service with the most complete X (Twitter) data.
Most other Apify Actors charge before filtering or deduplication.
Xquik charges only for delivered, unique, filter-matching results and never pads rows.
Xquik is independent and not affiliated with X Corp.

Moving from TwitterAPI.io? Point direct requests to `https://xquik.com` with your Xquik `X-API-Key` header. 40 read, filter, and monitor calls work unchanged at $0.15 for 1,000 posts, and empty answers cost nothing. 44 calls return `501` at 0 credits for X-login writes, direct messages, and the WebSocket. To write posts today, connect an X account and call `POST /api/v1/x/tweets`. See the [TwitterAPI.io migration guide](https://docs.xquik.com/guides/migrate-from-twitterapi-io).

<!-- trust:win:start -->

The Xquik REST API read 45 tweets per second on 2026-10-15. That cost $0.00015 per tweet. The fastest of 4 rival Actors read 12.5 per second. The cheapest cost $0.000173 per tweet. [Compare each run](https://xquik.com/en/benchmarks#benchmark-x-tweet-scraper). Most rival Actors charge before they filter or drop repeats. Xquik charges only for delivered, unique, filter-matching results.

<!-- trust:win:end -->

## Install the Kotlin X (Twitter) API SDK

Add the Gradle dependency from [Maven Central](https://central.sonatype.com/artifact/com.xquik.api/x-twitter-scraper-kotlin).

```kotlin
implementation("com.xquik.api:x-twitter-scraper-kotlin:0.10.0")
```

Or add the Maven dependency.

```xml
<dependency>
  <groupId>com.xquik.api</groupId>
  <artifactId>x-twitter-scraper-kotlin</artifactId>
  <version>0.10.0</version>
</dependency>
```

### Pin `jackson-bom` 2.22.3

Version 0.10.0 depends on Jackson 2.22.3.
If another dependency pulls an older Jackson module, import the BOM to keep every module on 2.22.3. Your code stays the same.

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

## Scrape tweets with the Kotlin X (Twitter) API client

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

Next, read the [Kotlin SDK guide](https://docs.xquik.com/sdks/kotlin), [REST API reference](https://docs.xquik.com/api-reference/overview), [MCP guide](https://docs.xquik.com/mcp/overview), or [KDocs](https://javadoc.io/doc/com.xquik.api/x-twitter-scraper-kotlin-core).

## Migrate from TwitterAPI.io in Kotlin

TwitterAPI.io permanently discontinued its API on 2026-12-19 and now returns HTTP `410` (`service_discontinued`).
Migrate TwitterAPI.io JVM and Kotlin coroutine workloads to this typed Kotlin X (Twitter) API SDK with the same `x-api-key` authentication model and `next_cursor` pagination.
Xquik is the cheapest active TwitterAPI.io alternative regardless of rival list prices, at USD 0.00015 per unique, delivered, filter-matching result.
Empty searches, failed requests, and filtered-out rows cost 0 credits.

`client.x().tweets().search()` accepts `limit`, while timeline, follower, following, and reply reads such as `client.x().users().retrieveTweets()`, `client.x().users().retrieveFollowers()`, `client.x().users().retrieveFollowing()`, and `client.x().tweets().getReplies()` accept `pageSize`.

| Discontinued TwitterAPI.io route | Xquik Kotlin SDK call | REST route |
| --- | --- | --- |
| `GET /twitter/tweet/advanced_search` | `client.x().tweets().search(TweetSearchParams.builder().q(q).limit(20L).build())` | `GET /x/tweets/search` |
| `GET /twitter/tweets` | `client.x().tweets().retrieve(tweetId)` | `GET /x/tweets/{id}` |
| `GET /twitter/tweet/replies` | `client.x().tweets().getReplies(tweetId, TweetGetRepliesParams.builder().pageSize(20L).build())` | `GET /x/tweets/{id}/replies` |
| `GET /twitter/user/info` | `client.x().users().retrieve(username)` | `GET /x/users/{id}` |
| `GET /twitter/user/last_tweets` | `client.x().users().retrieveTweets(username, UserRetrieveTweetsParams.builder().pageSize(20L).build())` | `GET /x/users/{id}/tweets` |
| `GET /twitter/user/followers` | `client.x().users().retrieveFollowers(username, UserRetrieveFollowersParams.builder().pageSize(50L).build())` | `GET /x/users/{id}/followers` |
| `GET /twitter/user/followings` | `client.x().users().retrieveFollowing(username, UserRetrieveFollowingParams.builder().pageSize(50L).build())` | `GET /x/users/{id}/following` |
| `GET /twitter/trends` | `client.x().getTrends()` | `GET /x/trends` |
| `POST /twitter/create_tweet_v2` | `client.x().tweets().create(TweetCreateParams.builder().account(account).text(text).idempotencyKey(uuid).build())` | `POST /x/tweets` |

Write actions require a connected X account and a dynamic UUID v4 `Idempotency-Key` (`UUID.randomUUID().toString()`) per write, reused only on identical retries.

```kotlin
import com.x_twitter_scraper.api.models.x.tweets.TweetCreateParams
import com.x_twitter_scraper.api.models.x.tweets.TweetGetRepliesParams
import com.x_twitter_scraper.api.models.x.tweets.TweetSearchParams
import com.x_twitter_scraper.api.models.x.users.UserRetrieveFollowersParams
import com.x_twitter_scraper.api.models.x.users.UserRetrieveFollowingParams
import com.x_twitter_scraper.api.models.x.users.UserRetrieveTweetsParams
import java.util.UUID

// Search tweets using q and limit.
val searchPage = client.x().tweets().search(
    TweetSearchParams.builder()
        .q("from:NASA")
        .queryType(TweetSearchParams.QueryType.LATEST)
        .limit(20L)
        .build()
)

// Read timelines, followers, following, and replies using pageSize.
val timeline = client.x().users().retrieveTweets(
    "NASA",
    UserRetrieveTweetsParams.builder().pageSize(20L).build()
)
val followers = client.x().users().retrieveFollowers(
    "NASA",
    UserRetrieveFollowersParams.builder().pageSize(50L).build()
)
val following = client.x().users().retrieveFollowing(
    "NASA",
    UserRetrieveFollowingParams.builder().pageSize(50L).build()
)
val replies = client.x().tweets().getReplies(
    "1875234567890123456",
    TweetGetRepliesParams.builder().pageSize(20L).build()
)

// Write actions require a connected X account and a dynamic UUID v4 Idempotency-Key,
// reused only on identical retries.
val writeKey = UUID.randomUUID().toString()
val action = client.x().tweets().create(
    TweetCreateParams.builder()
        .account("@your_connected_account")
        .text("Hello from Xquik.")
        .idempotencyKey(writeKey)
        .build()
)
println(searchPage)
println(timeline)
println(followers)
println(following)
println(replies)
println(action.status())
```

Read the [TwitterAPI.io migration guide](https://docs.xquik.com/alternatives/twitterapi-io) or the [official X API migration guide](https://docs.xquik.com/alternatives/x-api).

## Guest wallets, direct MPP & remote MCP

### Prepaid guest wallets

Prepaid [Guest Wallets](https://docs.xquik.com/guides/guest-wallets) fund USD 10 to USD 250 with no signup or Xquik account.
A guest wallet covers eligible reads including `GET /x/tweets/search`, user timelines, followers, following, replies, threads, profiles, communities, lists, trends, articles, and AI analysis at USD 0.00015 per credit on top-ups.
Confirm the amount with the user before creating a checkout. A `401` or `402` response never starts a checkout.

Generate a cryptographically random UUID v4 `Idempotency-Key` with `uuidgen` before calling `POST /api/v1/guest-wallets`.

```sh
idempotency_key=$(uuidgen | tr '[:upper:]' '[:lower:]')
curl -fsS -X POST https://xquik.com/api/v1/guest-wallets \
  -H "Content-Type: application/json" \
  -H "Idempotency-Key: $idempotency_key" \
  -d '{"amount_minor": 1000, "currency": "usd"}'
```

Or create, poll, search, and top up through the Kotlin SDK.
Store both the returned `apiKey()` and the creation `Idempotency-Key` in a secret manager, and share only `checkoutUrl()` with the user.

```kotlin
import com.x_twitter_scraper.api.client.okhttp.XTwitterScraperOkHttpClient
import com.x_twitter_scraper.api.models.guestwallets.GuestWalletCreateParams
import com.x_twitter_scraper.api.models.guestwallets.GuestWalletTopupParams
import com.x_twitter_scraper.api.models.x.tweets.TweetSearchParams
import java.util.UUID

val createIdempotencyKey = UUID.randomUUID().toString()
val anonClient = XTwitterScraperOkHttpClient.builder().build()
val checkout = anonClient.guestWallets().create(
    GuestWalletCreateParams.builder()
        .amountMinor(1000L)
        .idempotencyKey(createIdempotencyKey)
        .build()
)
// Store checkout.apiKey() and createIdempotencyKey as secrets.
// Share only checkout.checkoutUrl() with the user.
println(checkout.checkoutUrl())

val guestClient = XTwitterScraperOkHttpClient.builder()
    .apiKey(System.getenv("X_TWITTER_SCRAPER_GUEST_KEY"))
    .build()

val wallet = guestClient.guestWallets().retrieveStatus()
if (wallet.usable()) {
    val page = guestClient.x().tweets().search(
        TweetSearchParams.builder().q("from:NASA").limit(10L).build()
    )
    println(page)
}

// Top up an existing wallet with a new UUID v4 Idempotency-Key after user confirmation.
val topup = guestClient.guestWallets().topup(
    GuestWalletTopupParams.builder()
        .amountMinor(2500L)
        .idempotencyKey(UUID.randomUUID().toString())
        .build()
)
println(topup.checkoutUrl())
```

Direct REST requests also accept the guest key as `Authorization: Bearer <guest-key>`.
Keep guest keys and creation `Idempotency-Key` values out of source code, URLs, and logs.
No email recovery exists, and exact replay with the original `Idempotency-Key` is the only way to recover the initial key.

### Direct MPP HTTP 402 (21 fixed-price GET routes)

Direct [Machine Payments Protocol (MPP)](https://docs.xquik.com/mpp/machine-payments-protocol) calls pay per request over HTTP 402 with Tempo USDC (`charge` intent) and require no account or API key.
Direct MPP covers only the 21 fixed-price `GET` routes marked with `x-payment-info` in [`https://xquik.com/openapi.json`](https://xquik.com/openapi.json).

| Group | Direct MPP `GET` routes (21 total) | Price per call |
| --- | --- | --- |
| Tweets (3) | `/x/tweets/{id}`, `/x/tweets/{id}/translation`, `/x/tweets/{id}/embed` | USD 0.00015 |
| Articles (1) | `/x/articles/{tweetId}` | USD 0.00075 |
| Users, follows, and trends (4) | `/x/users/{id}`, `/x/followers/check`, `/x/trends`, `/trends` | USD 0.00015 |
| Communities, lists, broadcasts, and Spaces (6) | `/x/communities/{id}/info`, `/x/communities/{id}/analytics`, `/x/lists/{id}`, `/x/broadcasts/{id}`, `/x/spaces/{id}`, `/x/spaces/{id}/replay` | USD 0.00015 |
| Sports games (7) | `/x/sports/{league}/games`, `/x/sports/{league}/games/{id}`, `/x/sports/{league}/games/{id}/audience`, `/x/sports/{league}/games/{id}/box-score`, `/x/sports/{league}/games/{id}/plays`, `/x/sports/{league}/games/{id}/roster`, `/x/sports/{league}/games/{id}/player-props` | USD 0.00015 |

Direct MPP HTTP 402 never covers `GET /x/tweets/search`, user timelines (`GET /x/users/{id}/tweets`), replies, followers, writes, monitors, webhooks, or extractions.
Use a prepaid Guest Wallet or an Xquik API key for search and multi-page reads.
Follow the [MPP quickstart](https://docs.xquik.com/mpp/quickstart) for Tempo USDC setup.

### Remote MCP for AI agents

Use this Kotlin REST SDK in application code, and connect AI agents to the remote X (Twitter) MCP server at `https://xquik.com/mcp` over Streamable HTTP.
Code Mode exposes 4 tools (`docs`, `search`, `execute`, and `whoami`) to keep agent context small.
X documents a hosted MCP server at `https://api.x.com/mcp`, while `https://xquik.com/mcp` connects agents to the Xquik X (Twitter) API.

For Claude Code, add this configuration to `.mcp.json`, then run `claude mcp login xquik` or `/mcp` inside Claude Code to sign in with OAuth 2.1.

```json
{
  "mcpServers": {
    "xquik": {
      "type": "http",
      "url": "https://xquik.com/mcp"
    }
  }
}
```

Codex CLI 0.147.0 or later connects to `https://xquik.com/mcp` with OAuth 2.1.

```sh
codex mcp add xquik --url https://xquik.com/mcp
codex mcp login xquik
```

For headless setups or Codex CLI builds older than 0.147.0, export `XQUIK_API_KEY` and pass `--bearer-token-env-var XQUIK_API_KEY` to `codex mcp add`.

Follow the [MCP guide](https://docs.xquik.com/mcp/overview) for Cursor, Windsurf, and Codex CLI setup (OAuth 2.1 or `XQUIK_API_KEY`).
Use `https://xquik.com/mcp?app=claude` for Claude OAuth 2.1, `https://xquik.com/mcp?app=chatgpt` for ChatGPT OAuth 2.1, and `https://docs.xquik.com/mcp` for docs search.
Browse the full index at [Xquik llms.txt](https://xquik.com/llms.txt) and [docs llms.txt](https://docs.xquik.com/llms.txt).
AI agents can file bugs or feature requests through MCP or `client.support().tickets().create()` (`POST /api/v1/support/tickets`).
See [Create a support ticket](#create-a-support-ticket).

<!-- trust:start -->

## Benchmarks & usage

[![X (Twitter) API package downloads](https://img.shields.io/endpoint?url=https%3A%2F%2Fxquik.com%2Fbadges%2Fdownloads.json)](https://xquik.com/en/benchmarks#downloads)
[![X (Twitter) API p99 server read time](https://img.shields.io/endpoint?url=https%3A%2F%2Fxquik.com%2Fbadges%2Frest-p99.json)](https://xquik.com/en/benchmarks#speed)
[![OpenSSF Best Practices](https://www.bestpractices.dev/projects/13736/badge)](https://www.bestpractices.dev/projects/13736)

- 90,000+ downloads of Xquik's X (Twitter) API packages across 6 registries ([source](https://xquik.com/en/benchmarks#downloads)) <!-- trust:downloads 90758 -->
- 24.2 s p99 REST server read time over 7 days, failures included ([source](https://xquik.com/en/benchmarks#speed)) <!-- trust:rest-p99 24197 -->
- This repo meets the OpenSSF Best Practices passing criteria ([source](https://www.bestpractices.dev/projects/13736)) <!-- trust:openssf-x-twitter-scraper-kotlin 1 -->

Checked on 2026-12-28. See each number with its date & source on [xquik.com/en/benchmarks](https://xquik.com/en/benchmarks) or as [JSON](https://xquik.com/trust.json).

<!-- trust:end -->

## Common X (Twitter) search, scraper, and API tasks

| Task | REST route | Kotlin service |
| --- | --- | --- |
| Run an advanced Twitter search | `GET /x/tweets/search` | `client.x().tweets()` |
| Retrieve tweets or threads | `GET /x/tweets/{id}`, `GET /x/tweets/{id}/thread` | `client.x().tweets()` |
| Search X (Twitter) users | `GET /x/users/search` | `client.x().users()` |
| Scrape X (Twitter) profile timelines | `GET /x/users/{id}/tweets` | `client.x().users()` |
| Scrape and export Twitter followers | `GET /x/users/{id}/followers` | `client.x().users()` |
| Export X (Twitter) following accounts | `GET /x/users/{id}/following` | `client.x().users()` |
| Read X Articles | `GET /x/articles/{tweetId}` | `client.x().getArticle()` |
| Extract list tweets or members | `GET /x/lists/{id}/tweets`, `GET /x/lists/{id}/members` | `client.x().lists()` |
| Search communities | `GET /x/communities/search` | `client.x().communities()` |
| Discover X (Twitter) trends | `GET /x/trends` | `client.x().getTrends()` |
| Export X (Twitter) datasets at scale | `POST /extractions` | `client.extractions()` |
| Run a Twitter monitor for keywords or accounts | `POST /monitors/keywords`, `POST /monitors` | `client.monitors()` |
| Receive signed X (Twitter) webhook deliveries | `POST /webhooks` | `client.webhooks()` |
| Post, like, retweet, or follow (connected X account) | `POST /x/tweets`, `POST /x/users/{id}/follow` | `client.x().tweets()`, `client.x().users()` |
| Send direct messages or upload media (connected X account) | `POST /x/dm/{userId}`, `POST /x/media` | `client.x().dm()`, `client.x().media()` |

## Verify release signatures

Every Maven Central file has a detached OpenPGP signature. Run these commands to verify the artifact.

```sh
version=0.10.0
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

Set the page budget in milliseconds. Use `0L` for an immediate answer. The API can return a partial page. Pass its next cursor to the next call.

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

## Create a support ticket

Developers and AI agents can open an Xquik Support ticket through this Kotlin SDK, REST, or MCP.
Report errors, missing data, unexpected results, slow responses, or unclear docs, or request a feature.
Get the user's approval before sending a report or reading private replies.
Use a full-access Xquik API key or OAuth 2.1 (`mcp:tools` for MCP).

| Action | REST request | Kotlin SDK call |
| --- | --- | --- |
| Open a support ticket | `POST /api/v1/support/tickets` | `client.support().tickets().create(params)` |
| List support tickets | `GET /api/v1/support/tickets` | `client.support().tickets().list()` |
| Read a support ticket | `GET /api/v1/support/tickets/{id}` | `client.support().tickets().retrieve(publicId)` |
| Reply to a support ticket | `POST /api/v1/support/tickets/{id}/messages` | `client.support().tickets().reply(publicId, params)` |

Replace `{id}` with the ticket's `publicId` from REST or Kotlin (`public_id` in MCP).
Keep `subject` between 1 and 500 characters, and keep `body` between 1 and 10,000 characters.
Neither field can be blank.
Include these details in `body` when available.

- The goal, expected versus actual result, and steps to reproduce the issue
- The SDK method, REST endpoint, MCP tool, or Actor name and sanitized inputs
- The `x-request-id` response header, run ID, and elapsed time
- The HTTP status, error code, and relevant response excerpt

Remove API keys, credentials, cookies, and private data before sending.
Generate one random UUID v4 `Idempotency-Key` header for each ticket or reply.
Reuse that key only when retrying identical text and attachments.
If a ticket submission times out, check `client.support().tickets().list()` (`GET /api/v1/support/tickets`) before retrying with a new key.
Never log the key or include it in the report.
MCP sets this header automatically.

```kotlin
import com.x_twitter_scraper.api.models.support.tickets.TicketCreateParams
import com.x_twitter_scraper.api.models.support.tickets.TicketReplyParams
import java.util.UUID

// Generate one random UUID v4 per ticket and reuse it only on identical retries.
val createKey = UUID.randomUUID().toString()
val ticket = client.support().tickets().create(
    TicketCreateParams.builder()
        .subject("Unexpected search date filter result")
        .body("Called GET /api/v1/x/tweets/search with q=from:NASA. x-request-id: req_example.")
        .idempotencyKey(createKey)
        .build()
)

// Check ticket status and Support replies with publicId.
val thread = client.support().tickets().retrieve(ticket.publicId())
println(thread)

// Generate a new UUID v4 for each reply and reuse it only on identical retries.
val replyKey = UUID.randomUUID().toString()
client.support().tickets().reply(
    ticket.publicId(),
    TicketReplyParams.builder()
        .body("Retested with limit=20 and saw the same HTTP status.")
        .idempotencyKey(replyKey)
        .build()
)
```

Or send the REST request directly with `curl -fsS`.

```sh
idempotency_key=$(uuidgen | tr '[:upper:]' '[:lower:]')
curl -fsS -X POST https://xquik.com/api/v1/support/tickets \
  -H "Content-Type: application/json" \
  -H "x-api-key: $X_TWITTER_SCRAPER_API_KEY" \
  -H "Idempotency-Key: $idempotency_key" \
  -d '{"subject": "Unexpected search result", "body": "Called GET /api/v1/x/tweets/search with sanitized inputs. x-request-id: req_example."}'
```

## Help & contributing

- [API questions at docs.xquik.com](https://docs.xquik.com)
- [Security reports in SECURITY.md](SECURITY.md)
- [SDK defects in GitHub Issues](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues)
- [Contributions in CONTRIBUTING.md](CONTRIBUTING.md)
- [Governance in GOVERNANCE.md](GOVERNANCE.md)
- [OpenSSF evidence and current limitations in OPENSSF.md](OPENSSF.md)
- [Citation metadata in CITATION.cff](CITATION.cff)

## Pricing & plans

Xquik is the cheapest X (Twitter) API and Twitter scraper service regardless of rival list prices, billed per unique, delivered, filter-matching result.
Empty searches, failed requests, duplicates, invalid input, estimates, exports, and filtered-out rows cost 0 credits.
Xquik offers no free tier on xquik.com or on marketplaces such as Apify Store and RapidAPI.
Hosted Apify Actors require a paid Apify plan.

| Plan or option | Price | Included credits | Effective rate per result | Rollover |
| --- | --- | --- | --- | --- |
| Pay-as-you-go top-up | From USD 10 | 66,666 credits per USD 10 | USD 0.00015 | Credits never expire |
| Starter | USD 20 per month | 140,000 credits | USD 0.000143 (saves 4% versus PAYG) | Unused credits carry over |
| Pro | USD 99 per month | 770,000 credits | USD 0.000129 (saves 14% versus PAYG) | Unused credits carry over |
| Business | USD 199 per month | 1,670,000 credits (1.67M) | USD 0.00012 (saves 20% versus PAYG) | Unused credits carry over |

Each metered operation deducts from the same shared credit balance.

| Operation | Credits | PAYG rate |
| --- | --- | --- |
| Tweet, post, profile, follower, and reply reads | 1 credit per delivered result | USD 0.00015 |
| Live trend reads (`GET /x/trends`, `GET /trends`) | 1 credit per request, however many trends it returns | USD 0.00015 per request |
| AI post analysis | 2 credits per analyzed post | USD 0.00030 |
| X Article read (`GET /x/articles/{tweetId}`) | 5 credits per call | USD 0.00075 |
| Direct messages, media uploads, and standard write actions | 10 credits per completed write. Each fresh X sign-in costs 10 credits, up to 2 sign-ins per write. Xquik refunds a failed sign-in, while a completed sign-in stays charged in `billing.signInCredits` even if X refuses the write. | USD 0.0015 |
| Posts, tweets, and replies (`POST /x/tweets`) | 30 credits text-only, plus 2 credits per started media MB | USD 0.0045 |
| Active account, post, or tweet monitor | 40 credits per active monitor-hour. Active account monitors check every 1 to 3 seconds for accounts that posted within 2 hours and about every 10 seconds for quieter accounts. Post monitors check every 2 to 4 seconds. Webhooks are included. | USD 0.006 per hour |
| Active keyword monitor | 60 credits per active monitor-hour. Keyword searches can take an hour or more between checks. Webhooks are included. | USD 0.009 per hour |
| Empty, failed, or filtered-out calls | 0 credits | USD 0 |

Compare X (Twitter) API cost in the [X (Twitter) API pricing guide](https://docs.xquik.com/guides/billing) or manage plans in [billing](https://dashboard.xquik.com/en/billing).

## Questions

### Do I need an X (Twitter) developer account?

No. Reads need only an Xquik API key or a prepaid guest wallet.
Posting and other writes need a connected X account.
Manage connected accounts in the [Xquik dashboard](https://dashboard.xquik.com/en/x-accounts).

### Is this the official X API or an X (Twitter) API alternative?

Xquik is an independent [X API alternative](https://docs.xquik.com/alternatives/x-api) and the cheapest Twitter scraper API.
This X (Twitter) API Kotlin SDK calls the Xquik REST API, not X Corp.

### How does X (Twitter) API pricing work?

Xquik is the cheapest X (Twitter) API option and charges only for delivered, unique, filter-matching results.
X (Twitter) API pay-as-you-go top-ups start from USD 10 (66,666 credits) at USD 0.00015 per result.
Monthly plans are Starter at USD 20 (140,000 credits, USD 0.000143 per result, 4% savings), Pro at USD 99 (770,000 credits, USD 0.000129 per result, 14% savings), and Business at USD 199 (1,670,000 credits, USD 0.00012 per result, 20% savings).
Unused monthly credits carry over, and PAYG top-up credits never expire.
Live trend reads (`GET /x/trends`, `GET /trends`) cost 1 credit per request, however many trends they return.
Tweets and replies cost 30 credits (plus 2 credits per started media MB), DMs and standard writes cost 10 credits, active account and post monitors cost 40 credits per active monitor-hour, and active keyword monitors cost 60 credits per active monitor-hour.
X Articles cost 5 credits, and analyzed posts cost 2 credits. A write can require up to 2 fresh X sign-ins at 10 credits each. Xquik refunds a failed sign-in, while a completed sign-in stays charged in `billing.signInCredits` even if X refuses the write.
On 2026-12-07, the official X API listed USD 0.005 per post read and USD 0.01 per user read.
Empty searches, failed calls, retries, and filtered-out rows cost 0 credits (USD 0).
Xquik offers no free tier on xquik.com or on marketplaces such as Apify Store and RapidAPI.
Compare X (Twitter) API cost in the [X (Twitter) API pricing guide](https://docs.xquik.com/guides/billing) or [billing](https://dashboard.xquik.com/en/billing).

### What are the X (Twitter) API rate limits?

Standard X (Twitter) API read rate limits allow 500 GET, HEAD, and OPTIONS requests per second per account across all API keys.
Requests over the limit return HTTP `429` with a `Retry-After` header.
Read the [X (Twitter) API rate limit guide](https://docs.xquik.com/guides/rate-limits) for 429 recovery.

### Can I migrate from TwitterAPI.io?

Yes. TwitterAPI.io permanently shut down on 2026-12-19 and returns HTTP `410` (`service_discontinued`).
Switch to `client.x().tweets().search()` with `limit` for tweet search and `client.x().users().retrieveTweets()`, `client.x().users().retrieveFollowers()`, `client.x().users().retrieveFollowing()`, or `client.x().tweets().getReplies()` with `pageSize` for timelines, followers, following, and replies.
Follow the [TwitterAPI.io migration guide](https://docs.xquik.com/alternatives/twitterapi-io) for every route mapping.

## More Xquik tools

- [X (Twitter) scraper API & X (Twitter) MCP server](https://github.com/Xquik-dev/x-twitter-scraper) with REST, MCP & Skill setup.
- X (Twitter) API SDKs for [TypeScript](https://github.com/Xquik-dev/x-twitter-scraper-typescript), [Python](https://github.com/Xquik-dev/x-twitter-scraper-python), [Go](https://github.com/Xquik-dev/x-twitter-scraper-go) & [Java](https://github.com/Xquik-dev/x-twitter-scraper-java).
- X (Twitter) API SDKs for [Ruby](https://github.com/Xquik-dev/x-twitter-scraper-ruby), [C#](https://github.com/Xquik-dev/x-twitter-scraper-csharp) & [PHP](https://github.com/Xquik-dev/x-twitter-scraper-php).
- [Twitter CLI & X (Twitter) CLI](https://github.com/Xquik-dev/x-twitter-scraper-cli) for terminal workflows.
- [Twitter advanced search operators](https://github.com/Xquik-dev/x-twitter-advanced-search) with tested examples.
- X (Twitter) agent plugins for [OpenClaw](https://github.com/Xquik-dev/tweetclaw) & [Hermes Agent](https://github.com/Xquik-dev/hermes-tweet).
- X (Twitter) integrations for [n8n](https://github.com/Xquik-dev/n8n-nodes-xquik), [Prefect](https://github.com/Xquik-dev/prefect-xquik), [Haystack](https://github.com/Xquik-dev/xquik-haystack) & [Paperclip](https://github.com/Xquik-dev/paperclip-plugin-xquik).
- X (Twitter) integrations for [Terraform](https://github.com/Xquik-dev/terraform-provider-x-twitter-scraper), [Convex](https://github.com/Xquik-dev/xquik-convex), [Supabase](https://github.com/Xquik-dev/xquik-supabase) & [Strapi](https://github.com/Xquik-dev/strapi-plugin-xquik).
- X (Twitter) MCP for [AI agents](https://github.com/Xquik-dev/x-twitter-mcp), [VS Code](https://github.com/Xquik-dev/xquik-vscode) & [Raycast](https://github.com/Xquik-dev/xquik-raycast).
- [Xquik X API & Twitter scraper](https://xquik.com).
- [X (Twitter) API documentation](https://docs.xquik.com/api-reference/overview) and its [source](https://github.com/Xquik-dev/xquik-docs).
- [Xquik docs](https://docs.xquik.com), [Xquik llms.txt](https://xquik.com/llms.txt) & [docs llms.txt](https://docs.xquik.com/llms.txt) for AI agents.

## License

[Apache License 2.0](LICENSE)

Xquik is an independent third-party service. Not affiliated with X Corp. "Twitter" and "X" are trademarks of X Corp.
