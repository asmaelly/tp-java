# 🚀 TP1 - Introduction à Java


> Premier travail pratique en programmation Java - Découverte des concepts fondamentaux

## 📖 Description

Ce dépôt contient 15 programmes Java couvrant les concepts de base de la programmation :
- Entrées/sorties utilisateur
- Structures conditionnelles
- Boucles
- Algorithmes classiques

## 📂 Structure du projet

```
tp1-java/
├── AireCercle.java           # Calcul de l'aire d'un cercle
├── AnneeBissextile.java      # Vérification année bissextile
├── BaremeNote.java           # Conversion note → grade
├── Collatz.java              # Conjecture de Collatz
├── ConversionTemperature.java # °C → °F
├── Fact.java                 # Calcul de factorielle
├── fibonacci.java            # Suite de Fibonacci
├── Imc.java                  # Calcul IMC
├── main.java                 # Programme de salutation
├── MaxTroisNombres.java      # Maximum de 3 nombres
├── PairImpair.java           # Test pair/impair
├── Somme.java                # Addition de 2 nombres
├── TableMultiplication.java  # Table de multiplication
├── TestPrimarite.java        # Test de primalité
└── triangleType.java         # Type de triangle
```

## 🎯 Programmes disponibles

### 🔰 Niveau Débutant
| Programme | Description | Concepts |
|-----------|-------------|----------|
| `main.java` | Salutation simple | Scanner, String |
| `Somme.java` | Addition de 2 nombres | Variables, opérateurs |
| `PairImpair.java` | Test pair/impair | Modulo, if/else |
| `AireCercle.java` | Aire d'un cercle | Math.PI, formules |
| `ConversionTemperature.java` | °C vers °F | Conversions |
| `Imc.java` | Indice de masse corporelle | Calculs, printf |

### 🔸 Niveau Intermédiaire
| Programme | Description | Concepts |
|-----------|-------------|----------|
| `MaxTroisNombres.java` | Maximum de 3 nombres | Comparaisons multiples |
| `BaremeNote.java` | Attribution de grade | if/else if, char |
| `AnneeBissextile.java` | Année bissextile | Conditions imbriquées |
| `triangleType.java` | Type de triangle | Logique complexe |
| `TableMultiplication.java` | Table de multiplication | Boucle for |

### 🔥 Niveau Avancé
| Programme | Description | Concepts |
|-----------|-------------|----------|
| `Fact.java` | Factorielle | Boucle for, long |
| `fibonacci.java` | Suite de Fibonacci | Boucles, séquences |
| `TestPrimarite.java` | Test de primalité | Optimisation, √n |
| `Collatz.java` | Conjecture de Collatz | While, algorithmes |

## 🚀 Installation et utilisation

### Prérequis
- Java JDK 8 ou supérieur
- Un terminal/invite de commandes

### Compilation
```bash
# Compiler un programme
javac NomDuProgramme.java

# Exemple
javac Somme.java
```

### Exécution
```bash
# Exécuter le programme compilé
java NomDuProgramme

# Exemple
java Somme
```

### Exemple complet
```bash
# 1. Compiler
javac fibonacci.java

# 2. Exécuter
java fibonacci

# 3. Entrée utilisateur
Nombre de termes k = 10

# 4. Résultat
0, 1, 1, 2, 3, 5, 8, 13, 21, 34
```

## 💡 Exemples d'exécution

### Programme Collatz
```
$ java Collatz
n = 10
Suite : 10 → 5 → 16 → 8 → 4 → 2 → 1
Nombre d'étapes : 6
```

### Programme TestPrimarite
```
$ java TestPrimarite
n = 17
17 est premier
```

### Programme BaremeNote
```
$ java BaremeNote
Note (0-20) = 15
Grade : B
```

## 🎓 Concepts Java utilisés

- ✅ **Types de données** : `int`, `double`, `long`, `boolean`, `char`, `String`
- ✅ **Classe Scanner** : Lecture des entrées utilisateur
- ✅ **Structures conditionnelles** : `if`, `else if`, `else`
- ✅ **Boucles** : `for`, `while`
- ✅ **Opérateurs** : Arithmétiques, logiques, de comparaison
- ✅ **Classe Math** : `Math.PI`, `Math.sqrt()`
- ✅ **Formatage** : `println()`, `printf()`

## 🛠️ Fonctionnalités par programme

### AireCercle.java
- Calcul : A = π × r²
- Utilise `Math.PI`

### AnneeBissextile.java
- Règles :
  - Divisible par 4 ✓
  - Non divisible par 100 (sauf si divisible par 400)

### TestPrimarite.java
- Optimisation : test jusqu'à √n
- Complexité : O(√n)

### Collatz.java
- Si pair : n/2
- Si impair : 3n+1
- Affiche toute la séquence

### fibonacci.java
- Génère k premiers termes
- Utilise `long` pour grandes valeurs

## 📊 Statistiques du projet

- **Nombre de programmes** : 15
- **Lignes de code totales** : ~450
- **Concepts couverts** : 10+
- **Niveau** : Débutant à Intermédiaire

## 🤝 Contribution

Ce projet est à usage éducatif. Les suggestions d'amélioration sont les bienvenues !

## 📝 License

Ce projet est sous licence MIT - voir le fichier [LICENSE](LICENSE) pour plus de détails.

## 👨‍💻 Auteur

Créé dans le cadre du cours de Programmation Java

---

## 🔗 Ressources utiles

- [Documentation Java](https://docs.oracle.com/en/java/)
- [Java Tutorials](https://docs.oracle.com/javase/tutorial/)
- [Stack Overflow](https://stackoverflow.com/questions/tagged/java)

---

⭐ **N'oubliez pas de mettre une étoile si ce projet vous a été utile !** ⭐
