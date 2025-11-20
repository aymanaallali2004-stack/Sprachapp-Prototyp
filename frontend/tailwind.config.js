/** @type {import('tailwindcss').Config} */
  module.exports = {
  darkMode: 'class',
  content: [
    "./src/**/*.{html,ts}"
  ],
  theme: {
    extend: {
      colors: {
        primary: "#4A90E2",
        secondary: "#F5A623",
        "background-light": "#f5f7fa",
        "background-dark": "#101922",
        "text-light": "#4A4A4A",
        "text-dark": "#E0E0E0",
      },
      fontFamily: {
        display: ["Manrope", "sans-serif"]
      },
      borderRadius: {
        DEFAULT: "0.25rem",
        lg: "0.5rem",
        xl: "0.75rem",
        full: "9999px",
      },
    },
  },
  plugins: [
    require('@tailwindcss/forms'),
    require('@tailwindcss/container-queries')
  ],
}
