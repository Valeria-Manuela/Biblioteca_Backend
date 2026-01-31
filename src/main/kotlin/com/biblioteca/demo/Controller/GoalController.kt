package com.biblioteca.demo.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

import com.biblioteca.demo.Model.ReadingGoal
import com.biblioteca.demo.repository.GoalRepository
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/goals")
class GoalController(private val goalRepository: GoalRepository) {

    @GetMapping
    fun getGoals(): List<ReadingGoal> = goalRepository.findAll()

    @PostMapping
    fun addGoal(@RequestBody goal: ReadingGoal): ReadingGoal {
        return goalRepository.save(goal)
    }

    @DeleteMapping("/{id}")
    fun deleteGoal(@PathVariable id: String) {
        goalRepository.deleteById(id)
    }
}