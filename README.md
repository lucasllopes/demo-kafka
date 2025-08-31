docker run -d --name broker `
  -p 9092:9092 `
-p 9093:9093 `
  -e KAFKA_NODE_ID=1 `
-e KAFKA_PROCESS_ROLES=broker,controller `
  -e KAFKA_LISTENERS='PLAINTEXT://0.0.0.0:9092,CONTROLLER://0.0.0.0:9093' `
-e KAFKA_ADVERTISED_LISTENERS='PLAINTEXT://localhost:9092' `
  -e KAFKA_LISTENER_SECURITY_PROTOCOL_MAP='PLAINTEXT:PLAINTEXT,CONTROLLER:PLAINTEXT' `
-e KAFKA_CONTROLLER_LISTENER_NAMES=CONTROLLER `
  -e KAFKA_CONTROLLER_QUORUM_VOTERS='1@localhost:9093' `
-e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 `
apache/kafka:latest


executar container com nome broker
docker exec --workdir /opt/kafka/bin/ -it broker sh

criar topico
./kafka-topics.sh --bootstrap-server localhost:9092 --create --topic ordem-compra --partitions 3
