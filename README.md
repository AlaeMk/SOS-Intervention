# SOS Intervention

Application mobile Android native (Java & XML) servant d'annuaire pour des intervenants spécialisés dans les urgences domestiques (Plombier, Serrurier, Électricien, Réparateur machine à café, Réparateur Telecom, etc.).

- **Réalisé par** : Alae Benelmekki
- **Groupe** : A06

## Aperçu de l'application

### Sélection et filtrage
| Accueil et budget | Liste déroulante des services |
| :---: | :---: |
| ![Accueil](screenshots/homepage.png) | ![Services](screenshots/homepage.dropdown.png) |

### Liste et fiche détaillée
| Liste des experts | Expert disponible | Expert indisponible |
| :---: | :---: | :---: |
| ![Liste](screenshots/listeview2.png) | ![Disponible](screenshots/profile-dispo-alimansour.png) | ![Indisponible](screenshots/profileindispo.png) |

### Intents implicites
| Appel (`ACTION_DIAL`) | Carte (`geo:`) | Email (`ACTION_SENDTO`) |
| :---: | :---: | :---: |
| ![Appel](screenshots/app-tel.png) | ![Carte](screenshots/map.png) | ![Email](screenshots/mail.png) |

## Activités, classes et ajouts personnels

### Classes et activités demandées dans l'énoncé
- **`Expert`** : modèle de données regroupant les attributs demandés (`nom`, `specialite`, `tarifHoraire`, `telephone`, `email`, `latitude`, `longitude`, `estDisponible`, `iconeResId`), initialisé avec au moins 12 experts variés.
- **`ExpertAdapter`** : adaptateur personnalisé étendant `ArrayAdapter<Expert>` pour alimenter la `ListView` de `MainActivity`, rafraîchi sans réinstanciation lors du filtrage de disponibilité et appliquant la règle d'affichage conditionnel (`indisponible` et `tarifHoraire > 50 DT`).
- **`MainActivity`** : affiche le filtre de disponibilité et la `ListView` des experts, puis navigue vers `DetailActivity` via un `Intent` explicite en transmettant les données de l'expert et sa position dans la liste.
- **`DetailActivity`** : affiche le profil complet de l'intervenant, son rang (`Intervenant n°X sur 12`), la coloration de la disponibilité, la gestion des boutons d'action selon la disponibilité et le lancement des intents implicites.

### Ajouts personnels (hors énoncé)
- **`SelectionActivity`** : écran d'accueil de sélection préalable permettant de choisir la spécialité, de saisir un budget horaire maximum (`DT/h`) optionnel et de filtrer les experts disponibles avant d'ouvrir `MainActivity`.
- **`SpecialiteItem` & `SpecialiteAdapter`** : modèle et adaptateur personnalisé pour afficher les spécialités accompagnées de leurs icônes dans le sélecteur de `SelectionActivity`.
- **UI/UX & états visuels complémentaires** : mise en page soignée avec `MaterialCardView` et `MaterialButton`, coloration des lignes (`#E8F8EE` / `#FDECEC`) et désactivation/grisure des boutons d'action lorsque l'intervenant est indisponible.

## Intents utilisés et contraintes

| Type d'Intent | Action / Cible | Où il est utilisé | Contraintes respectées |
| :--- | :--- | :--- | :--- |
| **Explicite** | Navigation entre écrans (`SelectionActivity` -> `MainActivity` -> `DetailActivity`) | `SelectionActivity`, `MainActivity` | Clés `putExtra` préfixées par les initiales en majuscules (`AB_...`), transmission des données de l'expert et de sa position dans la liste. |
| **Implicite** | `Intent.ACTION_DIAL` (`tel:...`) | Bouton **Appeler** (`DetailActivity`) | Composeur téléphonique pré-rempli, vérification via `resolveActivity(getPackageManager())` avant `startActivity()` et affichage d'un `Toast` si aucune application n'est disponible. |
| **Implicite** | `Intent.ACTION_VIEW` (`geo:...`) | Bouton **Localiser** (`DetailActivity`) | Ouverture de la carte sur les coordonnées GPS de l'expert, sécurisée par `resolveActivity(getPackageManager())` et `Toast` en cas d'absence d'application compatible. |
| **Implicite** | `Intent.ACTION_SENDTO` (`mailto:...`) | Bouton **Demander un devis** (`DetailActivity`) | Destinataire, objet et corps pré-remplis mentionnant le nom et la spécialité de l'expert, terminés par la signature complète (`Alae Benelmekki`), avec vérification `resolveActivity(getPackageManager())` et `Toast`. |

## Stack technique
- **Langage & UI** : Java, XML, Material Design (`MaterialCardView`, `MaterialButton`)
- **Environnement** : Android Studio
```[cite: 11, 13]

T7eb n'thabtou 3al rendu ki t'7ottou fi `README.md` 3la GitHub, walla t'7eb n'choufou 7aja okhra fil projet ?
