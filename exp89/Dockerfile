# Use an official Nginx image as the base image
FROM nginx:latest

# Copy static HTML file to Nginx html directory
COPY EventRegistrationForm.html /usr/share/nginx/html/

# Expose port 80
EXPOSE 80

# Start Nginx server
CMD ["nginx", "-g", "daemon off;"]
