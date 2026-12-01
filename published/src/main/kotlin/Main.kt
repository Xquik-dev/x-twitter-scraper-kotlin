import com.sun.net.httpserver.HttpServer
import com.x_twitter_scraper.api.client.XTwitterScraperClient
import com.x_twitter_scraper.api.client.okhttp.XTwitterScraperOkHttpClient
import com.x_twitter_scraper.api.errors.XTwitterScraperServiceException
import com.x_twitter_scraper.api.models.EventType
import com.x_twitter_scraper.api.models.monitors.MonitorCreateParams
import com.x_twitter_scraper.api.models.x.tweets.TweetSearchParams
import com.x_twitter_scraper.api.models.x.tweets.TweetSearchResponse
import java.io.File
import java.net.InetSocketAddress

const val TWEETS =
    """{"tweets":[{"id":"1234567890","text":"Grüße 🚀","likeCount":42,"retweetCount":5,"replyCount":3,"quoteCount":1,"viewCount":1500,"bookmarkCount":2,"createdAt":"2026-11-30T10:00:00.000Z","author":{"id":"44196397","username":"elonmusk","name":"Elon Musk"}}],"has_next_page":true,"next_cursor":"DAACCgACGRElMJcAAA"}"""
const val MONITOR =
    """{"id":"7","username":"nasa","xUserId":"11348282","eventTypes":["tweet.new"],"isActive":true,"createdAt":"2026-11-30T10:00:00.000Z","nextBillingAt":"2026-12-30T10:00:00.000Z"}"""

fun jar(name: String) =
    println("JACKSON " + File(Class.forName(name).protectionDomain.codeSource.location.toURI()).name)

suspend fun main() {
    jar("com.fasterxml.jackson.core.JsonFactory")
    jar("com.fasterxml.jackson.databind.ObjectMapper")
    jar("com.fasterxml.jackson.annotation.JsonProperty")
    jar("com.fasterxml.jackson.datatype.jdk8.Jdk8Module")
    jar("com.fasterxml.jackson.datatype.jsr310.JavaTimeModule")
    jar("com.fasterxml.jackson.module.kotlin.KotlinModule")

    val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
    server.createContext("/") { exchange ->
        val sent = exchange.requestBody.readAllBytes().decodeToString()
        val path = exchange.requestURI.path
        println("REQUEST ${exchange.requestMethod} ${exchange.requestURI} $sent")
        val status = if (path.endsWith("/missing")) 404 else 200
        val answer =
            when {
                status == 404 -> """{"error":"user_not_found"}"""
                path.endsWith("/search") -> TWEETS
                else -> MONITOR
            }
        val bytes = answer.encodeToByteArray()
        exchange.responseHeaders.set("Content-Type", "application/json")
        exchange.sendResponseHeaders(status, bytes.size.toLong())
        exchange.responseBody.write(bytes)
        exchange.close()
    }
    server.start()
    System.setProperty("xtwitterscraper.apiKey", "stub-value")
    System.setProperty("xtwitterscraper.baseUrl", "http://127.0.0.1:${server.address.port}/api/v1")

    readme.search.main()
    readme.coroutines.main()

    val client: XTwitterScraperClient = XTwitterScraperOkHttpClient.fromEnv()
    val result: TweetSearchResponse =
        client.x().tweets().search(TweetSearchParams.builder().q("from:elonmusk").build())
    result.validate()
    val text = result.asPaginatedTweets().tweets()[0].text()
    println("TWEET " + java.util.HexFormat.of().formatHex(text.encodeToByteArray()))

    val monitor =
        client.monitors().create(
            MonitorCreateParams.builder().username("nasa").addEventType(EventType.TWEET_NEW).build()
        )
    monitor.validate()
    println("MONITOR ${monitor.createdAt()} ${monitor.eventTypes()}")

    try {
        client.x().users().retrieve("missing")
        println("ERROR none")
    } catch (error: XTwitterScraperServiceException) {
        println("ERROR ${error::class.simpleName} ${error.statusCode()}")
    }

    client.close()
    server.stop(0)
}
