package entity;

public enum TeamEnum {
    WHITE("brancas"),
    BLACK("preto");

    private final String colorTeam;

    TeamEnum(String colorTeam) {
        this.colorTeam = colorTeam;
    }

    public String getColorTeam() {
        return colorTeam;
    }
}
