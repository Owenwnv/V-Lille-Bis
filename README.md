# COO PROJET 
# Equipe

- KASSA BEGHDOUCHE ABDERAZAK 
- WANAVERBECQUE OWEN



# Sujet

- Concevoir un logiciel qui simule la gestion de location de vélo, similaire à V'Lille.


# SQUELETTE DU PROJET

[Lien de l'uml en ligne](https://lucid.app/lucidchart/1f97918c-2d3a-49a9-adfe-883b3c58b372/edit?viewport_loc=-6507%2C-2065%2C12505%2C4621%2C0_0&invitationId=inv_8d353267-9cd3-47a7-9d2e-07d1c684c26e)




COMMANDE :
    2. Rubrique ‘HowTo’, avec une liste de commandes pr´ecises (makefile autoris´e) permettant de :
* R´ecup´erer les sources du projet depuis votre d´epˆot;
* G´en´erer la documentation (pr´ecisez la localisation de cette documentation);
* Compiler et ex´ecuter les sources. N’oubliez pas de pr´eciser o`u se placer pour ex´ecuter ces commandes;
* Compiler et ex´ecuter les tests (voir plus bas);
* G´en´erer et ex´ecuter l’archive (.jar) du projet;
    COMPILATION
    RUN ( makefile )
    TEST unitaire

JAVADOC sur les classes
    aa


3. Pr´esentation d’´el´ements de code saillants :
* El´ements de conception que vous jugez int´eressants/importants;
* Pr´esentation des principes de conception mis en œuvre;
* Tout point que vous souhaitez mettre en avant pour valoriser votre projet;
- Joignez `a votre projet les diagrammes UML des diff´erentes parties de conception au format JPEG, PNG ou
PDF. Vous pouvez par exemple utiliser yUML (http://yuml.me) ou Mermaid (https://mermaid.js.org/
syntax/classDiagram.html) qui permettent entre autres de facilement concevoir des diagrammes de classes.
Ces diagrammes doivent ˆetre int´egr´es dans votre README.
- Technologies `a utiliser: Java 8 minimum, JUnit 5 (voir plus bas).

SEANCE 1:
    comprehension du sujet, reflexion sur la conception, depot git, gitignore

SEANCE 2:
    programmation des premières classes de base comme bike etc...

SEANCE 3: 
    implémentation des décorateurs des vélos ici panier et bagages.

FAIRE LE COVERAge 


rendu 31 decembre 23H59

un main, où on teste tout les cas du sujet ( vol ou pas, casser ou pas, reparation ou pas)









compilation:
javac -cp src -d classes $(Get-ChildItem -Recurse -Filter *.java | Where-Object { $_.FullName -notmatch "test" } | % { $_.FullName })




execution:
java -cp classes app.Main
