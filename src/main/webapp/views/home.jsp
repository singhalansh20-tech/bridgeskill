<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        .hero {
            background: #4e73df;
            color: white;
            padding: 100px 0;
            text-align: center;
        }
        .course-card {
            transition: transform 0.3s;
        }
        .course-card:hover {
            transform: scale(1.05);
        }
        footer {
            background: #343a40;
            color: white;
            padding: 40px 0;
        }
    </style>
</head>
<body>

    <!-- Header / Navbar -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="#">SkillBridge</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item"><a class="nav-link active" href="/home">Home</a></li>
                    <li class="nav-item"><a class="nav-link" href="/courses">Courses</a></li>
                    <li class="nav-item"><a class="nav-link" href="/roadmap">Roadmaps</a></li>
                    
                </ul>
            </div>
        </div>
    </nav>

    <!-- Hero Section -->
    <section class="hero">
        <div class="container">
            <h1 class="display-4">Learn New Skills, Bridge Your Future</h1>
            <p class="lead">Interactive online courses to help you grow professionally and personally.</p>
            <a href="/courses" class="btn btn-light btn-lg mt-3">Explore Courses</a>
        </div>
    </section>

    <!-- Courses Section -->
    <section id="courses" class="py-5">
        <div class="container">
            <h2 class="text-center mb-5">Our Courses</h2>
            <div class="row g-4">
                <div class="col-md-4">
                    <div class="card course-card">
                        <img src="https://via.placeholder.com/400x200" class="card-img-top" alt="Course 1">
                        <div class="card-body">
                            <h5 class="card-title">Web Development</h5>
                            <p class="card-text">Learn HTML, CSS, JavaScript, and modern frameworks to build stunning websites.</p>
                            <a href="#" class="btn btn-primary">Enroll Now</a>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card course-card">
                        <img src="https://via.placeholder.com/400x200" class="card-img-top" alt="Course 2">
                        <div class="card-body">
                            <h5 class="card-title">Data Science</h5>
                            <p class="card-text">Master data analysis, Python, machine learning, and visualization techniques.</p>
                            <a href="#" class="btn btn-primary">Enroll Now</a>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card course-card">
                        <img src="https://via.placeholder.com/400x200" class="card-img-top" alt="Course 3">
                        <div class="card-body">
                            <h5 class="card-title">Digital Marketing</h5>
                            <p class="card-text">Learn SEO, social media marketing, and strategies to grow online presence.</p>
                            <a href="#" class="btn btn-primary">Enroll Now</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- Features Section -->
    <section id="features" class="py-5 bg-light">
        <div class="container">
            <h2 class="text-center mb-5">Why Choose SkillBridge?</h2>
            <div class="row text-center g-4">
                <div class="col-md-4">
                    <i class="bi bi-laptop" style="font-size: 2rem;"></i>
                    <h5 class="mt-3">Interactive Learning</h5>
                    <p>Engaging lessons with practical exercises and real-world projects.</p>
                </div>
                <div class="col-md-4">
                    <i class="bi bi-people" style="font-size: 2rem;"></i>
                    <h5 class="mt-3">Expert Mentors</h5>
                    <p>Learn from industry professionals who guide you every step of the way.</p>
                </div>
                <div class="col-md-4">
                    <i class="bi bi-award" style="font-size: 2rem;"></i>
                    <h5 class="mt-3">Certification</h5>
                    <p>Earn recognized certificates to showcase your skills and boost your career.</p>
                </div>
            </div>
        </div>
    </section>

    <!-- Testimonials Section -->
    <section id="testimonials" class="py-5">
        <div class="container">
            <h2 class="text-center mb-5">What Our Students Say</h2>
            <div class="row g-4">
                <div class="col-md-4">
                    <div class="card border-0 shadow-sm p-3">
                        <p>"SkillBridge courses are interactive and practical. I landed a new job after completing the Web Development track!"</p>
                        <h6 class="mt-2 mb-0">- Alex Johnson</h6>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card border-0 shadow-sm p-3">
                        <p>"The mentorship is amazing. The instructors are approachable and really care about your growth."</p>
                        <h6 class="mt-2 mb-0">- Priya Sharma</h6>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card border-0 shadow-sm p-3">
                        <p>"I highly recommend SkillBridge for anyone wanting to learn new skills and get certified quickly."</p>
                        <h6 class="mt-2 mb-0">- Michael Lee</h6>
                    </div>
                </div>
            </div>
        </div>
    </section>

    

</body>
</html>