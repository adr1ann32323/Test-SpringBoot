# CoopCredit Frontend - React Application

Modern web frontend for the CoopCredit credit management system, built with React, Vite, and Bootstrap 5.

![React](https://img.shields.io/badge/React-18.3.1-blue)
![Vite](https://img.shields.io/badge/Vite-6.0.1-purple)
![Bootstrap](https://img.shields.io/badge/Bootstrap-5.3.2-indigo)

---



React web application that provides an intuitive interface to interact with the CoopCredit system. Allows users to authenticate, manage credit applications, and evaluate applications according to their role.

---

## ✨ Features

### 🔐 Authentication
- Login with JWT
- Register new users
- Role selection during registration
- Auto-logout on expired session (401)
- Secure token storage in localStorage

### 📊 Dashboard
- Tab navigation
- Current user information
- Sidebar with role-based options
- Functional logout

### 📝 Application Management
- **View applications**: Complete list with details
- **Create application**: Form with validations
- **Evaluate application**: For analysts and admins
- Visual states with badges (PENDING, APPROVED, REJECTED)
- Modals for complete details

### 🎨 UI/UX
- Responsive design (mobile-first)
- Bootstrap 5 components
- Bootstrap Icons
- Visual feedback (alerts, spinners)
- Clear error/success messages

---

## 🛠️ Technologies

- **React 18.3.1** - UI Library
- **Vite 6.0.1** - Build tool and dev server
- **Bootstrap 5.3.2** - CSS Framework (via CDN)
- **Bootstrap Icons** - Iconography
- **Native Fetch API** - HTTP requests (without axios)
- **JavaScript (ES6+)** - Programming language

---

## 📦 Prerequisites

- **Node.js** 18 or higher
- **npm** 9 or higher
- **Backend API** running on `http://localhost:8080`

---

## 🚀 Installation

### 1. Navigate to the frontend folder

```bash
cd coopcredit-frontend
```

### 2. Install dependencies

```bash
npm install
```

### 3. Verify installation

```bash
npm list
```

You should see:
```
coopcredit-frontend@1.0.0
├── react@18.3.1
├── react-dom@18.3.1
└── vite@6.0.1
```

---

## 🏃 Execution

### Development Mode

```bash
npm run dev
```

The application will be available at: **http://localhost:5173**

### Build for Production

```bash
npm run build
```

Optimized files are generated in the `dist/` folder

### Build Preview

```bash
npm run preview
```

Preview of the production version at: **http://localhost:4173**

---

## 📁 Project Structure

```
coopcredit-frontend/
├── public/                     # Static public files
├── src/
│   ├── components/             # React Components
│   │   ├── Login.jsx           # Login and Register
│   │   ├── Dashboard.jsx       # Main Dashboard
│   │   ├── ApplicationsList.jsx   # Applications list
│   │   ├── CreateApplication.jsx  # Create form
│   │   └── EvaluateApplication.jsx # Evaluate applications
│   ├── services/
│   │   └── api.js              # API Service (fetch)
│   ├── App.jsx                 # Root component
│   └── main.jsx                # Entry point
├── index.html                  # Main HTML (with Bootstrap CDN)
├── package.json                # npm dependencies
├── vite.config.js              # Vite configuration
└── README.md                   # This file
```

---

## 🔌 API Service

File: `src/services/api.js`

### Main Function: `fetchAPI`

Fetch wrapper with automatic features:

```javascript
const fetchAPI = async (url, options = {}) => {
  // ✅ Automatically adds JWT token
  // ✅ Handles 401 errors (redirect to login)
  // ✅ Parses JSON responses
  // ✅ Handles HTTP errors
}
```

### Available Services

#### authService
```javascript
authService.login(username, password)
authService.register(userData)
authService.logout()
authService.getCurrentUser()
authService.isAuthenticated()
```

#### affiliatesService
```javascript
affiliatesService.getAll()
affiliatesService.getById(id)
affiliatesService.getByDocument(document)
affiliatesService.create(data)
affiliatesService.update(id, data)
```

#### applicationsService
```javascript
applicationsService.getAll()
applicationsService.getById(id)
applicationsService.getByAffiliate(affiliateId)
applicationsService.getPending()
applicationsService.create(data)
applicationsService.evaluate(id)
```

---

## 🗺️ Routes and Navigation

### Main Routes

| Route | Component | Requires Auth | Description |
|------|------------|---------------|-------------|
| `/` | Login | ❌ | Login/register page |
| `/dashboard` | Dashboard | ✅ | Main Dashboard |

### Tab Navigation

Inside the Dashboard:

| Tab | View | Roles |
|-----|-------|-------|
| `applications` | ApplicationsList | All |
| `create` | CreateApplication | All |
| `evaluate` | EvaluateApplication | ANALYST, ADMIN |

---

## 🔐 Authentication

### Login Flow

```mermaid
sequenceDiagram
    participant U as User
    participant L as Login Component
    participant API as API Service
    participant BE as Backend
    participant LS as localStorage
    
    U->>L: Enter credentials
    L->>API: authService.login()
    API->>BE: POST /auth/login
    BE-->>API: {token, username}
    API->>LS: Save token
    API->>LS: Save user data
    API-->>L: Success
    L->>U: Redirect to Dashboard
```

### Token Management

1. **On login/register:**
   ```javascript
   localStorage.setItem('token', data.token)
   localStorage.setItem('user', JSON.stringify({username: data.username}))
   ```

2. **On each request:**
   ```javascript
   const token = localStorage.getItem('token')
   headers['Authorization'] = `Bearer ${token}`
   ```

3. **On receiving 401:**
   ```javascript
   localStorage.removeItem('token')
   localStorage.removeItem('user')
   window.location.href = '/login'
   ```

## 🧪 Testing Frontend (Manual)

### Test 1: Login
1. Go to http://localhost:5173
2. Enter: `analyst` / `analyst123`
3. Click "Sign In"
4. ✅ Should redirect to Dashboard

### Test 2: View Applications
1. In Dashboard, tab "Applications"
2. ✅ Should display list of applications
3. Click "View" on an application
4. ✅ Should open modal with details

### Test 3: Create Application
1. Tab "New Application"
2. Fill out form
3. Click "Create Application"
4. ✅ Should show success message

### Test 4: Evaluate Application
1. Login as analyst
2. Tab "Evaluate"
3. Click "Evaluate Now" on an application
4. ✅ Should evaluate and change status

---

## 🐛 Troubleshooting

### Error: "Cannot connect to backend"
- Verify that the backend is running on port 8080
- Check the browser console for CORS errors

### Error: "Login failed"
- Verify credentials
- Check that the database has the test users

### Error: "Token expired"
- The JWT token expires after 24 hours
- Logout and login again

### Styles don't load
- Verify internet connection (Bootstrap via CDN)
- Check the browser console

---

## 🔧 Configuration

### API Base URL

To change the backend URL, edit `src/services/api.js`:

```javascript
const API_BASE_URL = 'http://localhost:8080';
```

In production, you can use environment variables:

```javascript
const API_BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080';
```

And create `.env`:
```
VITE_API_URL=https://api.coopcredit.com
```

---

## 📚 Additional Resources

### Documentation
- [React](https://react.dev/)
- [Vite](https://vitejs.dev/)
- [Bootstrap](https://getbootstrap.com/)
- [Bootstrap Icons](https://icons.getbootstrap.com/)

### Backend API
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI Docs: http://localhost:8080/v3/api-docs

---

## 👨‍💻 Development

### Add new component

1. Create file in `src/components/`:
```jsx
export default function MyComponent() {
  return <div>My Component</div>
}
```

2. Import in `App.jsx` or `Dashboard.jsx`

### Add new API service

1. Edit `src/services/api.js`:
```javascript
export const myService = {
  myMethod: async () => {
    return await fetchAPI('/my-endpoint');
  }
};
```

---

## 📄 License

This project is part of the CoopCredit system - Module 6.1 Exercise RIWI.


