monolytique: ao daoly noy gestion an'ny retra2 (deployer dans .war iray)
microservice: zarazaraina le fonctionnalite

### But: MVC
patient: omena identifiant unique + qrcode=> mande any am url avec parametre(identifiant)=> php=> miantso web service ao am java (info anle patient)

modele de prediction: am alalanle symptome + parametre(temperature,age, sexe,...)
=> ex: mety oe tuberculose,...

table: patient

### Sprint 1
- CRUD
- (protegena le app) roles: medecin et patient

login-> manamboatra programme autonome(main)=> afaka manao select * patient=> mgenerer qrcode mandeha any am url(any am php)=> manana jpeg=> apetraka any am CDN
            (a partir du controller)
- ao am PatientController=> getAll() annotee en Api
- autonome= mrecuperer patient rehetra=> pour chacun, generer un qrcode (contient: https://localhost:77:patient/[id])
    (usr/local/cd/patient/[id]/qrcode/[id]-qrcode.jpeg)= mitontona eo amnio ny virtualhost(url associena am repertoire ao anaty disque dur) any apache
- manao virtualhost iray
on recupere seulement le jpeg amle fiche.....


### Sprint 2
installer Message Broker => via le insertion dans la base => mandefa message: "ito id ito insere dans la base"


Rabbit mq: inscription -> inserrer patient et envoye de message
     /  \   (connexion, miteny oe envoyer message)
    /    \
   /      \
CONSUMER  PRODUCER

#### Sprint 3: Parametre et ordonnance
manao consultation le olona: iza ny medecin+hopital
parametre: temperature, tension arterielle, battement du coeur, poids
table: medecin, consultation(medecin,etablissement,patient,date et heure), medicament(libelle)
1 consultation: mamoaka 1 parametre + 1 ordonnance(+posologie+ fanafody anle fanafody)
Page : consultation(misafidy etablissement, patient, medecin)=> Parametre=> ordonnance
atao mise ajour ko le fiche(asiana historique des consultations du patient)