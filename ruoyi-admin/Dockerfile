FROM anapsix/alpine-java:8_server-jre_unlimited

MAINTAINER Lion Li

RUN mkdir -p /ruoyi/server
RUN mkdir -p /ruoyi/server/logs
RUN mkdir -p /ruoyi/server/temp


ENV TZ Asia/Shanghai

RUN ln -fs /usr/share/zoneinfo/${TZ} /etc/localtime \
    && echo ${TZ} > /etc/timezone

WORKDIR /ruoyi/server

EXPOSE 65534

ADD ./target/ruoyi-admin.jar ./app.jar

ENTRYPOINT ["java","-Djava.security.=file:/prod/./urandom", "-Dfile.encoding=utf-8", "-jar", "-Dspring.profiles.active=prod", "app.jar"]
