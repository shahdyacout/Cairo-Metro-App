package domain.usecases

import domain.model.Stations

import java.util.*
import kotlin.collections.emptyList
import kotlin.collections.filter

class BFSUseCase {

    fun execute(
        start: Stations,
        end: Stations,
        stations: List<Stations>
    ): List<Stations>? {

        val queue: Queue<List<Stations>> = LinkedList()
        val visited = mutableSetOf<Stations>()

        queue.add(listOf(start))

        while (queue.isNotEmpty()) {

            val path = queue.poll()
            val current = path.last()

            if (current == end)
                return path

            if (current in visited)
                continue

            visited.add(current)

            val neighbors = getNeighbors(current, stations)

            neighbors.forEach {
                queue.add(path + it)
            }
        }

        return null
    }


    private fun getNeighbors(
        station: Stations,
        stations: List<Stations>
    ): List<Stations> {

        val sameLine = stations.filter {
            it.line == station.line &&
                    (it.order == station.order + 1 ||
                            it.order == station.order - 1)
        }

        val transfers = if (station.isTransfer)
            stations.filter {
                it.name == station.name &&
                        it.line != station.line
            }
        else emptyList()

        return sameLine + transfers
    }
}