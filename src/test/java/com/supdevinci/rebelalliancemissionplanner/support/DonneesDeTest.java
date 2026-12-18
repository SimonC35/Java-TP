package com.supdevinci.rebelalliancemissionplanner.support;

import java.util.Set;

import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Equipage;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

// Jeu de données partagé par les tests ; les identifiants sont ceux du catalogue (mock/ côté main).
public final class DonneesDeTest {

    public static final int HOTH_ID = 4;
    public static final int FALCON_ID = 10;
    public static final int XWING_ID = 12;
    public static final int TRANSPORT_ID = 17;
    public static final int ETOILE_NOIRE_ID = 9;
    public static final int HAN_SOLO_ID = 14;
    public static final int INCONNU_ID = 999;

    public static final Planete HOTH = new Planete(HOTH_ID, "Hoth");
    public static final Vaisseau FALCON = new Vaisseau(FALCON_ID, "Millennium Falcon", 6);
    public static final Vaisseau XWING = new Vaisseau(XWING_ID, "X-wing", 0);
    public static final Personnage HAN_SOLO = new Personnage(HAN_SOLO_ID, "Han Solo");
    public static final Equipage EQUIPAGE = new Equipage(Set.of(HAN_SOLO));

    public static final Mission EVACUATION = new Mission(1, "Évacuation de Hoth", StatutMission.PLANIFIEE,
            HOTH, FALCON, EQUIPAGE);
    public static final Mission EVACUATION_TERMINEE = new Mission(1, "Évacuation de Hoth", StatutMission.TERMINEE,
            HOTH, FALCON, EQUIPAGE);

    private DonneesDeTest() {
    }
}
