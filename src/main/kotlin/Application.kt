package io.github.ivanlardis.ai24d

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.html.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.html.*

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    routing {
        get("/") {
            call.respondHtml {
                head {
                    title { +"ai-24-d" }
                }
                body {
                    h1 { +"Welcome to ai-24-d!" }
                    p { +"Веб морда5 создание репы и настройка деплоя на vps" }
                    p {
                        +"Stack: Ktor + Exposed + PostgreSQL + Nginx"
                    }
                }
            }
        }
    }
}
