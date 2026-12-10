# SOS Intervention

Application mobile Android native (Java & XML) servant d'annuaire pour des intervenants spécialisés dans les urgences domestiques (Plombier, Serrurier, Électricien, Réparateur machine à café, Réparateur Telecom, etc.).

- **Réalisé par** : Alae Benelmekki
- **Groupe** :  A06 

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

## Fonctionnalités
- **Sélection & filtrage** : choix du service via un `Spinner` personnalisé avec icônes, budget horaire maximum (`DT/h`) optionnel et filtre de disponibilité.
- **Annuaire (`MainActivity`)** : liste personnalisée (`ListView` + `ExpertAdapter` héritant de `ArrayAdapter<Expert>`) avec au moins 12 experts, icône de spécialité, nom en gras, spécialité, tarif horaire, indicateur visuel de disponibilité et mise en forme conditionnelle lorsque l'expert est indisponible et que son tarif dépasse `50 DT/h`.
- **Fiche d'intervention (`DetailActivity`)** : affichage complet de l'expert et de son rang dans la liste (ex. : `Intervenant n°4 sur 12`), coloration de l'état de disponibilité, désactivation des actions pour les profils indisponibles, et intents implicites (`ACTION_DIAL`, `ACTION_VIEW` avec `geo:`, `ACTION_SENDTO`).

## Contraintes de l'énoncé respectées
- **Architecture & liste** : utilisation obligatoire de `ListView` et d'une classe `ExpertAdapter` étendant `ArrayAdapter<Expert>`, chargée avec au moins 12 experts variés.
- **Mise à jour sans réinstanciation** : rafraîchissement de la liste sur l'adaptateur existant lors du changement du filtre de disponibilité, sans recréer `ExpertAdapter`.
- **Règle d'affichage conditionnel (`getView()`)** : fond gris clair et tarif en rouge barré si l'expert est indisponible avec un tarif horaire strictement supérieur à `50 DT`, style par défaut conservé sinon.
- **Clés d'`Intent` et signature** : toutes les clés `putExtra` préfixées par les initiales en majuscules (`AB_...`) et corps de message `ACTION_SENDTO` terminé par le nom et prénom complets (`Alae Benelmekki`).
- **Sécurisation des intents implicites** : vérification via `resolveActivity(getPackageManager())` avant chaque appel à `startActivity()`, avec affichage d'un `Toast` explicite en cas d'absence d'application compatible.
- **GitHub & livrable** : code déposé sur GitHub (déjà à 16 commits dans l'historique du dépôt), commenté en arabe avec les chiffres dans les sources, et soumis via le lien du dépôt.

## Stack technique
- **Langage & UI** : Java, XML, Material Design (`MaterialCardView`, `MaterialButton`)
- **Environnement** : Android Studio
```[cite: 11]

