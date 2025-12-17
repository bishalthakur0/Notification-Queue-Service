# Deployment Guide - Notification Queue Service

## 🎯 Quick Start: Deploy to Railway (Recommended)

Railway offers free hosting for Java applications with automatic GitHub integration.

### Step 1: Create Railway Account
1. Go to [Railway.app](https://railway.app/)
2. Click **"Start a New Project"**
3. Sign in with your GitHub account

### Step 2: Deploy from GitHub
1. Click **"Deploy from GitHub repo"**
2. Select **`bishalthakur0/Notification-Queue-Service`**
3. Railway will automatically detect it's a Maven/Spring Boot project

### Step 3: Configure Build Settings
Railway should auto-detect, but verify:
- **Build Command**: `mvn clean package -DskipTests`
- **Start Command**: `java -jar target/notification-service-0.0.1-SNAPSHOT.jar`

### Step 4: Set Environment Variables (Optional)
In Railway dashboard, add these variables if needed:
```
PORT=8080
SPRING_PROFILES_ACTIVE=prod
```

### Step 5: Deploy!
1. Click **"Deploy"**
2. Wait 2-3 minutes for build and deployment
3. Railway will provide a public URL like: `https://your-app.railway.app`

### Step 6: Test Your Deployment
```bash
# Health check
curl https://your-app.railway.app/actuator/health

# Send a notification
curl -X POST https://your-app.railway.app/notify \
  -H "Content-Type: application/json" \
  -d '{
    "userId": "123",
    "type": "EMAIL",
    "message": "Hello from deployed service!"
  }'

# Check notification status (use the ID from previous response)
curl https://your-app.railway.app/notify/{notificationId}
```

---

## 🚀 Alternative: Deploy to Render

Render also offers free hosting for Java applications.

### Steps:
1. Go to [Render.com](https://render.com/)
2. Sign in with GitHub
3. Click **"New +"** → **"Web Service"**
4. Connect your GitHub repository: `bishalthakur0/Notification-Queue-Service`
5. Configure:
   - **Name**: `notification-queue-service`
   - **Environment**: `Java`
   - **Build Command**: `mvn clean package -DskipTests`
   - **Start Command**: `java -jar target/notification-service-0.0.1-SNAPSHOT.jar`
6. Click **"Create Web Service"**

---

## 🔧 Alternative: Deploy to Heroku

**Note**: Heroku requires credit card verification even for free tier.

### Prerequisites:
- Heroku account
- Heroku CLI installed

### Steps:
```bash
# Login to Heroku
heroku login

# Create new Heroku app
heroku create notification-queue-service

# Add Java buildpack
heroku buildpacks:set heroku/java

# Deploy
git push heroku main

# Open your app
heroku open
```

---

## 📊 Monitoring Your Deployment

### Check Application Logs
**Railway**: Dashboard → Deployments → View Logs
**Render**: Dashboard → Logs tab
**Heroku**: `heroku logs --tail`

### Health Check Endpoint
All platforms should expose: `https://your-app-url/actuator/health`

### Database
The application uses H2 in-memory database by default. Data will reset on each deployment.

For persistent storage, consider:
- Railway PostgreSQL addon
- Render PostgreSQL database
- External database service

---

## 🔄 Automatic Deployments

Once connected to GitHub, these platforms automatically redeploy when you push to `main`:

```bash
# Make changes to your code
git add .
git commit -m "Your changes"
git push origin main

# Platform automatically rebuilds and redeploys!
```

---

## 🐛 Troubleshooting

### Build Fails
- Check Java version is 17
- Verify Maven dependencies download correctly
- Check build logs for specific errors

### Application Won't Start
- Verify PORT environment variable is set
- Check application logs for startup errors
- Ensure H2 database is configured correctly

### API Returns 404
- Verify the application started successfully
- Check the correct base URL is being used
- Ensure endpoints are: `/notify` and `/notify/{id}`

### Timeout Errors
- Free tier platforms may have cold start delays (30-60 seconds)
- First request after inactivity may be slow
- Consider upgrading to paid tier for better performance

---

## 📝 Next Steps

1. ✅ Deploy to your chosen platform
2. ✅ Test all API endpoints
3. ✅ Update README.md with your live URL
4. ✅ Share your deployed service!

### Update README with Live URL
Once deployed, add this to your README.md:

```markdown
## 🌐 Live Demo

**Deployed Application**: [https://your-app-url.railway.app](https://your-app-url.railway.app)

### Try it out:
```bash
# Send a notification
curl -X POST https://your-app-url.railway.app/notify \
  -H "Content-Type: application/json" \
  -d '{"userId": "123", "type": "EMAIL", "message": "Test notification"}'
```
```

---

## 💡 Tips

- **Free Tier Limits**: Most platforms sleep apps after inactivity. First request may take 30-60 seconds.
- **Logs**: Always check logs if something doesn't work.
- **Environment Variables**: Use platform-specific env vars for sensitive configuration.
- **Database**: For production, use a persistent database instead of H2 in-memory.

---

## 📞 Support

If you encounter issues:
1. Check platform-specific documentation
2. Review application logs
3. Verify environment variables are set correctly
4. Test locally first with `mvn spring-boot:run`
