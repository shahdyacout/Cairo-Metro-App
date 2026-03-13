package domain.usecases

import domain.MetroRepository
import domain.model.MetroLine





class GetLastStationUseCase(val repo: MetroRepository) {

    fun execute(line: MetroLine): String {
        return repo.getStations()
            .filter { it.line == line }
            .maxBy { it.order }
            .name
    }
}