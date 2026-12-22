FROM eclipse-temurin:17-jdk AS build
WORKDIR /app
COPY Main.java .
RUN javac -encoding UTF-8 Main.java
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/Main.class ./
COPY index.html banco_embutido.csv ./
ENV PORT=10000
EXPOSE 10000
CMD ["java","Main"]
