package com.cityflocks.graphql

import com.cityflocks.service.FirestoreService
import com.expediagroup.graphql.server.operations.Query
import kotlinx.coroutines.tasks.await

class RootQuery : Query {
    private val db = FirestoreService.db

    suspend fun availableUsers(): List<User> {
        return db.collection("users")
            .get()
            .get() // Get the result of the ApiFuture
            .documents
            .map { doc ->
                User(
                    id = doc.id,
                    name = doc.getString("name") ?: "",
                    email = doc.getString("email") ?: ""
                )
            }
    }

    suspend fun user(id: String): User? {
        val doc = db.collection("users").document(id).get().get()
        return if (doc.exists()) {
            User(
                id = doc.id,
                name = doc.getString("name") ?: "",
                email = doc.getString("email") ?: ""
            )
        } else null
    }

    suspend fun events(): List<Event> {
        return db.collection("events")
            .get()
            .get()
            .documents
            .map { doc ->
                Event(
                    id = doc.id,
                    name = doc.getString("name") ?: "",
                    description = doc.getString("description") ?: ""
                )
            }
    }

    suspend fun teams(): List<Team> {
        return db.collection("teams")
            .get()
            .get()
            .documents
            .map { doc ->
                Team(
                    id = doc.id,
                    name = doc.getString("name") ?: ""
                )
            }
    }

    suspend fun team(id: String): Team? {
        val doc = db.collection("teams").document(id).get().get()
        return if (doc.exists()) {
            Team(
                id = doc.id,
                name = doc.getString("name") ?: ""
            )
        } else null
    }
}

data class User(val id: String, val name: String, val email: String)
data class Event(val id: String, val name: String, val description: String)
data class Team(val id: String, val name: String)
