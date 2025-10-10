# crud-api
This is an individual assignment to help students practice building RESTful CRUD APIs. Click to watch my [demo](https://uncg-my.sharepoint.com/:v:/g/personal/eesladden_uncg_edu/ERdsKg5Oe8BCoBYHXwSHhh4BjslIi-ELQB4xWUIADSsj3Q?nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJPbmVEcml2ZUZvckJ1c2luZXNzIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXciLCJyZWZlcnJhbFZpZXciOiJNeUZpbGVzTGlua0NvcHkifX0&e=g371ah).

Link: https://uncg-my.sharepoint.com/:v:/g/personal/eesladden_uncg_edu/ERdsKg5Oe8BCoBYHXwSHhh4BjslIi-ELQB4xWUIADSsj3Q?nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJPbmVEcml2ZUZvckJ1c2luZXNzIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXciLCJyZWZlcnJhbFZpZXciOiJNeUZpbGVzTGlua0NvcHkifX0&e=g371ah

### Version
1.0.0

## Installation
- Get the project
    - clone
        ```
      git clone https://github.com/eesladden/crud-api.git
        ```
    - OR download zip.
- Open the project in VS Code.
- This project is built to run with jdk 21.
- [Dependencies](https://github.com/eesladden/crud-api/blob/22db7319636f75c3cbb6ccfe6f11dc4029a10529/pom.xml) to JPA and Postgres in addition to the usual Spring Web. JPA handles the persistence, Postgresql is the database to be used.
- [`/src/main/resources/application.properties`](https://github.com/eesladden/crud-api/blob/22db7319636f75c3cbb6ccfe6f11dc4029a10529/src/main/resources/application.properties) This file has the configuration for the PostgreSQL database to use for the API.
  - You MUST have the database up and running before running the project!
    - Login to your neon.tech account.
    - Locate your database project.
    - On the project dashboard, click on "Connect" and select Java.
    - Copy the connection string provided.
    - Paste it as a value for the property `spring.datasource.url`. No quotation marks.
- Build and run the main class. You should see a new table created in the Neon database.

## API Endpoints
Base URL: [`http://localhost:8080/animals`](http://localhost:8080/animals)


1. ### [`/`](http://localhost:8080/animals) (GET)
Gets a list of all Students in the database.

#### Response - A JSON array of Student objects.

 ```
[
  {
    "animalId": 6,
    "name": "Vaquita",
    "family": "Porpoises",
    "genus": "Phocoena",
    "species": "Phocoena sinus",
    "habitat": "Ocean",
    "diet": "Carnivorous",
    "description": "The Vaquita is the world's smallest and most endangered marine mammal, a type of porpoise endemic to the northern Gulf of California, Mexico, recognized by its dark eye rings and lips."
  },
  {
    "animalId": 7,
    "name": "Common Yabby",
    "family": "Parastacidae",
    "genus": "Cherax",
    "species": "Cherax destructor",
    "habitat": "Freshwater",
    "diet": "Omnivorous",
    "description": "The Common Yabby, also known as the Blue Yabby or Cyan Yabby, is a freshwater crustacean belonging to the family Parastacidae."
  },
  {
    "animalId": 8,
    "name": "Common Gundi",
    "family": "Ctenodactylidae",
    "genus": "Ctenodactylus",
    "species": "Ctenodactylus gundi",
    "habitat": "Deserts",
    "diet": "Herbivorous",
    "description": "The Common Gundi is a North African rodent that resembles a guinea pig, with a stocky body, short legs, large eyes, and a tiny tail."
  }
]
```
2. ### [`/{id}`](http://localhost:8080/animals/7) (GET)
Gets an individual UnusualAnimal in the system. Each UnusualAnimal is identified by a numeric `animalId`

#### Parameters
- Path Variable: `id` &lt;Long &gt; - REQUIRED

#### Response - A single UnusualAnimal

```
  {
    "animalId": 7,
    "name": "Common Yabby",
    "family": "Parastacidae",
    "genus": "Cherax",
    "species": "Cherax destructor",
    "habitat": "Freshwater",
    "diet": "Omnivorous",
    "description": "The Common Yabby, also known as the Blue Yabby or Cyan Yabby, is a freshwater crustacean belonging to the family Parastacidae."
  }

```
3. ### [`/name`](http://localhost:8080/animals/name?name=Common%20Gundi) (GET)
Gets a list of animals with a given name.

#### Parameters
- query parameter: `name` &lt; String &gt; - REQUIRED

#### Response - A JSON array of UnusualAnimal objects.

```
[
  {
    "animalId": 8,
    "name": "Common Gundi",
    "family": "Ctenodactylidae",
    "genus": "Ctenodactylus",
    "species": "Ctenodactylus gundi",
    "habitat": "Deserts",
    "diet": "Herbivorous",
    "description": "The Common Gundi is a North African rodent that resembles a guinea pig, with a stocky body, short legs, large eyes, and a tiny tail."
  }
]
```
4. ### [`/search`](http://localhost:8080/animals/search?name=qu) (GET)
Gets a list of animals with a name that contains the given string.

#### Parameters
- query parameter: `name` &lt; String &gt; - REQUIRED

#### Response - A JSON array of UnusualAnimal objects.

```
[
  {
    "animalId": 6,
    "name": "Vaquita",
    "family": "Porpoises",
    "genus": "Phocoena",
    "species": "Phocoena sinus",
    "habitat": "Ocean",
    "diet": "Carnivorous",
    "description": "The Vaquita is the world's smallest and most endangered marine mammal, a type of porpoise endemic to the northern Gulf of California, Mexico, recognized by its dark eye rings and lips."
  }
]
```
5. ### [`/family/{family}`](http://localhost:8080/animals/family/Parastacidae) (GET)
Gets a list of animals for a named family.

#### Parameters
- path variable: `family` &lt; String &gt; - REQUIRED

#### Response - A JSON array of UnusualAnimal objects.

```
[
  {
    "animalId": 7,
    "name": "Common Yabby",
    "family": "Parastacidae",
    "genus": "Cherax",
    "species": "Cherax destructor",
    "habitat": "Freshwater",
    "diet": "Omnivorous",
    "description": "The Common Yabby, also known as the Blue Yabby or Cyan Yabby, is a freshwater crustacean belonging to the family Parastacidae."
  }
]
```
6. ### [`/genus/{genus}`](http://localhost:8080/animals/genus/Cherax) (GET)
Gets a list of animals for a named genus.

#### Parameters
- path variable: `genus` &lt; String &gt; - REQUIRED

#### Response - A JSON array of UnusualAnimal objects.

```
[
  {
    "animalId": 7,
    "name": "Common Yabby",
    "family": "Parastacidae",
    "genus": "Cherax",
    "species": "Cherax destructor",
    "habitat": "Freshwater",
    "diet": "Omnivorous",
    "description": "The Common Yabby, also known as the Blue Yabby or Cyan Yabby, is a freshwater crustacean belonging to the family Parastacidae."
  }
]
```
7. ### [`/species/{species}`](http://localhost:8080/animals/species/Cherax%20destructor) (GET)
Gets a list of animals for a named family.

#### Parameters
- path variable: `family` &lt; String &gt; - REQUIRED

#### Response - A JSON array of UnusualAnimal objects.

```
[
  {
    "animalId": 7,
    "name": "Common Yabby",
    "family": "Parastacidae",
    "genus": "Cherax",
    "species": "Cherax destructor",
    "habitat": "Freshwater",
    "diet": "Omnivorous",
    "description": "The Common Yabby, also known as the Blue Yabby or Cyan Yabby, is a freshwater crustacean belonging to the family Parastacidae."
  }
]
```
8. ### [`/habitat/{habitat}`](http://localhost:8080/animals/habitat/Freshwater) (GET)
Gets a list of animals for a named habitat.

#### Parameters
- path variable: `habitat` &lt; String &gt; - REQUIRED

#### Response - A JSON array of UnusualAnimal objects.

```
[
  {
    "animalId": 7,
    "name": "Common Yabby",
    "family": "Parastacidae",
    "genus": "Cherax",
    "species": "Cherax destructor",
    "habitat": "Freshwater",
    "diet": "Omnivorous",
    "description": "The Common Yabby, also known as the Blue Yabby or Cyan Yabby, is a freshwater crustacean belonging to the family Parastacidae."
  }
]
```
9. ### [`/diet/{diet}`](http://localhost:8080/animals/diet/Omnivorous) (GET)
Gets a list of animals for a named diet.

#### Parameters
- path variable: `diet` &lt; String &gt; - REQUIRED

#### Response - A JSON array of UnusualAnimal objects.

```
[
  {
    "animalId": 7,
    "name": "Common Yabby",
    "family": "Parastacidae",
    "genus": "Cherax",
    "species": "Cherax destructor",
    "habitat": "Freshwater",
    "diet": "Omnivorous",
    "description": "The Common Yabby, also known as the Blue Yabby or Cyan Yabby, is a freshwater crustacean belonging to the family Parastacidae."
  }
]
```
10. ### [`/living-in-water`](http://localhost:8080/animals/living-in-water) (GET)
Gets a list of animals with an aquatic habitat.

#### Response - A JSON array of UnusualAnimal objects.

```
[
  {
    "animalId": 6,
    "name": "Vaquita",
    "family": "Porpoises",
    "genus": "Phocoena",
    "species": "Phocoena sinus",
    "habitat": "Ocean",
    "diet": "Carnivorous",
    "description": "The Vaquita is the world's smallest and most endangered marine mammal, a type of porpoise endemic to the northern Gulf of California, Mexico, recognized by its dark eye rings and lips."
  },
  {
    "animalId": 7,
    "name": "Common Yabby",
    "family": "Parastacidae",
    "genus": "Cherax",
    "species": "Cherax destructor",
    "habitat": "Freshwater",
    "diet": "Omnivorous",
    "description": "The Common Yabby, also known as the Blue Yabby or Cyan Yabby, is a freshwater crustacean belonging to the family Parastacidae."
  }
]
```
10. ### [`/living-in-water`](http://localhost:8080/animals/name-starting-with/C) (GET)
Gets a list of animals with a common starting letter.

#### Parameters
- path variable: `letter` &lt; String &gt; - REQUIRED

#### Response - A JSON array of UnusualAnimal objects.

```
[
  {
    "animalId": 7,
    "name": "Common Yabby",
    "family": "Parastacidae",
    "genus": "Cherax",
    "species": "Cherax destructor",
    "habitat": "Freshwater",
    "diet": "Omnivorous",
    "description": "The Common Yabby, also known as the Blue Yabby or Cyan Yabby, is a freshwater crustacean belonging to the family Parastacidae."
  },
  {
    "animalId": 8,
    "name": "Common Gundi",
    "family": "Ctenodactylidae",
    "genus": "Ctenodactylus",
    "species": "Ctenodactylus gundi",
    "habitat": "Deserts",
    "diet": "Herbivorous",
    "description": "The Common Gundi is a North African rodent that resembles a guinea pig, with a stocky body, short legs, large eyes, and a tiny tail."
  }
]
```
11. ### [`/`](http://localhost:8080/animals) (POST)
Create a new UnusualAnimal entry

#### Request Body
An unusual animal object. Note: the object does not include an ID as this is autogenerated.
```
{
  "name": "Cagou",
  "family": "Rhynochetidae",
  "genus": "Rhynochetos",
  "species": "Rhynochetos jubatus",
  "habitat": "Forest",
  "diet": "Carnivorous",
  "description": "The Cagou is a nearly flightless bird."
}
```
#### Response - The newly created Student.

```
  {
    "animalId": 22,
    "name": "Cagou",
    "family": "Rhynochetidae",
    "genus": "Rhynochetos",
    "species": "Rhynochetos jubatus",
    "habitat": "Forest",
    "diet": "Carnivorous",
    "description": "The Cagou is a nearly flightless bird."
  }  
```

12. ### [`/{id}`](http://localhost:8080/animals/22) (PUT)
Update an existing UnusualAnimal.

#### Parameters
- Path Variable: `id` &lt;integer&gt; - REQUIRED

#### Request Body
An unusual animal object with the updates.
```
{
  "animalId": 22,
  "name": "Cagou",
  "family": "Rhynochetidae",
  "genus": "Rhynochetos",
  "species": "Rhynochetos jubatus",
  "habitat": "Forest",
  "diet": "Carnivorous",
  "description": "The Cagou is a nearly flightless bird native to New Caledonia."
}
```
#### Response - the updated Student object.
```
  {
    "animalId": 22,
    "name": "Cagou",
    "family": "Rhynochetidae",
    "genus": "Rhynochetos",
    "species": "Rhynochetos jubatus",
    "habitat": "Forest",
    "diet": "Carnivorous",
    "description": "The Cagou is a nearly flightless bird native to New Caledonia."
  }  
```

13. ### [`/{id}`](http://localhost:8080/animals/22) (DELETE)
Delete an existing UnusualAnimal.

#### Parameters
- Path Variable: `id` &lt;integer&gt; - REQUIRED

#### Response - the updated list of UnusualAnimals.
```
[
  {
    "animalId": 6,
    "name": "Vaquita",
    "family": "Porpoises",
    "genus": "Phocoena",
    "species": "Phocoena sinus",
    "habitat": "Ocean",
    "diet": "Carnivorous",
    "description": "The Vaquita is the world's smallest and most endangered marine mammal, a type of porpoise endemic to the northern Gulf of California, Mexico, recognized by its dark eye rings and lips."
  },
  {
    "animalId": 7,
    "name": "Common Yabby",
    "family": "Parastacidae",
    "genus": "Cherax",
    "species": "Cherax destructor",
    "habitat": "Freshwater",
    "diet": "Omnivorous",
    "description": "The Common Yabby, also known as the Blue Yabby or Cyan Yabby, is a freshwater crustacean belonging to the family Parastacidae."
  },
  {
    "animalId": 8,
    "name": "Common Gundi",
    "family": "Ctenodactylidae",
    "genus": "Ctenodactylus",
    "species": "Ctenodactylus gundi",
    "habitat": "Deserts",
    "diet": "Herbivorous",
    "description": "The Common Gundi is a North African rodent that resembles a guinea pig, with a stocky body, short legs, large eyes, and a tiny tail."
  }
]
```
