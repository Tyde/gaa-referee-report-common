package eu.gaelicgames.referee.data.api

import eu.gaelicgames.referee.data.LocalDateSerializer
import kotlinx.serialization.Serializable
import java.time.LocalDate

/**
 * One row per referee per tournament in the monthly report.
 */
@Serializable
data class MonthlyReportRefereeTournamentDEO(
    val refereeId: Long,
    val refereeName: String,
    val refereeClub: String,
    val tournamentId: Long,
    val tournamentName: String,
    @Serializable(with = LocalDateSerializer::class)
    val tournamentDate: LocalDate,
    val numGames: Int,
    val totalMinutes: Int,
)

/**
 * One summary row per referee in the monthly report.
 */
@Serializable
data class MonthlyReportRefereeSummaryDEO(
    val refereeId: Long,
    val refereeName: String,
    val refereeClub: String,
    val numTournaments: Int,
    val numGames: Int,
    val totalMinutes: Int,
)

/**
 * Complete monthly report for one region.
 */
@Serializable
data class MonthlyReportRegionDEO(
    val regionId: Long,
    val regionName: String,
    val reportMonth: String, // e.g. "2026-12"
    val refereeTournamentRows: List<MonthlyReportRefereeTournamentDEO>,
    val refereeSummaryRows: List<MonthlyReportRefereeSummaryDEO>,
)

/**
 * A configured recipient for the monthly report.
 * A null regionId means the recipient gets reports for ALL regions.
 */
@Serializable
data class MonthlyReportRecipientDEO(
    val id: Long,
    val email: String,
    val regionId: Long? = null,
    val regionName: String? = null,
)

@Serializable
data class NewMonthlyReportRecipientDEO(
    val email: String,
    val regionId: Long? = null,
)

@Serializable
data class DeleteMonthlyReportRecipientDEO(
    val id: Long
)

@Serializable
data class SendMonthlyReportDEO(
    val regionId: Long,
    val yearMonth: String, // e.g. "2026-12"
)
