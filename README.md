# spring-mongodb-grupp8

Gruppens Java-applikation med Spring Boot och Spring Data MongoDB.

## Gemensamma beslut

| Inställning | Värde |
|---|---|
| Java-version | 25 |
| Spring Boot | 4.2.1 |
| Ordinarie databas | grupp8db |
| Testdatabas | grupp8db_test |
| Validation Action | Error |
| Validation Level | Strict |

## Miljövariabler

| Variabel | Används till |
|---|---|
| `MONGODB_URI` | Anslutning vid vanlig körning (grupp8db) |
| `MONGODB_TEST_URI` | Anslutning vid testning (grupp8db_test) |

## Collections


### Eitvydas - `games`

- **Java-klass:** `Game`
- **Obligatoriskt fält:** `title` (String)

| Fält | Datatyp |
|---|---|
| id | String | 
| title | String |
| genre | String |
| releaseYear | Integer |
| rating | Double |
| multiplayer | Boolean |

**Valideringsregel:**

```json
{
  "$jsonSchema": {
    "bsonType": "object",
    "required": [ "title" ],
    "properties": {
       "title": {
          "bsonType": "string"
       }
    }
  }
}
```
    
### Lucas V - `computers`

- **Java-klass:** `Computer`
- **Obligatoriskt fält:** `name` (String) & `brand` (String)

| Fält | Datatyp |
|---|---|
| id | String | 
| name | String |
| brand | String |
| releaseDate | LocalDate |
| refreshRate | Integer |
| oled | Boolean |

**Valideringsregel:**

```json
{
  "$jsonSchema": {
    "bsonType": "object",
    "required": [ "name", "brand" ],
    "properties": {
      "name": {
        "bsonType": "string"
      },
      "brand": {
        "bsonType": "string"
      }
    }
  }
}
```

### Viktoriia - `movies`

- **Java-klass:** `Movie`
- **Obligatoriskt fält:** `title` (String)

| Fält | Datatyp |
|---|---|
| id | String |
| title | String |
| year | Integer |
| watched | Boolean |

**Valideringsregel:**

```json
{
  "$jsonSchema": {
    "bsonType": "object",
    "required": [ "title" ],
    "properties": {
      "title": {
        "bsonType": "string"
      }
    }
  }
}
```