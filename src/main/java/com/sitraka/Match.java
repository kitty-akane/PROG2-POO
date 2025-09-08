
import java.time.LocalDateTime;
public class Match extends Palmares {
    int id;
    LocalDateTime date;
    String matchLocation;

    matchType matchType;

    public void friendlyMatch() {
        if (match == matchType.FRIENDLY) {
            return victory = null;
        }
    }

    public void officialMatch(){
        if(match == matchType.OFFICIAL){
        }
        
    }

    public void finish() {

    }
}
