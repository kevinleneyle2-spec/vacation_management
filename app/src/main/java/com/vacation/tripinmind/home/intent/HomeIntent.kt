package com.vacation.tripinmind.home.intent

import com.vacation.tripinmind.home.model.VacationFilter
import com.vacation.tripinmind.model.Vacation

sealed class HomeIntent {
    data class DeleteVacation(val vacationDto: Vacation) : HomeIntent()
    data class ArchiveVacation(val vacationDto: Vacation) : HomeIntent()
    data class ToggleShowVacationFilter(val vacationFilter: VacationFilter) : HomeIntent()
}