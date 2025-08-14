# React Native Brownfield Project

This is a wrapper project that contains two main components for a React Native brownfield implementation:

## Project Structure

- **`native-android/`** - Native Android application with React Native integration
- **`react-native-brownfield/`** - React Native application that integrates with the native Android app

## What is Brownfield?

Brownfield development refers to integrating React Native into existing native applications. This approach allows you to:
- Gradually migrate existing native apps to React Native
- Maintain native functionality while adding React Native features
- Leverage existing native code and libraries

## Getting Started

### Prerequisites
- Node.js (v16 or later)
- Android Studio
- React Native CLI
- Java Development Kit (JDK)

### Setup Instructions

1. **Clone this repository**
   ```bash
   git clone <your-repo-url>
   cd brownfield-test-local
   ```

2. **Install React Native dependencies**
   ```bash
   cd react-native-brownfield
   npm install
   # or
   yarn install
   ```

3. **Setup Android environment**
   ```bash
   cd ../native-android
   # Open in Android Studio or use command line
   ./gradlew build
   ```

4. **Run the application**
   ```bash
   # From react-native-brownfield directory
   npx react-native run-android
   ```

## Development Workflow

1. **Native Android Development**: Work in the `native-android/` directory for native Android features
2. **React Native Development**: Work in the `react-native-brownfield/` directory for React Native components
3. **Integration**: The projects are configured to work together through the brownfield setup

## Building

### Android
```bash
cd native-android
./gradlew assembleDebug
```

### React Native Bundle
```bash
cd react-native-brownfield
npx react-native bundle --platform android --dev false --entry-file index.js --bundle-output android/app/src/main/assets/index.android.bundle --assets-dest android/app/src/main/res
```

## Troubleshooting

- Ensure both projects are properly configured
- Check that all dependencies are installed
- Verify Android SDK and build tools are properly set up
- Check Metro bundler is running for React Native development

## Contributing

1. Make changes in the appropriate project directory
2. Test both native and React Native functionality
3. Ensure integration works correctly
4. Commit changes to the wrapper repository

## License

[Your License Here] 