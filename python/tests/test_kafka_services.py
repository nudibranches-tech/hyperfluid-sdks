# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import UpdateKafkaHfServiceRequest, CreateKafkaHfServiceRequest

from perseid_mock import call, decode, mock


class KafkaServicesTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"authorization":"grants","broker_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","min_insync_replicas":-123456789,"name":"sample","replication_factor":-2147483648,"schema_registry_enabled":false,"slug":"sample","status":"sample","storage_size_gb":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_services.retrieve, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_delete_kafka_hf_service(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.kafka_services.delete_kafka_hf_service,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["DELETE /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"authorization":"grants","broker_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","min_insync_replicas":-123456789,"name":"sample","replication_factor":-2147483648,"schema_registry_enabled":false,"slug":"sample","status":"sample","storage_size_gb":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_services.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateKafkaHfServiceRequest, "{}"),
        )
        self.assertEqual(
            requests,
            ["PATCH /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_retrieve_cluster_ca(self) -> None:
        client, requests = mock(200, "application/json", '{"pem":"sample"}')
        call(
            client.kafka_services.retrieve_cluster_ca,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/cluster-ca"
            ],
        )

    def test_retrieve_metadata(self) -> None:
        client, requests = mock(200, "application/json", "{}")
        call(
            client.kafka_services.retrieve_metadata,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/metadata"
            ],
        )

    def test_node_pool_migration(self) -> None:
        client, requests = mock(200, "application/json", '{"phase":"sample"}')
        call(
            client.kafka_services.node_pool_migration,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/node-pool-migration"
            ],
        )

    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"authorization":"grants","broker_replicas":2147483647,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","min_insync_replicas":-123456789,"name":"sample","replication_factor":2147483647,"schema_registry_enabled":true,"slug":"sample","status":"sample","storage_size_gb":-123456789,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.kafka_services.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"authorization":"grants","broker_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","min_insync_replicas":-123456789,"name":"sample","replication_factor":-2147483648,"schema_registry_enabled":false,"slug":"sample","status":"sample","storage_size_gb":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_services.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateKafkaHfServiceRequest, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services"
            ],
        )

    def test_delete_kafka_hf_service_by_harbor(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.kafka_services.delete_kafka_hf_service_by_harbor,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
