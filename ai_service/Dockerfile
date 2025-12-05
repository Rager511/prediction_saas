FROM python:3.11-slim

WORKDIR /app/ai_service

# Copy requirements and install
COPY ai_service/requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

# Copy all code
COPY ai_service/ .

# Expose port
EXPOSE 8000

# Start service
CMD ["uvicorn", "main:app", "--host", "0.0.0.0", "--port", "8000"]
