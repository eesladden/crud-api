<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <!-- bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
    <title>Unusual Animal Gallery</title>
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
                        <a class="nav-link active" href="/animals">Gallery</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="/animals/create">Add Animal</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <!-- Animals List Section -->
    <div class="container mt-5">
        <h1 class="mb-4">Unusual Animal Gallery</h1>
        <div class="row">
            <#list animalsList as animal>
            <div class="col-md-4 mb-4">
                <div class="card h-100">
                    <img src="/uploads/${(animal.imagePath)!'image-not-found.png'}" class="card-img-top" alt="${animal.name}" style="height: 200px; object-fit: cover;">
                    <div class="card-body">
                        <h5 class="card-title">${animal.name}</h5>
                        <p class="card-text">${animal.description?truncate(100)}</p>
                        <a href="/animals/${animal.animalId}" class="btn btn-primary">View Details</a>
                    </div>
                </div>
            </div>
            </#list>
        </div>
    </div>
</body>
</html>