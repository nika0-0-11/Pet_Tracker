package com.gvozdeva.pet_tracker.data

data class Pet(
    val name: String = "Дрифтер",
    val breed: String = "Бельгийская овчарка",
    val age: Int = 2,
    val weight: Float = 25f,
)

data class PetAction(
    val id: String,
    val type: ActionType,
    val timestamp: Long,
    val comment: String = ""
)

enum class ActionType {
    FEED,
    WALK,
    MEDICINE,
    PLAY
}

object PetDataStore {
    var pet = Pet()

    val actions = mutableListOf<PetAction>()

    fun addAction(action: PetAction) {
        actions.add(0, action)
    }

    fun getTodayActions(): List<PetAction> {
        val currentTime = System.currentTimeMillis()
        val oneDayInMillis = 24 * 60 * 60 * 1000

        return actions.filter {
            currentTime - it.timestamp < oneDayInMillis
        }
    }
}