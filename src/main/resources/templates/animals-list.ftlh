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
                        <a class="nav-link" href="/animals/createForm">Add Animal</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container mt-5">
        <h1 class="mb-4">Unusual Animal Gallery</h1>
        <!-- Search Bar -->
        <form class="d-flex mb-4" method="get" action="/animals/search?name=${search!}">
            <input class="form-control me-2" type="search" name="name" placeholder="Search by name" aria-label="Search" value="${search!}">
            <button class="btn btn-outline-success" type="submit">Search</button>
        </form>
        <!--letter search and animals living in water button should be side by side-->
        <div class="d-flex mb-4">
            <form class="d-flex" method="get" action="/animals/letter?letter=${letter!}">
                <input class="form-control me-2" type="search" name="letter" placeholder="Filter by starting letter" aria-label="Filter by starting letter" value="${letter!}" style="width: 200px;">
                <button class="btn btn-outline-primary" type="submit">Filter</button>
            </form>
            <a href="/animals/living-in-water" class="btn btn-info ms-3">Animals Living in Water</a>
        </div>
        <!-- Animals List Section -->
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