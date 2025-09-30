package be.kdg.programming3.projectspring.domain;

public enum Genre {
    ACTION("Action"), ROMANCE("Romance"), COMEDY("Comedy"), HORROR("Horror"), FANTASY("Fantasy"), SCI_FI("Sci-Fi"), THRILLER("Thriller");

    private final String name;

    Genre(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
