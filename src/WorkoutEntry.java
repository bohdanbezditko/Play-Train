public class WorkoutEntry {

    private String exercise;
    private int sets;
    private int repetitions;

public WorkoutEntry(String exercise, int sets, int repetitions) {
    if (exercise == null || exercise.trim().isEmpty()) {
        throw new IllegalArgumentException("Exercise name is required");
    }

    if (sets <= 0 || repetitions <= 0) {
        throw new IllegalArgumentException("Invalid workout values");
    }

    this.exercise = exercise;
    this.sets = sets;
    this.repetitions = repetitions;
}
public int getTotalRepetitions() {
    return sets * repetitions;
}
}