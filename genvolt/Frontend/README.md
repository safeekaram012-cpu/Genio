# GenVolt Frontend

Premium Digital Marketing & IT Company Website

## Technology Stack

- HTML5
- CSS3
- Vanilla JavaScript (ES6+)

## Project Structure

```
Frontend/
├── index.html (Home Page)
├── about.html (About Page)
├── services.html (Services Page)
├── portfolio.html (Portfolio Page)
├── pricing.html (Pricing Page)
├── blog.html (Blog Page)
├── contact.html (Contact Page)
├── css/
│   └── style.css (Main Stylesheet)
├── js/
│   └── script.js (Main JavaScript File)
├── images/ (Image assets)
└── assets/ (Additional assets)
```

## Features

### Design
- Premium, luxury, modern design
- Glassmorphism effects
- Gradient backgrounds
- Dark/Light mode toggle
- Responsive design for all screen sizes
- SEO-friendly structure

### Animations
- Smooth scrolling
- Scroll animations
- Loading screen
- Premium hover animations
- Counter animations
- Parallax effects
- Button ripple effects

### Functionality
- Sticky navigation
- Mobile menu toggle
- Theme persistence (localStorage)
- Portfolio filter
- FAQ accordion
- Contact form validation
- Newsletter subscription
- Lazy loading images

## Pages

### Home (index.html)
- Hero section with animated gradient orbs
- Services preview
- About preview
- Portfolio preview
- Testimonials
- Call-to-action section

### About (about.html)
- Mission statement
- Company values
- Team section
- Statistics

### Services (services.html)
- Complete services list
- Service categories
- Process steps
- Call-to-action

### Portfolio (portfolio.html)
- Portfolio grid
- Category filter
- Project details
- Statistics

### Pricing (pricing.html)
- Pricing plans
- Feature comparison
- FAQ section
- Call-to-action

### Blog (blog.html)
- Blog posts grid
- Category filtering
- Newsletter subscription
- Call-to-action

### Contact (contact.html)
- Contact information
- Contact form with validation
- Google Maps integration
- Social media links

## Customization

### Colors
Edit CSS variables in `css/style.css`:
```css
:root {
    --accent-primary: #667eea;
    --accent-secondary: #764ba2;
    --accent-gold: #d4af37;
    /* ... more variables */
}
```

### API Endpoint
Update the API endpoint in `js/script.js`:
```javascript
const API_BASE_URL = 'http://localhost:8080/api';
```

### Contact Form
The contact form is configured to send data to the Spring Boot backend. Update the `submitFormData` function in `js/script.js` with your actual API endpoint.

## Browser Support

- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)

## Performance

- Optimized CSS with variables
- Debounced scroll events
- Throttled resize events
- Lazy loading images
- Intersection Observer for animations

## Deployment

1. Build the frontend files
2. Upload to your web server or hosting provider
3. Ensure the backend API is accessible
4. Update API endpoint in script.js if needed

## License

Copyright © 2024 GenVolt. All rights reserved.
