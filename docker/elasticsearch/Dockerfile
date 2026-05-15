FROM docker.elastic.co/elasticsearch/elasticsearch:8.13.0

RUN elasticsearch-plugin install --batch https://github.com/medcl/elasticsearch-analysis-ik/releases/download/v8.13.0/elasticsearch-analysis-ik-8.13.0.zip

COPY ik/custom.dic /usr/share/elasticsearch/plugins/analysis-ik/config/custom.dic
