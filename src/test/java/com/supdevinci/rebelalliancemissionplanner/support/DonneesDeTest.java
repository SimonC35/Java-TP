package com.supdevinci.rebelalliancemissionplanner.support;

import static com.supdevinci.rebelalliancemissionplanner.catalogue.IdentifiantSwapi.personnage;
import static com.supdevinci.rebelalliancemissionplanner.catalogue.IdentifiantSwapi.planete;
import static com.supdevinci.rebelalliancemissionplanner.catalogue.IdentifiantSwapi.vaisseau;

import java.util.Set;
import java.util.UUID;

import com.supdevinci.rebelalliancemissionplanner.model.Equipage;
import com.supdevinci.rebelalliancemissionplanner.model.Mission;
import com.supdevinci.rebelalliancemissionplanner.model.Personnage;
import com.supdevinci.rebelalliancemissionplanner.model.Planete;
import com.supdevinci.rebelalliancemissionplanner.model.StatutMission;
import com.supdevinci.rebelalliancemissionplanner.model.Vaisseau;

// Jeu de données partagé par les tests ; les identifiants sont ceux du catalogue (catalogue/ côté main).
public final class DonneesDeTest {

    public static final UUID HOTH_ID = planete(4);

    public static final UUID ETOILE_NOIRE_ID = vaisseau(9);
    public static final UUID FALCON_ID = vaisseau(10);
    public static final UUID XWING_ID = vaisseau(12);
    public static final UUID TRANSPORT_ID = vaisseau(17);

    public static final UUID LUKE_ID = personnage(1);
    public static final UUID LEIA_ID = personnage(5);
    public static final UUID BIGGS_ID = personnage(9);
    public static final UUID CHEWBACCA_ID = personnage(13);
    public static final UUID HAN_SOLO_ID = personnage(14);
    public static final UUID WEDGE_ID = personnage(18);
    public static final UUID PORKINS_ID = personnage(19);
    public static final UUID LANDO_ID = personnage(25);

    public static final UUID INCONNU_ID = UUID.fromString("00000000-0000-0000-0000-000000000999");
    public static final UUID EVACUATION_ID = UUID.fromString("6f1c2b3a-4d5e-4f60-8a71-b2c3d4e5f601");

    public static final Planete HOTH = new Planete(HOTH_ID, "Hoth");
    public static final Vaisseau FALCON = new Vaisseau(FALCON_ID, "Millennium Falcon", 6);
    public static final Vaisseau XWING = new Vaisseau(XWING_ID, "X-wing", 0);
    public static final Personnage HAN_SOLO = new Personnage(HAN_SOLO_ID, "Han Solo");
    public static final Equipage EQUIPAGE = new Equipage(Set.of(HAN_SOLO));

    public static final Mission EVACUATION = new Mission(EVACUATION_ID, "Évacuation de Hoth",
            StatutMission.PLANIFIEE, HOTH, FALCON, EQUIPAGE);
    public static final Mission EVACUATION_TERMINEE = new Mission(EVACUATION_ID, "Évacuation de Hoth",
            StatutMission.TERMINEE, HOTH, FALCON, EQUIPAGE);

    private DonneesDeTest() {
    }
}
