# Apache Jena Fuseki (공식 배포 zip을 받아 체크섬 확인 후 사용)
FROM eclipse-temurin:17-jre

ARG FUSEKI_VERSION=5.6.0
ARG FUSEKI_SHA512=19bfa2eafc6d349f6d98129c587e545656c15659d116c727770f1d65092938767e7b0ed3976355f47ac753560b37fc4872e6e4e53437c3cc2330edef3d56cf46

ADD https://archive.apache.org/dist/jena/binaries/apache-jena-fuseki-${FUSEKI_VERSION}.zip /tmp/fuseki.zip

RUN echo "${FUSEKI_SHA512}  /tmp/fuseki.zip" | sha512sum -c - \
    && apt-get update \
    && apt-get install -y --no-install-recommends unzip \
    && unzip -q /tmp/fuseki.zip -d /opt \
    && mv /opt/apache-jena-fuseki-${FUSEKI_VERSION} /opt/fuseki \
    && rm /tmp/fuseki.zip \
    && apt-get purge -y unzip \
    && rm -rf /var/lib/apt/lists/*

COPY entrypoint.sh /opt/fuseki/entrypoint.sh
RUN chmod +x /opt/fuseki/entrypoint.sh

WORKDIR /opt/fuseki
EXPOSE 3030
ENTRYPOINT ["/opt/fuseki/entrypoint.sh"]
