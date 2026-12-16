package com.vacation.tripinmind.home.model

import com.vacation.tripinmind.model.UserProfile
import com.vacation.tripinmind.model.Vacation

data class HomeUiState(
    val isLoading: Boolean = false,
    val vacations: List<Vacation> = emptyList(),
    val userProfile: UserProfile? = null,
    val sharedVacations: List<Vacation> = emptyList(),
    val selectedFilter: VacationFilter = VacationFilter.PROJECTS
)