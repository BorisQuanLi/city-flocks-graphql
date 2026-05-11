package com.cityflocks

import com.cityflocks.graphql.RootMutation
import com.cityflocks.graphql.RootQuery
import com.cityflocks.service.SeederService
import com.expediagroup.graphql.server.ktor.GraphQL
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.callloging.*
import io.ktor.server.routing.*
import io.ktor.server.response.*
import kotlinx.coroutines.runBlocking

fun main() {
    if (System.getProperty("seed") == "true") {
        runBlocking {
            SeederService.seed()
        }
    }

    embeddedServer(Netty, port = 8080, host = "0.0.0.0", module = Application::module)
        .start(wait = true)
}

fun Application.module() {
    install(CallLogging)
    
    install(GraphQL) {
        schema {
            packages = listOf("com.cityflocks.graphql")
            queries = listOf(RootQuery())
            mutations = listOf(RootMutation())
        }
    }
    
    routing {
        get("/") {
            call.respondText("City Flocks Kotlin Server is running!")
        }
        
        get("/seed") {
            SeederService.seed()
            call.respondText("Database seeded successfully!")
        }
    }
}
