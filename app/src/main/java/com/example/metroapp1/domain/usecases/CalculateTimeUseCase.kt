package domain.usecases

import domain.MetroRepository

class CalculateTimeUseCase(
    private val repo: MetroRepository,
) {

    fun execute(count: Int) =
        count * repo.getTravelTime()
}