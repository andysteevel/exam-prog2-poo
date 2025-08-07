package school.hei;

import java.time.LocalDate;

public abstract class MatchOfficiel extends Match {
    private combatant combatant1 ;
    private combatant combatant2;


    public MatchOfficiel(int id, String name, LocalDate date, String endroit) {
        super( id,name, date, endroit);

    }

    void officiel() {
        if(combatant1>combatant2) {}
    }
}
