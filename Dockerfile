# Use the official nginx image
FROM nginx:latest

# Copy your HTML file to nginx web root
COPY index.html /usr/share/nginx/html/index.html

# EXPOSE is documentation only; container Nginx listens on port 80
EXPOSE 80

# The default Nginx command runs automatically (nginx -g 'daemon off;')
