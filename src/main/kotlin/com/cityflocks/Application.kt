package com.cityflocks

import com.cityflocks.graphql.RootQuery
import com.expediagroup.graphql.server.ktor.GraphQL
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.callloging.*
import io.ktor.server.routing.*
import io.ktor.server.response.*

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    install(CallLogging)
    
    install(GraphQL) {
        schema {
            packages = listOf("com.cityflocks.graphql")
            queries = listOf(RootQuery())
        }
    }
    
    routing {
        get("/") {
            call.respondText("City Flocks Kotlin Server is running!")
        }
        
        post("/graphql") {
            // The GraphQL plugin handles the POST /graphql endpoint automatically
        }
        
        get("/sdl") {
             // Optional: endpoint to view SDL
        }
    }
}
