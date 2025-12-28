#############################
# Projet COO - Makefile
# Commandes principales :
# make build     -> compiler le projet
# make run       -> exécuter le programme
# make doc       -> générer la Javadoc
# make test      -> compiler/exécuter les tests
# make jar       -> générer l'archive exécutable
# make clean     -> nettoyage complet
#############################

SRC_DIR = src
OUT_DIR = out
TEST_DIR = test
OUT_TEST = outTest
MAIN_CLASS = app.Main
JAR_NAME = velo.jar

JUNIT = junit-4.13.2.jar
HAMCREST = hamcrest-core-1.3.jar

# -----------------------------
#  Compilation des sources
# -----------------------------
build:
	javac -cp $(SRC_DIR) -d $(OUT_DIR) $$(find $(SRC_DIR) -name "*.java" ! -path "*/test/*")
	@echo "Compilation terminée."

# -----------------------------
#  Exécution du programme
# -----------------------------
run:
	java -cp $(OUT_DIR) $(MAIN_CLASS)

# -----------------------------
#  Génération de la documentation Javadoc
# -----------------------------
doc:
	javadoc -d doc -sourcepath $(SRC_DIR) -subpackages source

# -----------------------------
#  Tests (JUnit)
# -----------------------------
test:
	@mkdir -p $(OUT_TEST)
	javac -cp "$(OUT_DIR):$(JUNIT):$(HAMCREST)" -d $(OUT_TEST) $$(find $(TEST_DIR) -name "*.java")
	java -cp "$(OUT_DIR):$(OUT_TEST):$(JUNIT):$(HAMCREST)" source.AllTests

# -----------------------------
#  Création du .jar exécutable
# -----------------------------
jar:
	jar cfe $(JAR_NAME) $(MAIN_CLASS) -C $(OUT_DIR) .

# -----------------------------
#  Nettoyage
# -----------------------------
clean:
	rm -rf $(OUT_DIR) $(OUT_TEST) $(JAR_NAME) doc
	@echo " Nettoyage terminé."

.PHONY: build run doc test jar clean
