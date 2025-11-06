<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <!-- bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <title>Animal Details</title>
    <link rel="stylesheet" type="text/css" href="/css/style.css">
</head>
<body>
    <!-- Navigation Bar -->
    <nav class="navbar navbar-expand-lg navbar-light bg-light">
        <div class="container-fluid">
            <a class="navbar-brand" href="#">Unusual Animal Gallery</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav">
                    <li class="nav-item">
                        <a class="nav-link" href="/animals">Gallery</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="/animals/createForm">Add Animal</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
    <!-- Update Button -->
    <div class="container mt-3">
        <a href="/animals/updateForm/${animal.animalId?c}" class="btn btn-primary">Update Animal Info</a>
    </div>
    <!-- Delete Button -->
    <div class="container mt-3">
        <form action="/animals/delete/${animal.animalId?c}" method="post" onsubmit="return confirm('Are you sure you want to delete this animal?');">
            <button type="submit" class="btn btn-danger">Delete Animal</button>
        </form>
    </div>
    <!-- Animal Details Section -->
    <div class="container mt-5">
        <div class="row">
            <div class="col-md-6">
                <h1 class="display-4">${animal.name}</h1>
                <p><strong>Family:</strong> ${animal.family}</p>
                <p><strong>Genus:</strong> ${animal.genus}</p>
                <p><strong>Species:</strong> ${animal.species}</p>
                <p><strong>Habitat:</strong> ${animal.habitat}</p>
                <p><strong>Diet:</strong> ${animal.diet}</p>
                <p><strong>Description:</strong> ${animal.description}</p>
            </div>
            <div class="col-md-6">
                <img src="/uploads/${(animal.imagePath)!'image-not-found.png'}" alt="${animal.name}" class="img-fluid rounded" style="width: 500px; height: auto; object-fit: cover;">
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</body>
</html>