package com.cityflocks.graphql

import com.cityflocks.service.FirestoreService
import com.expediagroup.graphql.server.operations.Mutation
import java.util.UUID

class RootMutation : Mutation {
    private val db = FirestoreService.db

    suspend fun createTeam(name: String, userId: String): Team {
        val teamId = UUID.randomUUID().toString()
        val teamData = mapOf(
            "id" to teamId,
            "name" to name,
            "memberIds" to listOf(userId)
        )
        
        // Write to Firestore
        db.collection("teams").document(teamId).set(teamData).get()
        
        return Team(id = teamId, name = name)
    }

    suspend fun addUserToTeam(teamId: String, userId: String): User {
        val teamRef = db.collection("teams").document(teamId)
        val userRef = db.collection("users").document(userId)
        
        // Use a transaction for consistency
        db.runTransaction { transaction ->
            val teamDoc = transaction.get(teamRef).get()
            val currentMembers = teamDoc.get("memberIds") as? List<String> ?: emptyList()
            
            if (!currentMembers.contains(userId)) {
                transaction.update(teamRef, "memberIds", currentMembers + userId)
            }
        }.get()
        
        val userDoc = userRef.get().get()
        return User(
            id = userDoc.id,
            name = userDoc.getString("name") ?: "",
            email = userDoc.getString("email") ?: ""
        )
    }
}
