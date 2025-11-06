<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <!-- bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
    <title>Update Animal Form</title>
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
                        <a class="nav-link" href="/animals/create">Add Animal</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>
    <!-- Animal Update Form Section -->
    <div class="container mt-5">
        <h1 class="mb-4">Update Animal Information</h1>
        <form action="/animals/${animal.animalId?c}" method="post" enctype="multipart/form-data">
            <div class="mb-3">
                <label for="id" class="form-label">Animal ID</label>
                <input type="text" class="form-control" id="id" name="id" value="${animal.animalId?c}" readonly>
            </div>
            <div class="mb-3">
                <label for="name" class="form-label">Name</label>
                <input type="text" class="form-control" id="name" name="name" value="${animal.name}" required>
            </div>
            <div class="mb-3">
                <label for="family" class="form-label">Family</label>
                <input type="text" class="form-control" id="family" name="family" value="${animal.family}" required>
            </div>
            <div class="mb-3">
                <label for="genus" class="form-label">Genus</label>
                <input type="text" class="form-control" id="genus" name="genus" value="${animal.genus}" required>
            </div>
            <div class="mb-3">
                <label for="species" class="form-label">Species</label>
                <input type="text" class="form-control" id="species" name="species" value="${animal.species}" required>
            </div>
            <div class="mb-3">
                <label for="habitat" class="form-label">Habitat</label>
                <input type="text" class="form-control" id="habitat" name="habitat" value="${animal.habitat}" required>
            </div>
            <div class="mb-3">
                <label for="diet" class="form-label">Diet</label>
                <input type="text" class="form-control" id="diet" name="diet" value="${animal.diet}" required>
            </div>
            <div class="mb-3">
                <label for="description" class="form-label">Description</label>
                <textarea class="form-control" id="description" name="description" rows="4" required>${animal.description}</textarea>
            </div>
            <div class="mb-3">
                <label for="imageFile" class="form-label">Upload New Image</label>
                <input type="file" class="form-control" id="imageFile" name="imageFile" accept="image/*">
            </div>
            <button type="submit" class="btn btn-primary">Update Animal</button>
        </form>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</body>
</html>