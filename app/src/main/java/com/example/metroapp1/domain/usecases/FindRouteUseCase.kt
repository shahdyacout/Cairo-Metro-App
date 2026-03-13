package domain.usecases

import domain.MetroRepository
import domain.model.*

class FindRouteUseCase(
    private val repo: MetroRepository,
    private val calculateFareUseCase: CalculateFareUseCase,
    private val calculateTimeUseCase: CalculateTimeUseCase,
    private val bfsUseCase: BFSUseCase
) {

    operator fun invoke(
        startName: String,
        endName: String
    ): RoutResult {

        val stations = repo.getStations()

        val start = stations.find { it.name.equals(startName.trim(), true) }
            ?: return RoutResult.Error("Start station not found")

        val end = stations.find { it.name.equals(endName.trim(), true) }
            ?: return RoutResult.Error("End station not found")

        val path = bfsUseCase.execute(start, end, stations)
            ?: return RoutResult.Error("No route found")


        val fare = calculateFareUseCase.execute(path.size)
        val time = calculateTimeUseCase.execute(path.size - 1)

        return RoutResult.Success(
            stations = path,
            fare = fare,
            time = time
        )
    }
}
