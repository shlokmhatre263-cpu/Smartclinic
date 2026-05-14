# 📱 Smart Clinic

Smart Clinic is a professional Android-based clinic appointment management application developed using Java in Android Studio. The application allows users to register, log in securely, book doctor appointments, view appointments, edit or delete appointments, and manage login sessions efficiently.

---

## ✨ Features

- 🔐 User Registration & Login
- 💾 Session Management using SharedPreferences
- 📅 Book Doctor Appointments
- 📋 View Appointments
- ✏️ Edit Appointments
- 🗑️ Delete Appointments
- 🎨 Professional Clinic UI
- 📱 Splash Screen with Animations
- 🧭 Navigation Drawer
- 🗃️ SQLite Database Integration
- 🪪 Custom Appointment Card Layout
- ⏰ DatePicker & TimePicker Support

---

## 🛠️ Technologies Used

- Java
- Android Studio
- SQLite Database
- XML
- SharedPreferences
- ListView & Custom Adapter
- Navigation Drawer
- DatePicker & TimePicker

---

## 📂 Project Structure

```plaintext
com.example.smartclinic
│
├── SplashActivity.java
├── LoginActivity.java
├── RegisterActivity.java
├── DashboardActivity.java
├── BookAppointmentActivity.java
├── ViewAppointmentActivity.java

📸 Screens Included
Splash Screen
Login Screen
Register Screen
Dashboard
Book Appointment
View Appointment
Edit Appointment
🧠 Functionalities
👤 Authentication

Users can register and log in securely using SQLite database validation.

📅 Appointment Booking

Users can:

Select Doctor
Select Date & Time
Enter Problem Description
Save Appointment
📋 Appointment Management

Users can:

View all appointments
Edit appointment details
Delete appointments
💾 Session Login

The app remembers logged-in users using SharedPreferences.

🚀 Future Improvements
Online Firebase Database
Push Notifications
Doctor Availability System
Appointment Reminder
Payment Gateway Integration
Real-time Appointment Tracking
📷 App Preview

Splash Screen → Login → Dashboard → Book Appointment → View/Edit/Delete Appointment

👨‍💻 Developed By

Shlok Mhatre

📄 License

This project is developed for educational purposes as part of Mobile Application Development (MAD).
├── EditAppointmentActivity.java
├── DatabaseHelper.java
├── AppointmentAdapter.java
