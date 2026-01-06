# TP 11 : Spring Data REST

> **Auteur** : Ilyas MICHICH  
> **Date** : Janvier 2026  
> **Technologies** : Spring Boot, Spring Data REST, HATEOAS, JPA

## 📖 Description

Ce projet utilise **Spring Data REST** pour exposer automatiquement des entités JPA via une API REST avec support **HATEOAS** (Hypermedia as the Engine of Application State).

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────┐
│              Spring Data REST                                │
│        (Auto-generated REST Endpoints)                       │
└─────────────────────┬───────────────────────────────────────┘
                      │
                      ▼
┌─────────────────────────────────────────────────────────────┐
│             JPA Repository                                   │
│     (CrudRepository / JpaRepository)                        │
└─────────────────────┬───────────────────────────────────────┘
                      │
                      ▼
┌─────────────────────────────────────────────────────────────┐
│                  Database                                    │
│                 (H2/MySQL)                                   │
└─────────────────────────────────────────────────────────────┘
```

## 📡 Endpoints Auto-générés

- `GET /comptes` - Liste tous les comptes
- `POST /comptes` - Crée un compte
- `GET /comptes/{id}` - Récupère un compte
- `PUT /comptes/{id}` - Modifie un compte
- `DELETE /comptes/{id}` - Supprime un compte

## 🚀 Exécution

```bash
mvn spring-boot:run
```

## 📸 Captures d'écran

### API HAL Browser
![HAL Browser](image.png)

### Liste des Comptes
![List Comptes](image-1.png)

### Détail d'un Compte
![Detail Compte](image-2.png)

### Test POST
![POST](image-3.png)

### HATEOAS Links
![HATEOAS](image-4.png)

---

**TP 11** - Spring Data REST  
*Projet réalisé par Ilyas MICHICH - Janvier 2026*
