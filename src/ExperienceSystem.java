public class ExperienceSystem {
    private int xp = 0;

    public int getXp() {
        return xp;
    }
    public void addXp(int amount) {
    if (amount > 0) {
        xp += amount;
    }
}
    public int getLevel() {
    return xp / 100 + 1;
}
}
