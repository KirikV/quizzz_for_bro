package model

data class Question(
    val id : Int,
    val text: String,
    val answers: List<String>,
    val correctIdAnswer: Int
) {}
