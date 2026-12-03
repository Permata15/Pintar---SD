package com.example

import com.example.domain.CurriculumRepository
import com.example.domain.DifficultyTier
import com.example.domain.QuestionGenerator
import com.example.domain.Subject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun everySubjectAndLevelProvidesFifteenValidQuestions() {
        assertEquals(25, DifficultyTier.entries.size)
        val dump = StringBuilder()
        val problems = mutableListOf<String>()
        try { Subject.entries.forEach { subject ->
            DifficultyTier.entries.forEach { tier ->
                val session = CurriculumRepository.getQuizSession(subject, tier)
                dump.append("\n===== ${subject.name} JENJANG ${tier.level}: ${QuestionGenerator.topicFor(subject, tier.level)} =====\n")
                session.forEachIndexed { i, q ->
                    dump.append("${i + 1}. ${q.prompt.replace("\n", " / ")}")
                    q.arabicDisplay?.let { dump.append(" [$it]") }
                    q.visualGroup1Emoji?.let { dump.append(" [${it}x${q.visualGroup1Count}${q.visualOperator ?: ""}${q.visualGroup2Emoji ?: ""}x${q.visualGroup2Count}]") }
                    dump.append("\n   ")
                    q.options.forEachIndexed { oi, o -> dump.append(if (oi == q.correctIndex) "[*${o.text}*] " else "${o.text} | ") }
                    dump.append("\n")
                }
                if (session.size != QuestionGenerator.questionsPerLevel(subject)) problems.add("COUNT $subject ${tier.level}: ${session.size}")
                if (session.map { it.prompt + it.arabicDisplay + it.visualGroup1Emoji + it.visualGroup1Count + it.options.joinToString { o -> o.text } }.toSet().size != session.size) problems.add("DUP $subject ${tier.level}")
                session.forEach { question ->
                    if (question.options.size < 2) problems.add("FEW ${question.id}")
                    if (question.options.map { it.text }.toSet().size != question.options.size) problems.add("DUPOPT ${question.id}")
                    assertTrue(
                        "Invalid correctIndex for ${question.id}",
                        question.correctIndex in question.options.indices
                    )
                    assertTrue(question.prompt.isNotBlank())
                    assertTrue(question.explanation.isNotBlank())
                }
            }
        } } finally {
            java.io.File("build/question-dump.txt").writeText("PROBLEMS: $problems\n" + dump.toString())
        }
        assertTrue("Problems: $problems", problems.isEmpty())
    }

    @Test
    fun everySubjectHasAudioFlashCards() {
        Subject.entries.forEach { subject ->
            val cards = CurriculumRepository.getFlashCards(subject)
            assertTrue("Expected flashcards for $subject", cards.size >= 4)
        }
    }
}
