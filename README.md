# 🛠️ Resource Management System (RMS)

[![Angular](https://img.shields.io/badge/Angular-DD0031?style=for-the-badge&logo=angular&logoColor=white)](https://angular.io/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![JWT](https://img.shields.io/badge/JWT-000000?style=for-the-badge&logo=json-web-tokens&logoColor=white)](https://jwt.io/)

A comprehensive, full-stack enterprise solution designed to streamline the management, allocation, and tracking of organization resources. From hardware assets to digital licenses, RMS provides a centralized platform for both administrators and employees to manage the resource lifecycle efficiently.

---

## ✨ UI Showcase

<img width="1571" height="769" alt="Screenshot 2026-03-22 141413" src="https://github.com/user-attachments/assets/6e7d50a9-d3e7-40f4-8a99-1eeac1a031bd" />


*Modern, responsive dashboard featuring real-time analytics and intuitive resource tracking.*

---

## 🚀 Key Features

### 🔐 Advanced Authentication
- **Secure Access**: JWT-based stateless authentication with Spring Security.
- **Social Login**: Seamless Google OAuth2 integration for quick onboarding.
- **RBAC**: Robust Role-Based Access Control (Admin vs. Employee permissions).

### 📦 Resource Lifecycle Management
- **Inventory Control**: Full CRUD operations for hardware and software resources.
- **Dynamic Allocation**: Automated request and approval workflow with status tracking.
- **My Resources**: Personalized dashboard for employees to view their currently allocated assets.

### 📊 Insightful Analytics
- **Admin Dashboard**: Visual insights using **Chart.js**, showing resource distribution and request trends.
- **Activity Logging**: Detailed audit trails capturing every system event for compliance and transparency.
- **Reporting**: Exportable summaries of resource usage and allocation history.

### 📧 Smart Notifications
- **Automated Alerts**: Email notifications for request submission, approvals, and rejections via Spring Mail.

---

## 💻 Tech Stack

| Component | Technology |
| :--- | :--- |
| **Frontend** | Angular 20+, Angular Material, Chart.js, RxJS |
| **Backend** | Spring Boot 3.5+, Spring JDBC, Spring Security |
| **Database** | MySQL 8.0 |
| **Security** | JSON Web Tokens (JWT), Google Identity Services |
| **Mailing** | Spring Boot Started Mail (SMTP) |

---

## 🏗️ Project Structure

```text
resource-management-system/
├── frontend/                # Angular application
│   ├── src/app/             # Components, Services, Models
│   └── src/assets/          # Static assets & Styles
├── backend/                 # Spring Boot application
│   └── src/main/java/       # Controllers, DAOs, Services
├── database/                # SQL scripts & DB configuration
└── docs/                    # API documentation and guides
```

---

## 🛠️ Getting Started

### Prerequisites
- **Node.js**: v18+ 
- **Java**: 17+
- **MySQL**: 8.0+
- **Maven**: 3.8+

### 1. Backend Setup
```bash
cd backend/backend
# Update application.properties with your DB credentials
./mvnw spring-boot:run
```

### 2. Frontend Setup
```bash
cd frontend
npm install
npm start
```
The application will be available at `http://localhost:4200`.

---

## 🤝 Contributing
1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License
Distributed under the MIT License. See `LICENSE` for more information.

---
<p align="center">Made with ❤️ for efficient resource management</p>
