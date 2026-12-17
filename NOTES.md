Notes TP jour 1

1. Où vit chaque règle ?

On a mis toutes les règles dans le service, au moment de créer la mission. Mission et Equipage servent juste à contenir les données.
Pour R1 le service va chercher dans le catalogue, et pour R3 il demande au repository si le vaisseau est déjà pris, parce qu'une mission ne connaît pas les autres.
R2 ne concerne qu'une seule mission, donc on aurait pu la mettre dans Mission. On a préféré garder les trois règles au même endroit, c'est plus simple à retrouver.
Donc pour R3 on n'a pas vraiment le choix, alors que pour R2 c'est un choix de notre part.
Le défaut c'est que si on crée une Mission sans passer par le service, R2 n'est pas vérifiée.
On vérifie aussi dans le service que le nom et l'équipage ne sont pas vides, avec le même défaut : une Mission créée sans passer par le service n'est pas contrôlée.

2. Qui génère l'identifiant d'une mission ?

C'est le repository des missions, au moment où on enregistre.
Il connaît toutes les missions déjà créées, donc il peut donner un id qui n'est pas encore pris.
Si c'était à celui qui crée la mission de choisir l'id, on pourrait avoir des doublons ou écraser une autre mission.
Au jour 3, avec le fichier, on aura seulement le repository à changer.

3. Bonus : stocker les noms ou seulement les identifiants ?

En mémoire on garde les objets (planète, vaisseau, équipage), c'est plus simple : l'API peut renvoyer directement leurs noms.
Dans le fichier du jour 3 on mettra seulement les ids. Les noms sont déjà dans le catalogue, et si un nom change on n'aura pas une vieille copie dans nos missions.
Par contre il faudra relire le catalogue pour retrouver les noms.

Notes TP jour 2

4. Liste : tableau JSON nu ou objet qui la contient ?

On renvoie un objet, ListeDTO : { "total": 4, "elements": [ ... ] }, et pas un tableau nu.
Avec un tableau nu, on ne peut rien ajouter à côté de la liste. Pour ajouter un total ou une pagination, il faudrait changer le format de la réponse, et tous les clients de l'API seraient cassés.
Avec un objet, il suffit d'ajouter un champ (page, taille...). Les anciens clients continuent de lire "elements" sans rien voir.
On a fait un seul ListeDTO générique, utilisé pour les missions, les vaisseaux, les planètes et les personnages.
