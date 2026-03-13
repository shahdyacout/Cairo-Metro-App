package domain.usecases;

import domain.MetroRepository;
import domain.model.Stations
import domain.model.MetroLine;

class GetFirstStationUseCase ( val repo :MetroRepository){
    fun execute(line : MetroLine): String {
        return repo.getStations()
            .filter { it.line == line}
            .minBy { it.order}
            .name
    }
}
