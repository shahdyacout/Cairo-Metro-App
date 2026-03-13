package domain.usecases

import domain.model.MetroLine
import domain.model.RoutResult
import domain.model.Stations

class GetDirectionUseCase(
    private val getFirstStationUseCase: GetFirstStationUseCase,
    private val getLastStationUseCase: GetLastStationUseCase
) {
    fun execute(
        current: Stations,
        next: Stations,
    ): String {
        val first = getFirstStationUseCase.execute(current.line)

        val last = getLastStationUseCase.execute(current.line)

        return if (next.order > current.order)
            last
        else
            first
    }
}