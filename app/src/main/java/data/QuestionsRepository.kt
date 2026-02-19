package data

import model.Question

class QuestionsRepository {

    fun getQuestion(): List<Question> {
        val questions = mutableListOf<Question>()

        questions.add(
            Question(
                1,
                "Через какую реку пролегает мост, запечатлённый на купюре номиналом в 5000 рублей?",
                listOf("Амазонка", "Амур - батюшка", "Обь", "Говнотечка"),
                1
            )
        )

        questions.add(
            Question(
                2,
                "Самая высокая гора в мире:",
                listOf("Мой пиструн", "Парнас", "Эверест", "Арарат"),
                0
            )
        )

        questions.add(
            Question(
                2,
                "На каком острове расположен город Кронштадт?",
                listOf("Джава", "Змеиный", "Мадагаскар", "Котлин"),
                3
            )
        )

        return questions.toList()
    }
}
