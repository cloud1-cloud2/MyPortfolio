
package com.example.myportfolio.repository

import com.example.myportfolio.model.ProjectSummary

interface ProjectRepository {

    suspend fun getProjects(): List<ProjectSummary>
}
