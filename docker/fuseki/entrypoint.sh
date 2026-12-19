#!/bin/sh
# /data 아래 모든 .ttl 파일을 하나로 합쳐 데이터셋 /shopops 로 올린다.
# 추가 인자(예: --rdfs=/data/shopops_tbox.ttl)는 fuseki-server에 그대로 전달한다.
set -e

combined=/tmp/shopops_all.ttl
: > "${combined}"
for f in /data/*.ttl; do
    [ -e "${f}" ] || continue
    echo "load: ${f}"
    cat "${f}" >> "${combined}"
    echo >> "${combined}"
done

exec java -jar /opt/fuseki/fuseki-server.jar \
    --file="${combined}" "$@" /shopops
