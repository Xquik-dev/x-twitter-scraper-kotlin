# Changelog

## 0.10.1 (2027-01-02)

[Full changelog from v0.10.0 to v0.10.1](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.10.0...v0.10.1)

This patch release stops retried write requests from sending duplicate actions and updates README documentation.

### Bug fixes

* Write requests did not send an `Idempotency-Key` header by default, so automatic retries after a network error or timeout could repeat the same write action. Non-GET, non-HEAD, non-OPTIONS, and non-TRACE requests now send a plain 36-character lowercase UUID v4 `Idempotency-Key` header by default and reuse that key across automatic retries. Caller-supplied keys are kept as given.

## 0.10.0 (2026-12-28)

[Full changelog from v0.9.3 to v0.10.0](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.9.3...v0.10.0)

### Breaking changes

* `TweetTranslateResponse.translation()` now returns `Translation?` instead of `Translation`. X (Twitter) returns HTTP 200 with a null `translation` and an optional `message` when a post or tweet has no translation or is already in the requested language. The nullable return type is source breaking for callers on unreleased `main`, so update code that calls `translation()` to handle `null`. Version `0.9.3` did not include `x().tweets().translate()`.
* `Draft.builder()` requires `updatedAt`, which the API always sends. Code that builds a draft by hand must set it.
* `AccountConnectionAttemptRetrieveResponse.RequiresEmailCode.builder()`, `AccountCreateResponse.XAccountConnectionChallenge.builder()`, and `AccountReauthResponse.XAccountConnectionChallenge.builder()` require `challengeId`, which the API always sends. Code that builds an email challenge variant by hand must set it.
* `UserRetrieveBatchResponse.builder()` requires `notFoundIds` and `suspendedIds`, and `UserRetrieveBatchTweetsResponse.builder()` requires those and `protectedIds`, which the API always sends. Code that builds either response by hand must set them.
* `Error.InnerError.LegacyErrorCode` and `Error.InnerError.StructuredError.Code` drop `TOO_MANY_IDS`, `TOO_MANY_TWEETS` and 1 older code, since the API no longer sends them. A download now returns the posts it had no time to read in `unprocessedTweetIds()`. Code that names a dropped constant must drop it too.
* `x().accounts().reauth()` returns 1 of 3 variants instead of the account. `asSanitizedXAccount()` holds the account, `asXAccountConnectionAttemptPending()` holds an attempt to poll with `x().accountConnectionAttempts().retrieve()`, and `asXAccountConnectionChallenge()` holds a challenge to answer. Code that read `id()` or `xUsername()` on the response calls `asSanitizedXAccount()` first.
* `TweetSearchParams.q` is optional, since `fromUser`, `keywords` or another field can form the search. `q()` returns `String?` instead of `String`, and `builder()` no longer requires it.
* `ExtractionJob.builder()` requires `url`, which the API always sends. Code that builds the job by hand must set it.
* `CreditTopupBalanceResponse.builder()` requires `chargedCurrency` and `chargedMinorUnits`, which the API always sends. Code that builds the response by hand must set both.
* `AccountBulkRetryParams._body()` returns `AccountBulkRetryParams.Body?` instead of `Map<String, JsonValue>?`. Code that calls `_body()` must change, and compiled callers must rebuild.
* `UserRetrieveInsightsResponse.Insights.builder()` requires `medianViews`, which the API always sends. Code that builds it by hand must set it.
* `FootballScheduleGame.builder()` requires `rankings`, which the API always sends. Code that builds a game by hand must set it.
* 22 client and service interfaces, or 44 counting their `WithRawResponse` variants, gain new abstract methods. Hand-written implementations, such as test doubles, must implement the new methods, while callers that only invoke the SDK are not affected.

### Security

* Update `jackson-core` and `jackson-databind` from 2.22.1 to 2.22.3, which fixes 7 advisories, 5 high and 2 moderate.
* The `jackson-core` fixes are GHSA-7hhh-6rmp-j9qf and GHSA-p6pp-m3f8-5c89.
* The `jackson-databind` fixes are GHSA-cxp5-3px4-pw24, GHSA-q4xh-88c3-wmh7, GHSA-wv8q-qhhj-9h54, GHSA-gx83-3vf8-gh7j, and GHSA-wjgm-6hv5-3cvf.
* The SDK's own JSON handling does not use the affected features. Your application gets the same Jackson version through the SDK, so update if it parses untrusted JSON with Jackson.
* Force `org.json` 20260814 on the ProGuard test classpath to clear GHSA-ghc9-756g-vrcv. This dependency runs in shrinker tests only and does not ship in published runtime artifacts.

### Features

* `TweetTranslateResponse` adds `message()` to read the optional `String?` reason when a post or tweet returns a null `translation`. `TweetTranslateResponse.Builder` adds `message()` and accepts `null` in `translation()`. `TweetTranslateResponse.validate()` accepts a null `translation` without throwing `XTwitterScraperInvalidDataException`.
* `Error.InnerError.LegacyErrorCode` and `Error.InnerError.StructuredError.Code` add `X_VIDEO_TOO_LONG` for the `x_video_too_long` API error code.
* `Community.MembersFacepile.CommunityMemberPreview` reads `username()`, the optional X (Twitter) username that X sends on community member previews.
* `webhooks().replay()` replays webhook deliveries for a time window, status, or event type filter and returns the `queued()` delivery count in `WebhookReplayResponse`.
* `PaginatedTweets` reads `failedIds()` and `unprocessedIds()` on batch tweet lookups through `x().tweets().list()`. Failed posts stay separate from IDs skipped because credits ran out.
* `compose().create()` adds generation and writing request variants: `ComposeGenerateRequest`, `ComposeTargetTextRequest`, `ComposeTargetIdRequest`, `ComposeHumanizeRequest`, `ComposeThreadRequest`, and `ComposeHooksRequest`. Prepare and refine requests also accept `generate` and `candidateCount`. `ComposeCreateResponse` adds `ComposeGenerationResult` and `ComposeWritingResult` with `ComposeVerifiedDraft`, `ComposeDetectorScores`, `ComposeOriginalScores`, and fallback reasons.
* `TweetListTopParams.Builder.pageBudgetMs` limits the wait for top posts. Zero asks for an immediate answer.
* Email challenges read `challengeId()`, and failed connection attempts read `retryAfterMs()`.
* `Draft` exposes `updatedAt()` on listed drafts.
* `Error` reads `nextStep()`, `parameter()`, `required()`, `requiredPermission()`, `requiredScope()`, `allowedFields()`, `fieldErrors()`, and structured error guidance. `Error.InnerError.LegacyErrorCode` and `Error.InnerError.StructuredError.Code` add `INVALID_LANGUAGE`, `INVALID_LEAGUE`, `INVALID_GAME_ID`, `UNSUPPORTED_LEAGUE`, and `GAME_NOT_FOUND`.
* Every page read response reads `nextStep()`, which says how to get the next page and returns `null` on a last page. This covers `PaginatedTweets`, `PaginatedUsers`, `CommunityPage`, `TweetAnalysisPage`, and the list, community note, DM, job, Space, and ID pages.
* `UserProfile` reads `workExperience()`, the public work history X shows on a profile, as `UserWorkExperienceEntry` items. Each item carries `title()`, `companyName()`, `employmentType()`, `location()`, `description()`, start and end month and year, `companyImage()`, and `companyUser()`. A current role has no `endMonth()` or `endYear()`. A Community `Creator` and a post's `TweetAuthor` read it too.
* `Timeout.request()` now defaults to 80 seconds, up from 1 minute, since some API reads take longer than a minute to answer. The read and write timeouts follow it. The connect timeout and a stream's read timeout stay at 1 minute.
* `SearchTweet`, `EmbeddedTweet` and `TweetDetail` read `communityUnavailable()` when X shows no Community for the post, with X's reason in `reason()` as X writes it, so parent, quoted and retweeted posts carry it too. Each `FootballScheduleGame` from `x().sports().listGames()` reads `rankings()`, the teams X ranks in its college football poll with their `rank()`, empty when X ranks neither team & for the NFL.
* `x().users().retrieveBatch()` returns `notFoundIds()` and `suspendedIds()`, and `retrieveBatchTweets()` returns those and `protectedIds()`. They split `unavailableIds()` by X's answer. `notFoundIds()` holds accounts that were deactivated or deleted, `suspendedIds()` the accounts X suspended, and `protectedIds()` the users whose posts only approved followers see.
* `x().accountConnectionLinks().list()` pages through your connect links, newest first, as `AccountConnectionLinkListResponse`. Pass `nextCursor()` back as `cursor` while `hasMore()` is true.
* `AccountConnectionLink` and `AccountConnectionLinkCreateResponse` carry `apiKeyId()`, the API key that made the link, null when a dashboard session made it. With `list()` it finds the links a leaked key made, so you can revoke them.
* `PaginatedTweets`, `PaginatedUsers`, `SportsGamePosts`, `TweetGetRepliesResponse` and `TweetSearchCoverageResponse` carry `endReason()`, a `CoverageEndReason` present on a last page that X cut short. `STALLED` means X returned no new results 2 times in a row, so the list may hold more. Read it again later without `cursor`.
* `TweetAnalysisPage` carries `unprocessedIds()`, the IDs of the posts or texts the time ran out for. Send them again in `tweetIds`, or those texts in `texts`. They cost nothing.
* The 6 `x.analysis` params take `threadOf`, `repliesBy`, `mediaBy` and `likedBy`, which analyze 1 post's thread or 1 account's replies, media or likes, and `usernames`, `listIds` and `queries`, which analyze several accounts, Lists or X searches as 1 search.
* The 6 `x.analysis` params take `topic()` and `imageShows()`, and `TweetAnalysisPage` carries `topicFilter()` and `imageFilter()`, with the cutoff and counts of each filter.
* `UserRetrieveMentionsParams` takes `ownThreads()`. With `replies` set to `exclude`, `exclude` here also leaves out replies to the author's own posts.
* `PaginatedTweets`, `SportsGamePosts`, `TweetSearchCoverageResponse` and `TweetGetRepliesResponse` carry `hiddenTimeline()`, present on an empty last page when X shows the account's timeline to nobody, so the page doesn't mean the account posted nothing.
* Follower, following, verified follower, list member and list follower pages carry `windowComplete()`, present on the last page of an empty list whose profile counts 0 accounts in it.
* A replies strategy's `stopReason()` can be `REPORTED_HELD`, which says the read already holds every reply X reports.
* Extraction tool types gain `USER_AFFILIATES`.
* `x().tweets().search()` and `x().users().retrieveTweets()`, `retrieveReplies()` and `retrieveMedia()` take `topic` and `imageShows`, which keep only posts about a topic or posts whose photos show something. The page returns `topicFilter()` or `imageFilter()`, and each kept post returns `topicScore()` or `imageScore()`.
* `extractions().run()` and `estimateCost()` take `topic` and `imageShows`, and each extraction job returns `topicFilter()` or `imageFilter()`.
* The docs of `x().tweets().list()`, `x().users().retrieveBatch()` and `retrieveBatchTweets()` drop the limits the API removed, and `retrieveBatchTweets()` now takes a `pageSize` up to 300.
* `monitors().upsert()` creates the monitor of an account or updates it, so the same call twice still leaves 1 monitor. `created()` says which one ran.
* `x().media().download()` takes `imageShows` and returns `imageFilter()`.
* `x().media().download()` returns `unprocessedTweetIds()`, the posts Xquik had no time to read, at no charge. Send them again.
* `x().users().retrieveFollowerAudit()` reads a follower audit of an account, with each follower's class, score and signals.
* `x().users().retrieveInsights()` and `retrieveShadowban()` take `limit`, the number of recent posts to read.
* A user insights sample adds `read()`, the posts the read covered with reposts and the pinned post included. `posts()` counts only those the averages used.
* Extraction results return `isDeleted()`, and `x().getArticle()` returns the article's `unknownCounts()`.
* `x().accountConnectionLinks().create()` makes a link to a page Xquik hosts, where a person connects an X account with no Xquik signup. `retrieve()` reads the link and its status, and `delete()` revokes it. Error codes add `X_ACCOUNT_CONNECT_PERMISSION_REQUIRED` and `X_ACCOUNT_MISMATCH`.
* `x().tweets().create()` takes `mediaIds`, the IDs that `POST /x/media` returns. Send `media` or `mediaIds`, not both. Error codes add `MEDIA_NOT_UPLOADED`.
* `x().tweets().bookmark()` adds `create` and `delete`, which bookmark a post and remove the bookmark through a connected account.
* `x().users().block()` and `x().users().mute()` add `create` and `delete`, which block, unblock, mute and unmute a user through a connected account.
* Each write response's `Action` adds `BOOKMARK`, `UNBOOKMARK`, `BLOCK`, `UNBLOCK`, `MUTE` and `UNMUTE`.
* Extraction results read `possiblySensitive`, `quotedMedia`, `quotedPossiblySensitive` and `quotedPost` with `outputPreset=flat`.
* Post monitors read `authorAffiliate`, the organization badge beside the author's name. `PostCreateParams` takes `isActive`, and `false` creates the monitor paused.
* Media download items read `posterUrl` and `qualities`, the cover image of a video or GIF and the MP4 sizes X stores.
* Follow events carry `followKind` in `data`, which `_additionalProperties()` reads, and it tells a refollow from a return.
* The 6 `x().analysis()` methods take `images` in `analysis`. The AI reads up to 4 images per post at no extra cost, and `false` keeps it to the text. `contextAvailability.media` adds `IMAGES`, for when the AI read them.
* `ExtractionJob`, the `job` of `extractions().retrieve` and the accepted `extractions().run` response read `url`, the job's dashboard page with every row as a file.
* `client.monitors().posts()` adds post monitors. It has `create`, `retrieve`, `update`, `list`, `delete` and `retrieveMetrics`.
* `client.x().sports()` adds NFL & college football reads. It has `listGames`, `retrieveScoreboard`, `retrieveBoxScore`, `retrievePlays`, `retrieveAudience`, `retrieveRoster`, `retrievePlayerProps` and `listPosts`.
* `client.activity()` adds the activity log. `list` returns the account's activity rows, and `retrieve` returns the full record of 1 activity.
* `client.x().users()` adds `retrieveShadowban`, which checks 1 account for a search ban, a search suggestion ban, reply deboosting, a reply lock, a hidden timeline, low engagement, a sensitive flag and withheld countries. `ShadowbanReport` also reads `checkedAt` and `overall`.
* Events read `postId`, `postUrl`, `authorId` and `authorUsername` on post events, and the `post` monitor type. `EventListParams` filters by `postMonitorId`.
* `EventType` adds the 10 post event types, such as `POST_REPLY_NEW`. Account and keyword monitors reject them.
* Posts and embedded posts read `liveEventContext` and `unknownFields`, reaction contexts read `reactedToPost`, and media reads `editedWithNativeEditor`.
* Profile and Space affiliation labels read `auxiliaryLabels`.
* Top-ups and subscriptions take a `currency` from the new `Currency` model, and top-ups take `returnPath`. Their checkouts read `chargedCurrency`, and top-ups read `chargedMinorUnits`.
* `EventStreamParams` takes `include` and `lookBack`.
* `AccountUpdateLocaleParams.Locale` adds `JA`, `KO` and `ZH`.
* Media downloads read `items`, reply pages read `unreachedReplies`, and extraction results read `verifiedType`.
* Every request sends `X-Xquik-SDK: kotlin` beside the platform headers it already sends.
* Communities add the analytics read through `retrieveAnalytics`.
* Posts and embedded posts return `softIntervention`, the label X shows under a post whose reach it limits. Its `text()` returns `SoftIntervention.Text`.
* Posts and embedded posts name the counts X did not send in `unknownCounts`.
* Bulk retry can target specific accounts with `accountIds`.
* Embedded parent, quoted and retweeted posts carry every tweet field and the author.
* Media, avatar and banner uploads accept exactly one URL or file input.
* Media file uploads accept `isLongVideo` and send it as `is_long_video`.
* Support tickets accept attachment streams with a filename and a binary content type.
* `UserProfile.IdentityVerification` adds the optional `overrideVerifiedYear` field for the verification start year X shows.
* `x().tweets()` adds `listTop`, `embed`, `getHiddenReplies`, `getInsights`, `getRetweeterIds`, `checkRepost`, `getSubtitles`, `translate` and `resolveLinks`, with typed params and responses.
* `x().users()` adds `retrieveBatchTweets`, `retrieveAffiliates`, `retrieveArticles`, `retrieveFollowerIds`, `retrieveFollowingIds`, `retrieveHighlights`, `retrieveInsights`, `retrieveListMemberships`, `retrieveLists`, `retrieveLive`, `retrieveSimilar`, `retrieveSubscriptions` and `translateBio`, with typed params and responses.
* `x().communities()` adds `find`, `listPopular`, `listSuggested`, `listTopics` and `searchMembers`, and the new `x().communities().media()` service lists a Community's media posts.
* The shared `Community`, `CommunityPage` and `CommunityTopic` models describe Communities in the new responses.
* `x().lists()` adds `retrieve` and `retrieveSearch`, and `x().dm()` adds `deleteMessage`.
* `x()` adds `autocompleteSearch`, `getHashflags`, `searchPlaces`, `getTrendLocations`, `getTrendsHistory` and `getNewsStoryVersions`.
* `x().getTrends` accepts `at`, `country`, `location`, `fields` and `omit`, and its response adds `capturedAt`, `requestedAt` and `location`.
* `UserProfile`, `SearchTweet`, `TweetDetail` and `TweetMedia` add getters for new API fields.
* 43 read methods add their missing query params or values, such as `fields`, `omit` and `minLikes`.
* `TweetAuthor.toUserProfile` copies every field the 2 models share.
* The new `x().jobs()` service has `retrieve`, `listLocations` and `search` for X job listings.
* The new `x().spaces()` service has `retrieve`, `retrieveReplay` and `search`.
* The new `x().broadcasts()` service has `retrieve`.
* The new `x().communityNotes()` service has `retrieveContributor`, `listContributorNotes` and `listContributorDeletedNotes`.
* The new `x().analysis()` service has `sentiment`, `viralScore`, `brand`, `news`, `marketSignals` and `classify`.
* `events()` adds `stream` for server-sent events. The blocking client returns a `StreamResponse<Event>` to close.
* The async `events().stream` returns a `Flow<Event>`.
* `webhooks()` adds `createTelegramLink`, and `extractions()` adds `cancel`.
* The core module exposes kotlinx-coroutines-core as an API dependency for the async event stream.
* Response models add getters for missing API fields at every depth, and enum models add the API's new values.
* Monitor and extraction requests accept `name` and email filters, and batch user requests accept `usernames`.
* The 19 write methods, such as `x().tweets().create`, take `prefer`. They send it as the `Prefer` header. `wait=<seconds>` asks for the answer within that many seconds, up to 85. A write still running then answers 202 with its status link.
* Error codes gain the 59 codes the API added, such as `PRICE_CHANGED` and `X_COMMUNITY_CREATION_CLOSED`. X takes no new Communities, so `x().communities().create` fails. It answers `x_community_creation_closed` and charges nothing.
* `ExtractionExportResultsParams` takes `compare` & `change` to keep only the rows that differ from another run.
* Exports also filter accounts by `hasWebsite`, `location`, `joinedSince` & `joinedUntil`. `hideInactive` & `hideFake` drop inactive & fake-looking accounts.
* `TweetSearchParams`, `ExtractionRunParams` & `ExtractionEstimateCostParams` take `textOnlyTerms`. It keeps posts whose text, link, card or quote holds 1 of the terms.
* User insights return `medianViews`. Radar item metadata returns `sentiment` & `windows`.

### Bug fixes

* Leading and trailing whitespace and line breaks on an API key or bearer token are ignored, so keys read from files work. An inner line break or another character rejected by HTTP headers throws `IllegalStateException` from `build()` before any request is sent.
* HTTP logs now emit request and response metadata without bodies, including method, path, query parameter names, status, duration, header names, and body size. Logs show values only for a fixed header list and mask other header and query values as `██` alongside `redactedHeaders`. Error logs record error types without changing thrown exceptions.
* Path parameters that are empty, `.`, or `..` now throw `XTwitterScraperInvalidDataException` before a request is sent.
* `Community.MembersFacepile` now deserializes a member preview that carries `username` as `CommunityMemberPreview` instead of an invalid `UserProfile`. Both `isCommunityMemberPreview()` and `validate()` succeed on live community responses.
* A repeated email challenge in `AccountConnectionChallengeSubmitResponse` now validates without connected account details.
* A streamed response's `asSequence()` keeps the response open while a reader iterates it, so a garbage collection mid-read no longer closes the stream before its last event. An unread stream still closes after garbage collection.
* `TicketCreateParams.build()` rejects a blank `body` when no `attachments` are set, and `TicketReplyParams.build()` rejects a blank `body`.
* Media, avatar and banner uploads send JSON for URLs and multipart form data for files.
* File uploads detect PNG, JPEG, GIF, WebP, AVIF and MP4 content and preserve every byte.
* File uploads use `application/octet-stream` and the filename `upload` for unknown content.
* The API fields check records both URL and file uploads and selects each request's content type schema.
* The API fields check treats equivalent path parameter names as the same accepted difference.

### Compatibility

* `MediaUploadParams.url()`, `ProfileUpdateAvatarParams.url()` and `ProfileUpdateBannerParams.url()` now return `String?` instead of `String`. Their builders no longer require `url` and accept exactly one URL or file.
* Media uploads now reject `isLongVideo` without a file.
* `XAccount` and `XAccountDetail` replace a retired connection timestamp field with `connectedAt()`. Update code that read or set the removed timestamp field to use `connectedAt`.
* `accepted-field-differences.json` records the fields, required flags and values kept for existing callers.

### Documentation

* The README title is now "Kotlin X (Twitter) API & Twitter scraper SDK by Xquik".
* The README leads with a working Gradle and Maven setup, pricing per unique, delivered, filter-matching result, TwitterAPI.io migration, guest wallets, MCP setup, and the X Corp non-affiliation notice.
* `CITATION.cff` adds GitHub citation metadata for the X (Twitter) API Kotlin SDK.
* Doc comments reflect current pricing and limits, including 30 credits per hour for an active monitor and up to 10,000 results per extraction result page.

### Chores

* Replace `gradle-wrapper.jar` and `gradlew.bat` with a checksum-verified `./gradlew` launcher for Gradle 9.8.1 and update the Kotlin Gradle plugin to 2.4.21.
* Add a tag-triggered GitHub Actions Maven Central release workflow alongside `bin/release-local`, and harden `bin/release-local` with privileged mode and exact-commit check verification.
* The prefix of the idempotency key that the client can generate is now `xquik-kotlin-retry-`. The client never sends that key by default, so no request changes.
* The SDK now depends on kotlin-stdlib 2.3.21, the latest patch of the 2.3 line, instead of 2.3.20.

## 0.9.3 (2026-08-21)

Full Changelog: [v0.9.2...v0.9.3](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.9.2...v0.9.3)

### Documentation

* point KDocs at the published core module

## 0.9.2 (2026-08-21)

Full Changelog: [v0.9.1...v0.9.2](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.9.1...v0.9.2)

### Documentation

* tighten Kotlin SDK guidance and release evidence

## 0.9.1 (2026-08-18)

Full Changelog: [v0.9.0...v0.9.1](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.9.0...v0.9.1)

### Build System

* update Gradle and patch SDK dependency vulnerabilities ([#48](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/48)) ([9f4d0ae](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/9f4d0aed60db936ede86ec6b55cc451df5b325fd))

## 0.9.0 (2026-08-12)

Full Changelog: [v0.7.3...v0.9.0](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.7.3...v0.9.0)

### Features

* **api:** align reply extraction contracts ([#29](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/29)) ([91e7009](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/91e70090ac1c16f90a81b5a8c2c2cb2ef5250940))
* **api:** api update ([65b66bb](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/65b66bb9d60560b5d3397ede885c9f4995f5dcb5))
* **api:** api update ([35a2e75](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/35a2e75249544679c3d25e77e86397f4340eb2a6))
* **api:** api update ([ffc259e](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/ffc259e017cf627020fe7f745230bdc3d39e6eaf))
* **api:** api update ([84bb6b5](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/84bb6b57e8e9c55153c73feab1a0bc2cd49d72fa))
* **api:** api update ([5821da4](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/5821da4388684547744c9c8d20e9ef0d5eb46bc7))
* **api:** api update ([e8fa9a8](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/e8fa9a8af76f09923a3a4ee2a840920fba68bb28))
* **api:** api update ([6ccf621](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/6ccf621bbc4928f93b6e1fb9bc175cbd2d6bfeb1))
* **api:** api update ([c2c8111](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/c2c811164e84cb26e6ee87c2ef74cf61d9024bbc))
* **api:** api update ([54f12e5](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/54f12e55dc3f68400e664e0e35033684e2f16416))
* **api:** sync public contracts ([651534b](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/651534b8ecece9580cce77491b1085242f897dac))


### Bug Fixes

* escape ampersand in OpenAPI summaries for C# XML docs ([05daa0f](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/05daa0fbe01669f2d2fa48c4b5ee3b15a2229cb2))
* **release:** allow Maven publication propagation ([#31](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/31)) ([fe0a5fb](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/fe0a5fb29b74c97f2d0f89783b3e4d5e496ab191))


### Chores

* add FUNDING.yml pointing to xquik.com ([15bb5bb](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/15bb5bb900d240700b05d0fc317614b63fa8f165))
* **deps:** bump actions/setup-java from 5.6.0 to 5.7.0 ([#44](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/44)) ([0833e42](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/0833e42ff9d11e74f6b28e200551753381f9d05d))
* **deps:** bump github/codeql-action/init from 4.37.2 to 4.37.6 ([#33](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/33)) ([4c00b2c](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/4c00b2cee117eecb8a21d4c81cc0c12164fc015b))
* **deps:** bump github/codeql-action/upload-sarif ([#36](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/36)) ([ccc1714](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/ccc1714034958c4346cfb2bc2fe94719a0966f02))
* **deps:** bump org.apache.logging.log4j:log4j-api ([#20](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/20)) ([1480447](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/14804471b57b6cf7a62d50436b55347a56819877))
* merge main into release branch ([b1cdcd5](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/b1cdcd585ea1769c26fc321660c2855313529703))
* quiet Gradle cache cleanup warnings ([c6dbe09](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/c6dbe097e4ad8ff17bc9e79489494a147dadcce8))
* sync OpenAPI spec ([29f11ac](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/29f11acb8c3731ec2dde83bd859371179de705d6))
* update Gradle actions for Node 24 ([7279992](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/7279992e7359e760d72687d0e59402b56803cfe5))
* wire production_repo for all targets ([d8ccd0a](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/d8ccd0a31351328b69b9afed129c640d4720ac24))


### Documentation

* add Contributor Covenant 2.1 Code of Conduct ([5b5de80](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/5b5de80476afcf2bce31ad3b786c55a46184ad84))
* add DeepWiki badge ([16d59b2](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/16d59b2ee8f442e33f52d9e8b9278d06c9e27537))
* map common X data tasks ([#12](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/12)) ([62064ba](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/62064ba72a08b95917a09845e126b5cd3cf5d22e))
* mark Maven publication pending ([ffbec89](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/ffbec89b4e5001c3cf70b345d2d165f5e50fcedb))

## [0.8.1](https://github.com/stainless-sdks/x-twitter-scraper-kotlin/compare/v0.8.0...v0.8.1) (2026-08-11)

### Features

* **api:** api update ([65b66bb](https://github.com/stainless-sdks/x-twitter-scraper-kotlin/commit/65b66bb9d60560b5d3397ede885c9f4995f5dcb5))
* **api:** clarify idempotent guest checkout replays ([1d1bdd1](https://github.com/stainless-sdks/x-twitter-scraper-kotlin/commit/1d1bdd1f0aef31147b3d33e15d366e1e0f38e0f9))

## [0.8.0](https://github.com/stainless-sdks/x-twitter-scraper-kotlin/compare/v0.7.3...v0.8.0) (2026-08-11)


### Features

* **api:** api update ([35a2e75](https://github.com/stainless-sdks/x-twitter-scraper-kotlin/commit/35a2e75249544679c3d25e77e86397f4340eb2a6))
* **api:** api update ([ffc259e](https://github.com/stainless-sdks/x-twitter-scraper-kotlin/commit/ffc259e017cf627020fe7f745230bdc3d39e6eaf))
* **api:** update generated API surface ([82b98aa](https://github.com/stainless-sdks/x-twitter-scraper-kotlin/commit/82b98aaa6bc2b0d669ef267ab49437953bdb873e))

## 0.7.3 (2026-08-11)

Full Changelog: [v0.7.2...v0.7.3](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.7.2...v0.7.3)

### Chores

* **deps:** bump actions/setup-java from 5.6.0 to 5.7.0 ([#44](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/44)) ([0833e42](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/0833e42ff9d11e74f6b28e200551753381f9d05d))

## 0.7.2 (2026-08-11)

Full Changelog: [v0.7.1...v0.7.2](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.7.1...v0.7.2)

### Chores

* **deps:** bump github/codeql-action/init from 4.37.2 to 4.37.6 ([#33](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/33)) ([4c00b2c](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/4c00b2cee117eecb8a21d4c81cc0c12164fc015b))
* **deps:** bump github/codeql-action/upload-sarif ([#36](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/36)) ([ccc1714](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/ccc1714034958c4346cfb2bc2fe94719a0966f02))

## 0.7.1 (2026-07-31)

Full Changelog: [v0.7.0...v0.7.1](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.7.0...v0.7.1)

### Bug Fixes

* **release:** allow Maven publication propagation ([#31](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/31)) ([fe0a5fb](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/fe0a5fb29b74c97f2d0f89783b3e4d5e496ab191))

## 0.7.0 (2026-07-31)

Full Changelog: [v0.6.1...v0.7.0](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.6.1...v0.7.0)

### Features

* **api:** align reply extraction contracts ([#29](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/29)) ([91e7009](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/91e70090ac1c16f90a81b5a8c2c2cb2ef5250940))

## 0.6.1 (2026-07-30)

Full Changelog: [v0.6.0...v0.6.1](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.6.0...v0.6.1)

## 0.6.0 (2026-07-29)

Full Changelog: [v0.5.5...v0.6.0](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.5.5...v0.6.0)

### Features

* **api:** api update ([f0820ac](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/f0820ac75c9eb2457c342052f4a31392464965d0))
* **api:** api update ([6d0605a](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/6d0605a3909e32fdcb63b1df10353e8e871a2446))

## 0.5.5 (2026-07-28)

Full Changelog: [v0.5.4...v0.5.5](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.5.4...v0.5.5)

### Chores

* **deps:** bump org.apache.logging.log4j:log4j-api ([#20](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/20)) ([1480447](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/14804471b57b6cf7a62d50436b55347a56819877))

## 0.5.4 (2026-07-24)

Full Changelog: [v0.5.3...v0.5.4](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.5.3...v0.5.4)

## 0.5.3 (2026-07-24)

Full Changelog: [v0.5.2...v0.5.3](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.5.2...v0.5.3)

## 0.5.2 (2026-07-23)

Full Changelog: [v0.5.1...v0.5.2](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.5.1...v0.5.2)

### Documentation

* map common X data tasks ([#12](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/issues/12)) ([62064ba](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/62064ba72a08b95917a09845e126b5cd3cf5d22e))

## 0.5.1 (2026-07-22)

Full Changelog: [v0.5.0...v0.5.1](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.5.0...v0.5.1)

### Bug Fixes

* keep generated Kotlin SDK buildable ([a2ff651](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/a2ff6517753db2724fbdbdd3b98a76171f222c39))


### Chores

* sync generated SDK contracts ([f7fed90](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/f7fed908413d584ecc71021805b29ea3e33e9806))
* verify final public contract ([aa88fd9](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/aa88fd95dfe37e0c974761b60fbf285a21b0d6e6))

## 0.5.0 (2026-07-22)

Full Changelog: [v0.4.1...v0.5.0](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.4.1...v0.5.0)

### Features

* **api:** api update ([84bb6b5](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/84bb6b57e8e9c55153c73feab1a0bc2cd49d72fa))
* **api:** api update ([5821da4](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/5821da4388684547744c9c8d20e9ef0d5eb46bc7))
* **api:** api update ([e8fa9a8](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/e8fa9a8af76f09923a3a4ee2a840920fba68bb28))
* **api:** api update ([6ccf621](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/6ccf621bbc4928f93b6e1fb9bc175cbd2d6bfeb1))
* **api:** api update ([c2c8111](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/c2c811164e84cb26e6ee87c2ef74cf61d9024bbc))
* **api:** api update ([54f12e5](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/54f12e55dc3f68400e664e0e35033684e2f16416))
* **api:** propagate durable write actions ([c499ffe](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/c499ffeb726686279da1ab2f0471277cb4211182))
* **api:** propagate production write-action contract ([897d4e7](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/897d4e7bb54ba7da8b02f0a091fcfbd4c95289e6))
* **stlc:** configurable CI runner and private-production-repo support in workflow templates ([09c00b1](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/09c00b1accc595886d209b2ebd201d9fc3ed725e))


### Bug Fixes

* escape ampersand in OpenAPI summaries for C# XML docs ([05daa0f](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/05daa0fbe01669f2d2fa48c4b5ee3b15a2229cb2))
* reconcile generated SDK with release hardening ([96a85a2](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/96a85a262d314e8d55c7d7d92eee15b62ab84c75))


### Chores

* add FUNDING.yml pointing to xquik.com ([15bb5bb](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/15bb5bb900d240700b05d0fc317614b63fa8f165))
* merge main into release branch ([b1cdcd5](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/b1cdcd585ea1769c26fc321660c2855313529703))
* quiet Gradle cache cleanup warnings ([c6dbe09](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/c6dbe097e4ad8ff17bc9e79489494a147dadcce8))
* sync OpenAPI spec ([29f11ac](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/29f11acb8c3731ec2dde83bd859371179de705d6))
* sync repo ([f4c02e0](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/f4c02e0fcfabe815559933c8578d81330d0843ac))
* update Gradle actions for Node 24 ([7279992](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/7279992e7359e760d72687d0e59402b56803cfe5))
* wire production_repo for all targets ([d8ccd0a](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/d8ccd0a31351328b69b9afed129c640d4720ac24))


### Documentation

* add Contributor Covenant 2.1 Code of Conduct ([5b5de80](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/5b5de80476afcf2bce31ad3b786c55a46184ad84))
* add DeepWiki badge ([16d59b2](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/16d59b2ee8f442e33f52d9e8b9278d06c9e27537))
* mark Maven publication pending ([ffbec89](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/ffbec89b4e5001c3cf70b345d2d165f5e50fcedb))

## 0.4.1 (2026-07-14)

Full Changelog: [v0.4.0...v0.4.1](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.4.0...v0.4.1)

### Chores

* align Maven coordinates with the Xquik namespace
* upgrade to Java 26, Gradle 9.6.1, Kotlin 2.4.0, and current stable dependencies
* harden CI and Maven Central publishing
* include Xquik non-affiliation in published POM metadata

## 0.4.0 (2026-04-25)

Full Changelog: [v0.3.0...v0.4.0](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.3.0...v0.4.0)

### Features

* **api:** api update ([84bb6b5](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/84bb6b57e8e9c55153c73feab1a0bc2cd49d72fa))
* **api:** api update ([5821da4](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/5821da4388684547744c9c8d20e9ef0d5eb46bc7))
* **api:** api update ([e8fa9a8](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/e8fa9a8af76f09923a3a4ee2a840920fba68bb28))
* **api:** api update ([6ccf621](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/6ccf621bbc4928f93b6e1fb9bc175cbd2d6bfeb1))


### Bug Fixes

* escape ampersand in OpenAPI summaries for C# XML docs ([05daa0f](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/05daa0fbe01669f2d2fa48c4b5ee3b15a2229cb2))


### Chores

* sync OpenAPI spec ([29f11ac](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/29f11acb8c3731ec2dde83bd859371179de705d6))
* wire production_repo for all targets ([d8ccd0a](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/d8ccd0a31351328b69b9afed129c640d4720ac24))


### Documentation

* add Contributor Covenant 2.1 Code of Conduct ([5b5de80](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/5b5de80476afcf2bce31ad3b786c55a46184ad84))

## 0.3.0 (2026-04-08)

Full Changelog: [v0.2.0...v0.3.0](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.2.0...v0.3.0)

### Features

* **api:** api update ([9d1ef55](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/9d1ef556583c285074991a0af8d64559c74d7967))
* **api:** api update ([3d2120d](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/3d2120d8dc1dae6f0e71ad31cfc69bb15373ea42))
* **api:** api update ([2885113](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/28851131d573dd56211bb28e7a5a8a8fcb1cc2db))
* **api:** api update ([290e4a9](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/290e4a9765c8bb118d1cd1dd4f8043a4319c408b))
* **api:** api update ([f91e85f](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/f91e85ff8d37363b4fb5c7d37685181088308e93))
* **api:** api update ([bb34fdc](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/bb34fdce79d70abc817e5bb418b85f9c5e4c64b8))
* **api:** api update ([b6b837e](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/b6b837e074c07ccd513edb9a96063d3525cdd1fb))
* **api:** api update ([da8016a](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/da8016ac13bde85d698b0627ebe5fbb49c79e67e))


### Chores

* update SDK settings ([2ad7d0b](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/2ad7d0b159f5713bc61f3f33351bf9b250c427ac))

## 0.2.0 (2026-04-01)

Full Changelog: [v0.1.0...v0.2.0](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.1.0...v0.2.0)

### Features

* **api:** api update ([95b89b8](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/95b89b872f04db39ae07e5b240a3163617d22735))
* **api:** api update ([30e1057](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/30e105726a220b09aa5b0ee958d0e0814a3a7cff))


### Chores

* update SDK settings ([c797e8d](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/c797e8da9df9caeb0b940c7bf75e7295991bfb2d))

## 0.1.0 (2026-03-30)

Full Changelog: [v0.0.1...v0.1.0](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/compare/v0.0.1...v0.1.0)

### Features

* **api:** api update ([c2c8111](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/c2c811164e84cb26e6ee87c2ef74cf61d9024bbc))
* **api:** api update ([54f12e5](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/54f12e55dc3f68400e664e0e35033684e2f16416))


### Chores

* update SDK settings ([5d49ec0](https://github.com/Xquik-dev/x-twitter-scraper-kotlin/commit/5d49ec0afd92c452affbb707950e7a2f2381be56))
