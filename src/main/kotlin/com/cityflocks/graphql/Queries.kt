package com.cityflocks.graphql

import com.expediagroup.graphql.server.operations.Query

class RootQuery : Query {
    fun availableUsers(): List<User> = emptyList() // TODO: Implement with Firestore
    fun user(id: String): User? = null
    fun events(): List<Event> = emptyList()
    fun event(id: String?): Event? = null
    fun teams(): List<Team> = emptyList()
    fun team(id: String): Team? = null
}

data class User(val id: String, val name: String, val email: String)
data class Event(val id: String, val name: String, val description: String)
data class Team(val id: String, val name: String)
