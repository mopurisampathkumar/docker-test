FROM openjdk:26
COPY target/backend-0.0.1-SNAPSHOT.jar backend-0.0.1-SNAPSHOT.jar
ENTRYPOINT [ "java","-jar","/backend-0.0.1-SNAPSHOT.jar" ]
# 1. First, create the postgres user and group
RUN addgroup -S postgres && adduser -S -G postgres postgres
 
# 2. THEN run the chown command
RUN chown -R postgres:postgres /var/lib/postgresql/data
 
# 3. Switch the user to postgres for security (optional, but good practice)
USER postgres