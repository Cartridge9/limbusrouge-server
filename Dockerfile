FROM bellsoft/liberica-openjdk-alpine:21 AS builder

# 컨테이너 작업 폴더 설정
WORKDIR /app

# 코드를 app 폴더로 복사
COPY . .

RUN chmod +x ./gradlew
# 컨테이너에 복사된 코드로 실행파일(.jar)을 생성
RUN ./gradlew clean build -x test

# 구동
FROM bellsoft/liberica-openjdk-alpine:21

# 컨테이너 내부 작업 폴더 설정
WORKDIR /app

# 실행할때 .jar만 복사해서 실행.
COPY --from=builder /app/build/libs/*.jar app.jar

# 포트를 8080 쓴다는걸 명시
EXPOSE 8080

# 컨테이너가 실행되자마자 생성된 .jar를 실행하도록 수정
ENTRYPOINT ["java", "-jar", "app.jar"]
