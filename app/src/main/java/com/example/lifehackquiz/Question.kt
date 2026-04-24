package com.example.lifehackquiz

import java.io.Serializable

/**
 * Data class representing a quiz question.
 *
 * Structure and implementation adapted with assistance from an AI language model
 * (DeepSeek, response to assignment query, 24 April 2026).
 *
 * Reference: DeepSeek, personal communication, 24 Apr. 2026.
 */

data class Question(
    val id: Int,
    val statement: String,
    val isHack: Boolean,      // true = real hack, false = myth
    val explanation: String
) : Serializable   // allows passing whole list via Intent