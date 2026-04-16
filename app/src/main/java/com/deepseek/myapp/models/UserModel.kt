package com.deepseek.myapp.models

data class User(
    var fullname: String = "",
    var email: String = "",
    var password: String = "",
    var userId: String = "",
    var role: String = ""
) {
    fun isAdmin(): Boolean = role.equals("admin", ignoreCase = true)
    fun isUser(): Boolean = role.equals("user", ignoreCase = true)
}