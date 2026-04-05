#  LAB 4 — Manipulation Dynamique des Fragments

## 🎯 Objectif

Ce laboratoire a pour objectif d’apprendre à :

* Créer et utiliser des **fragments dynamiques** dans une activité Android.
* Naviguer entre plusieurs fragments avec **FragmentManager**.
* Gérer les **événements utilisateur** (clics, SeekBar).
* Comprendre le **cycle de vie des fragments**.

---

## 🛠️ Technologies utilisées

* Java
* Android Studio
* Android SDK (Fragments API)

---

## 📂 Structure du projet

* `MainActivity.java` → Contrôle la navigation entre fragments
* `FragmentOne.java` → Premier fragment (texte + bouton)
* `FragmentTwo.java` → Deuxième fragment (SeekBar)
* `activity_main.xml` → Interface principale
* `fragment_one.xml` → Interface Fragment 1
* `fragment_two.xml` → Interface Fragment 2

---

## ⚙️ Fonctionnement

### 🔹 Fragment 1

* Affiche un texte : *"Fragment One"*
* Bouton :

  * Change le texte en :
    👉 **"Bonjour depuis Fragment 1 !"**

---

### 🔹 Fragment 2

* Contient un **SeekBar**
* Affiche dynamiquement :
  👉 **Valeur : n**

---

### 🔹 Navigation

* Bouton **Fragment 1** → affiche Fragment 1
* Bouton **Fragment 2** → affiche Fragment 2
* Bouton **Back** → retourne au fragment précédent

---

## 🖼️ Résultat visuel

<img width="480" height="688" alt="7" src="https://github.com/user-attachments/assets/041dce7b-0138-4fb0-a001-b279ea21a7ca" />

---


## ✅ Conclusion

Ce LAB m’a permis de :

* Comprendre le fonctionnement des fragments dynamiques
* Manipuler le **FragmentManager** et les transactions
* Gérer les interactions utilisateur dans une interface Android

---

