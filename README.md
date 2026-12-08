# dispatcher-service


Load docker image into minikube:

```bash
docker save dispatcher-service:latest | minikube -p polar image load -
minikube -p polar image ls | grep dispatcher-service
```
