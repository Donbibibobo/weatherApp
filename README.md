# Weather App - Clean Architecture Implementation

## 📱 Overview

A weather forecast Android application built with Kotlin, Jetpack Compose, and Clean Architecture. This project demonstrates multi-module architecture implementation and modern Android development practices.

### Features
- ✅ Current day weather display
- ✅ Weekly weather forecast
- ✅ City selection dropdown (5 preset cities + current location)
- ✅ Real-time weather data from Open-Meteo API

## 🏗️ Architecture

### Clean Architecture Layers
```
Presentation → Domain → Data
     ↓           ↓        ↓
  UI/ViewModel  Models  API/Repository
```

### Multi-Module Structure
```
WeatherApp/
├── app/                    # Application entry point
├── feature:weather/        # Weather feature module
│   ├── presentation/       # UI & ViewModels
│   ├── domain/            # Business logic & models
│   └── data/              # API & Repository implementation
└── core:common/           # Shared utilities & location services
```

### Module Responsibilities

**`app`** - Application Module
- App initialization
- Dependency injection setup (Koin)
- Application-level resources

**`feature:weather`** - Weather Feature Module
- Complete weather functionality
- Clean Architecture implementation
- Weather-specific UI components

**`core:common`** - Common Module
- Location tracking service
- Shared utilities (Resource wrapper)
- Cross-feature components

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose
- **Architecture**: Clean Architecture + MVVM
- **Dependency Injection**: Koin
- **Networking**: Retrofit + Moshi
- **Concurrency**: Coroutines + Flow
- **Weather API**: [Open-Meteo](https://open-meteo.com/)

## 🎯 Learning Journey & Development Process

This project was developed as part of a technical assignment to demonstrate understanding of Clean Architecture and Android modularization.

### Development Approach

1. **Research & Learning**: Used ChatGPT to explore Clean Architecture patterns and best practices
2. **Reference Implementation**: Found and studied [WeatherApp by Philipp Lackner](https://github.com/philipplackner/WeatherApp) as a learning reference
3. **Architecture Refactoring**: Transformed the single-module reference into a multi-module architecture
4. **Feature Enhancement**: Added weekly forecast and city selection features
5. **DI Migration**: Migrated from Dagger/Hilt to Koin for dependency injection

### AI-Assisted Development

**Tools Used**: ChatGPT/Claude
- Architecture design consultation
- Code refactoring guidance
- Problem-solving and debugging
- Best practices recommendations

## 📝 Key Refactoring Changes

### Before (Single Module)
- All code in one `app` module
- Dagger/Hilt for DI
- Basic current day weather only

### After (Multi-Module)
- Separated into `app` + `feature:weather` + `core:common`
- Koin for DI (simpler configuration)
- Clear separation of concerns
- Feature isolation for better scalability
- **Added:** Weekly Forecast (7-day weather display)
- **Added:** City Selection Dropdown (5 cities + current location)
- **Added:** Dynamic Location Support
- **Added:** Scrollable layout for better UX

## 🙏 Acknowledgments

- Original reference implementation by [Philipp Lackner](https://github.com/philipplackner/WeatherApp)
- This project is created for educational purposes as part of a technical assessment
- Weather data provided by [Open-Meteo API](https://open-meteo.com/)

## 📄 License

This project is for educational and assessment purposes only.