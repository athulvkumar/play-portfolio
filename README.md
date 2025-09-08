# Portfolio - Play Framework Application

A modern, responsive portfolio website built with Play Framework 3.0.3 (Java) that showcases skills, projects, and provides an admin interface for content management.

## 🚀 Features

- **Responsive Portfolio Display** - Clean, modern design with mobile-first approach
- **Dynamic Content Management** - Admin panel to add/edit skills and projects
- **Contact Form** - Integrated contact form with message storage
- **Skill Showcase** - Visual representation of technical skills with progress bars
- **Project Gallery** - Showcase of completed projects with GitHub links
- **Admin Authentication** - Secure login system with BCrypt password hashing
- **Database Integration** - MySQL database with automatic schema migrations
- **Modern Architecture** - MVC pattern with dependency injection

## 🛠 Technology Stack

### Backend
- **Framework:** Play Framework 3.0.3 (Java)
- **Language:** Java 21
- **Build Tool:** SBT (Scala Build Tool)
- **Database:** MySQL 8.0
- **ORM:** Play JDBC with Evolutions
- **Security:** BCrypt for password hashing

### Frontend
- **Templates:** Twirl (Play's template engine)
- **Styling:** CSS3 with responsive design
- **JavaScript:** Vanilla JS for interactivity
- **Icons:** Custom skill icons

### Development Tools
- **IDE:** VS Code / IntelliJ IDEA
- **Version Control:** Git
- **Database Tool:** MySQL Workbench

## 📋 Prerequisites

Before running this application, make sure you have the following installed:

- **Java 21** or higher
- **SBT (Scala Build Tool)** 1.11.5 or higher
- **MySQL Server** 8.0 or higher
- **Git** (for version control)

## 🔧 Installation & Setup

### 1. Clone the Repository
```bash
git clone <repository-url>
cd portfolio-play
```

### 2. Database Setup

#### Create MySQL Database
```sql
CREATE DATABASE portfolio;
```

#### Update Database Configuration
Edit `conf/application.conf` to match your MySQL setup:

```hocon
db.default.driver = com.mysql.cj.jdbc.Driver
db.default.url = "jdbc:mysql://localhost:3306/portfolio"
db.default.username = "your-username"
db.default.password = "your-password"
```

### 3. Install Dependencies
```bash
sbt update
```

### 4. Run Database Migrations
```bash
sbt run
```
This will automatically create the required database tables and insert default admin user.

## 🚀 Running the Application

### Development Mode
```bash
# Using SBT
sbt run

# Or using the provided script
./run.bat  # Windows
./run.sh   # Linux/Mac
```

### Production Mode
```bash
sbt dist
# Deploy the generated ZIP file to your production server
```

### Access the Application
- **Portfolio:** http://localhost:9000
- **Admin Login:** http://localhost:9000/admin/login

**Default Admin Credentials:**
- **Username:** admin
- **Password:** admin

## 📁 Project Structure

```
portfolio-play/
├── app/                          # Application source code
│   ├── controllers/              # HTTP request handlers
│   │   ├── HomeController.java   # Main portfolio page
│   │   ├── AdminController.java  # Admin authentication
│   │   ├── SkillController.java  # Skill management
│   │   ├── ProjectController.java # Project management
│   │   └── ContactController.java # Contact form handling
│   ├── dao/                      # Data Access Objects
│   │   ├── AdminDAO.java         # Admin authentication
│   │   ├── SkillDAO.java         # Skill CRUD operations
│   │   ├── ProjectDAO.java       # Project CRUD operations
│   │   └── MessageDAO.java       # Contact message storage
│   ├── models/                   # Domain models
│   │   ├── Admin.java            # Admin user model
│   │   ├── Skill.java            # Skill model
│   │   ├── Project.java          # Project model
│   │   └── Message.java          # Contact message model
│   └── views/                    # Twirl templates
│       ├── index.scala.html      # Main portfolio page
│       └── admin/                # Admin interface templates
├── conf/                         # Configuration files
│   ├── application.conf          # Application configuration
│   ├── routes                    # URL routing
│   └── evolutions/               # Database schema migrations
├── public/                       # Static assets
│   ├── css/                      # Stylesheets
│   ├── js/                       # JavaScript files
│   └── assets/                   # Images and icons
├── project/                      # SBT project files
│   ├── plugins.sbt               # SBT plugins
│   └── build.properties          # SBT version
├── build.sbt                     # Build configuration
├── run.bat                       # Windows run script
└── README.md                     # This file
```

## 🔗 API Endpoints

### Public Endpoints
- `GET /` - Main portfolio page
- `POST /contact` - Submit contact form

### Admin Endpoints
- `GET /admin/login` - Admin login page
- `POST /admin/login` - Admin authentication
- `GET /admin/dashboard` - Admin dashboard
- `GET /admin/logout` - Admin logout
- `GET /admin/add-skill` - Add skill page
- `POST /admin/add-skill` - Create new skill
- `GET /admin/add-project` - Add project page
- `POST /admin/add-project` - Create new project

### Static Assets
- `GET /assets/*file` - Static file serving

## 🗄 Database Schema

The application uses the following database tables:

### admin
```sql
CREATE TABLE admin (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(100) NOT NULL
);
```

### skills
```sql
CREATE TABLE skills (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    icon_path VARCHAR(255),
    percentage INT NOT NULL
);
```

### projects
```sql
CREATE TABLE projects (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    tech VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    image VARCHAR(255),
    github VARCHAR(255)
);
```

### messages
```sql
CREATE TABLE messages (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    message TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

## 🔒 Security Features

- **Password Hashing:** BCrypt algorithm for secure password storage
- **Session Management:** Play Framework's built-in session handling
- **CSRF Protection:** Enabled by default for form submissions
- **Input Validation:** Server-side validation for all form inputs

## 🎨 Customization

### Adding New Skills
1. Access admin panel
2. Navigate to "Add Skill"
3. Fill in skill name, icon path, and proficiency percentage
4. Save to update portfolio

### Adding New Projects
1. Access admin panel
2. Navigate to "Add Project"
3. Fill in project details (name, technologies, description, image, GitHub link)
4. Save to update portfolio

### Styling Changes
- Edit `public/css/style.css` for custom styling
- Modify Twirl templates in `app/views/` for layout changes
- Update static assets in `public/` directory

## 🧪 Testing

### Running Tests
```bash
sbt test
```

### Database Testing
The application includes database evolutions that will automatically set up test data on first run.

## 🚀 Deployment

### Local Deployment
```bash
sbt dist
# This creates a ZIP file in target/universal/
# Extract and run with: bin/portfolio-play
```

### Production Deployment
1. Configure production database settings
2. Set up reverse proxy (nginx/apache)
3. Configure SSL certificates
4. Set environment variables for production
5. Deploy the distribution package

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

### Development Guidelines
- Follow Java naming conventions
- Write clear commit messages
- Test your changes thoroughly
- Update documentation as needed

## 🙏 Acknowledgments

- Play Framework community for excellent documentation
- Open source contributors for various libraries used
- Inspiration from modern web design trends

---

**Note:** This application was migrated from a Java Servlet/JSP project to Play Framework 3.0.3, providing better performance, maintainability, and modern web development practices.