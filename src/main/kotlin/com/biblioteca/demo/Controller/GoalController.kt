package com.biblioteca.demo.Controller

import com.biblioteca.demo.Model.ReadingGoal
import com.biblioteca.demo.repository.GoalRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/goals")
@CrossOrigin(origins = ["*"])
class GoalController(private val goalRepository: GoalRepository) {

    @GetMapping
    fun getGoals(): List<ReadingGoal> = goalRepository.findAll()

    @PostMapping
    fun addGoal(@RequestBody goal: ReadingGoal): ReadingGoal = goalRepository.save(goal)

    @PutMapping("/{id}")
    fun updateGoal(@PathVariable id: Long, @RequestBody updatedGoal: ReadingGoal): ReadingGoal {
        val existing = goalRepository.findById(id)
        return if (existing.isPresent) {
            val goalToSave = existing.get().copy(
                description = updatedGoal.description,
                completed = updatedGoal.completed
            )
            goalRepository.save(goalToSave)
        } else {
            goalRepository.save(updatedGoal.copy(id = id))
        }
    }
    @DeleteMapping("/{id}")
    fun deleteGoal(@PathVariable id: Long) = goalRepository.deleteById(id)
}