package club.model;

public interface Freezable {
    final int MAX_FREEZE_DAYS = 30;
    int freezeDays = 0;

    void freeze(int days);
}
