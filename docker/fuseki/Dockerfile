# Apache Jena Fuseki (공식 배포 zip을 받아 체크섬 확인 후 사용)
FROM eclipse-temurin:25-jre

ARG FUSEKI_VERSION=6.4.0
ARG FUSEKI_SHA512=5ca75a0c234328dfb45919b0c91f6bb86ed0d728734e0289fb2227fbb77d45eb4aac766b0fcfda9a2fa5fa40ccec45af80e35af9854a2644779402766dd0ceac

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
