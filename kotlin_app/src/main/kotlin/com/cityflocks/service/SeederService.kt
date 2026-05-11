package com.cityflocks.service

import com.cityflocks.graphql.User
import com.cityflocks.graphql.Team
import com.cityflocks.graphql.Event
import kotlinx.coroutines.tasks.await
import java.util.UUID

object SeederService {
    private val db = FirestoreService.db

    suspend fun seed() {
        println("Starting Firestore seeding...")

        // 1. Clear existing collections (optional but recommended for clean seed)
        clearCollection("users")
        clearCollection("teams")
        clearCollection("events")

        // 2. Seed Users
        val users = listOf(
            User(UUID.randomUUID().toString(), "cody", "cody@email.com"),
            User(UUID.randomUUID().toString(), "murphy", "murphy@email.com"),
            User(UUID.randomUUID().toString(), "scottlang", "slant@scavengers.com"),
            User(UUID.randomUUID().toString(), "tonystark", "ironman@scavengers.com")
        )

        users.forEach { user ->
            db.collection("users").document(user.id).set(user).get()
        }
        println("Seeded ${users.size} users.")

        // 3. Seed Teams
        val teams = listOf(
            mapOf("id" to UUID.randomUUID().toString(), "name" to "Alpha Squad", "memberIds" to listOf(users[0].id, users[1].id)),
            mapOf("id" to UUID.randomUUID().toString(), "name" to "ScAvengers", "memberIds" to listOf(users[2].id, users[3].id))
        )

        teams.forEach { team ->
            db.collection("teams").document(team["id"] as String).set(team).get()
        }
        println("Seeded ${teams.size} teams.")

        // 4. Seed Events
        val events = listOf(
            Event(UUID.randomUUID().toString(), "Global Flocking", "Annual bird migration synchronization."),
            Event(UUID.randomUUID().toString(), "Firestore Workshop", "Learning NoSQL modeling in Kotlin.")
        )

        events.forEach { event ->
            db.collection("events").document(event.id).set(event).get()
        }
        println("Seeded ${events.size} events.")

        println("Seeding complete!")
    }

    private fun clearCollection(collectionName: String) {
        val collection = db.collection(collectionName)
        val documents = collection.listDocuments()
        documents.forEach { it.delete().get() }
    }
}
