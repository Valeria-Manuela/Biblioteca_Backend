package com.biblioteca.demo.repository

import com.biblioteca.demo.Model.ReadingGoal
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface GoalRepository : JpaRepository<ReadingGoal, String>