public class Palmares {
    int victory;
    int defeat;
    int equality;

    public int getVictory() {
        return victory;
    }

    public int getDefeat() {
        return defeat;
    }

    public int getEquality() {
        return equality;
    }

    public Palmares(int victory, int defeat, int equality) {
        this.victory = victory;
        this.defeat = defeat;
        this.equality = equality;
    }

    public int victoryPoint() {
        let wins = 0;
        if(victory > 0){
            return victory++;
        } 
        else if ( victory < 0){
            return defeat++;
        }
        else if ( victory = 0){
            return equality;
        }
    }
}
