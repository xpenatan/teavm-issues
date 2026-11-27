package repro

import com.badlogic.gdx.ApplicationAdapter
import com.github.xpenatan.gdx.teavm.backends.web.WebApplication
import com.github.xpenatan.gdx.teavm.backends.web.WebApplicationConfiguration
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.decodeFromJsonElement

fun main() {
    WebApplication(object : ApplicationAdapter() {
        override fun create() {
            Json.decodeFromJsonElement<Int>(JsonPrimitive(1))
        }
    }, WebApplicationConfiguration("canvas"))
}
