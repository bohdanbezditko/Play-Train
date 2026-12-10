public class WorkoutEntry {

    private String exercise;
    private int sets;
    private int repetitions;

    public WorkoutEntry(String exercise, int sets, int repetitions) {
        this.exercise = exercise;
        this.sets = sets;
        this.repetitions = repetitions;
    }
public int getTotalRepetitions() {
    return sets * repetitions;
}
}