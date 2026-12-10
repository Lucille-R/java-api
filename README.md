# 🌐 Java API

Exercices Java sur la création d'API REST : d'abord écrite à la main sans framework, puis avec Spring Boot.

## 📝 Description
*Exercices réalisés dans le cadre de la formation Concepteur Développeur d'Applications à Ada Tech School (spécialisation full-stack).*

Ce dépôt suit mon apprentissage des API en Java. Chaque étape est un projet Maven indépendant, rangé dans son propre dossier. La même API est d'abord écrite à la main, pour comprendre ce qu'un framework fait à notre place.

## 📚 Exercices

| Thème | Exercice | Notions pratiquées |
|-------|----------|--------------------|
| API sans framework | Héros : un jeu de rôle expose ses héros et leurs rôles en JSON | `HttpServer`, architecture en couches, Jackson |

## 🔌 Routes

| Méthode | Route | Réponse |
|---------|-------|---------|
| GET | `/health` | `{"status":"ok"}` |
| GET | `/health?name=Lucille` | `{"status":"ok Lucille"}` |
| GET | `/hero` | la liste des héros |
| GET | `/role` | la liste des rôles |

## 🛠️ Technologies et outils
- Java 25
- Maven
- Jackson
- IntelliJ IDEA

## 📂 Structure du projet

```
java-api/
├── 01-api-sans-framework/      ← API écrite à la main, sans framework
│   ├── src/main/java/
│   │   ├── controller/         ← reçoit les requêtes HTTP et renvoie du JSON
│   │   ├── service/            ← la logique métier
│   │   ├── repository/         ← les données, en mémoire
│   │   ├── model/              ← Hero, Role
│   │   └── Main.java           ← démarre le serveur sur le port 8080
│   └── pom.xml
└── README.md
```

## 🚀 Lancer un exercice

**Prérequis :** JDK 25 ou plus récent.

**Avec IntelliJ IDEA**
1. Cloner le dépôt : `git clone https://github.com/Lucille-R/java-api.git`
2. Ouvrir le dossier de l'exercice (ex. `01-api-sans-framework`) dans IntelliJ (le projet Maven est détecté automatiquement).
3. Lancer la classe `Main`, puis ouvrir `http://localhost:8080/health` dans le navigateur.

**En ligne de commande** (depuis le dossier de l'exercice, Maven installé)
```bash
mvn compile exec:java -Dexec.mainClass=Main
```

## 👤 Auteure
**Lucille Richard** · [LinkedIn](https://www.linkedin.com/in/lucille-richard) · Étudiante chez Ada Tech School

## 🎓 Contexte

Projet réalisé dans un cadre pédagogique · Ada Tech School