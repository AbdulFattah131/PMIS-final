package com.example.pmis_android_studio.utils

enum class SuggestionType {
    PRODUCTIVITY, REINFORCEMENT
}

data class SmartSuggestion(val text: String, val type: SuggestionType)

object SmartSuggestions {

    val allSuggestions = listOf(
        // ----- PRODUCTIVITY -----
        SmartSuggestion("Focus on high-priority tasks", SuggestionType.PRODUCTIVITY),
        SmartSuggestion("Review pending approvals", SuggestionType.PRODUCTIVITY),
        SmartSuggestion("Plan tomorrow’s agenda", SuggestionType.PRODUCTIVITY),
        SmartSuggestion("Break large tasks into smaller steps", SuggestionType.PRODUCTIVITY),
        SmartSuggestion("Eliminate distractions for the next 30 mins", SuggestionType.PRODUCTIVITY),
        SmartSuggestion("Organize your workspace for efficiency", SuggestionType.PRODUCTIVITY),
        SmartSuggestion("Set reminders for incomplete tasks", SuggestionType.PRODUCTIVITY),
        SmartSuggestion("Delegate tasks that can be delegated", SuggestionType.PRODUCTIVITY),
        SmartSuggestion("Prioritize tasks by urgency and impact", SuggestionType.PRODUCTIVITY),
        SmartSuggestion("Take a short break to reset focus", SuggestionType.PRODUCTIVITY),

        // ----- REINFORCEMENT -----
        SmartSuggestion("Great job completing tasks today!", SuggestionType.REINFORCEMENT),
        SmartSuggestion("You’re on track! Keep the momentum going", SuggestionType.REINFORCEMENT),
        SmartSuggestion("Celebrate small wins and progress", SuggestionType.REINFORCEMENT),
        SmartSuggestion("Review what you accomplished today", SuggestionType.REINFORCEMENT),
        SmartSuggestion("Share your progress with a colleague or team", SuggestionType.REINFORCEMENT),
        SmartSuggestion("Reflect on lessons learned from completed tasks", SuggestionType.REINFORCEMENT),
        SmartSuggestion("Plan a reward for completing your goals", SuggestionType.REINFORCEMENT),
        SmartSuggestion("Optimize future tasks based on today’s experience", SuggestionType.REINFORCEMENT),
        SmartSuggestion("Prepare for tomorrow with confidence", SuggestionType.REINFORCEMENT),
        SmartSuggestion("Keep building positive productivity habits", SuggestionType.REINFORCEMENT)
    )

    fun getTopSuggestions(tasksDone: Int, totalTasks: Int, topN: Int = 3): List<SmartSuggestion> {
        if (totalTasks == 0) return emptyList()

        val score = tasksDone.toFloat() / totalTasks.toFloat()
        val filtered = if (score < 0.5f) {
            allSuggestions.filter { it.type == SuggestionType.PRODUCTIVITY }
        } else {
            allSuggestions.filter { it.type == SuggestionType.REINFORCEMENT }
        }
        return filtered.take(topN)
    }
}
