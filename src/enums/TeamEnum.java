package enums;

public enum TeamEnum {
    FIRST("branco"),
    SECOND("preto");

    private final String colorTeam;

    TeamEnum(String colorTeam) {
        this.colorTeam = colorTeam;
    }

    public String getColorTeam() {
        return colorTeam;
    }
}
