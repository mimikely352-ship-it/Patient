#!/bin/bash

# Définition des variables
APP_NAME="extra2"
SRC_DIR="src/main/java" 
WEB_DIR="src/main/webapp"
BUILD_DIR="build"
LIB_DIR="lib"
TOMCAT_HOME="/home/itu/tomcat"
# TOMCAT_HOME="/home/asus/Documents/apache-tomcat-10.1.28"
TOMCAT_WEBAPPS="$TOMCAT_HOME/webapps"
TOMCAT_BIN="$TOMCAT_HOME/bin" 

rm -rf $BUILD_DIR
mkdir -p $BUILD_DIR/WEB-INF/classes
mkdir -p $BUILD_DIR/WEB-INF/lib

echo "--- Étape 1 : Recherche et Compilation ---"
find . -name "*.java" > sources.txt

if [ -s sources.txt ]; then
    echo "Fichiers trouvés pour la compilation :"
    cat sources.txt
    
    javac -parameters -cp "$LIB_DIR/*" -d "$BUILD_DIR/WEB-INF/classes" @sources.txt
else
    echo "❌ ERREUR : Aucun fichier .java n'a été trouvé dans tout le projet !"
    rm sources.txt
    exit 1
fi
rm sources.txt

echo "--- Étape 2 : Packaging du WAR ---"
if [ -d "$WEB_DIR" ]; then
    cp -r $WEB_DIR/* $BUILD_DIR/
else
    echo "❌ ERREUR : Le dossier $WEB_DIR n'existe pas !"
    exit 1
fi

if [ -d "$LIB_DIR" ]; then
    cp $LIB_DIR/*.jar $BUILD_DIR/WEB-INF/lib/
fi

cd $BUILD_DIR || exit
jar -cvf $APP_NAME.war *
cd ..

echo "--- Étape 3 : Déploiement et Nettoyage ---"
rm -rf $TOMCAT_WEBAPPS/$APP_NAME
cp -f $BUILD_DIR/$APP_NAME.war $TOMCAT_WEBAPPS/

rm -rf $TOMCAT_HOME/work/Catalina/localhost/$APP_NAME

echo "--- Étape 4 : Gestion de Tomcat ---"
echo "🔄 Arrêt de Tomcat..."
$TOMCAT_BIN/shutdown.sh 2>/dev/null

sleep 2

echo "🚀 Démarrage de Tomcat..."
$TOMCAT_BIN/startup.sh

echo "--------------------------------------------------------"
echo "🚀 Déploiement et redémarrage terminés avec succès !"
echo "🌐 Accède à ton appli ici : http://localhost:8080/$APP_NAME/"
echo "--------------------------------------------------------"