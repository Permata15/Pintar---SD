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
                assertEquals("Expected 15 questions for $subject ${tier.level}", 15, session.size)
                assertEquals("Duplicate prompts in $subject ${tier.level}", session.size, session.map { it.prompt + it.arabicDisplay + it.visualGroup1Count + it.options.joinToString { o -> o.text } }.toSet().size)
                session.forEach { question ->
                    assertTrue("Too few options ${question.id}", question.options.size >= 2)
                    assertEquals("Duplicate option text ${question.id}", question.options.size, question.options.map { it.text }.toSet().size)
                    assertTrue(
                        "Invalid correctIndex for ${question.id}",
                        question.correctIndex in question.options.indices
                    )
                    assertTrue(question.prompt.isNotBlank())
                    assertTrue(question.explanation.isNotBlank())
                }
            }
        } } finally {
            java.io.File("build/question-dump.txt").writeText(dump.toString())
        }
    }

    @Test
    fun everySubjectHasAudioFlashCards() {
        Subject.entries.forEach { subject ->
            val cards = CurriculumRepository.getFlashCards(subject)
            assertTrue("Expected flashcards for $subject", cards.size >= 4)
        }
    }
}
