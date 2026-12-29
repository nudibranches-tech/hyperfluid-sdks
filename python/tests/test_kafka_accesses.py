# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import UpdateKafkaHfAccessRequest, CreateKafkaHfAccessRequest

from perseid_mock import call, decode, mock


class KafkaAccessesTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","full_access":false,"grants":[{"name":"sample","operations":["delete"],"pattern_type":"literal","resource_type":"topic"}],"id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_accesses.retrieve, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(client.kafka_accesses.delete, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            ["DELETE /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","full_access":false,"grants":[{"name":"sample","operations":["delete"],"pattern_type":"literal","resource_type":"topic"}],"id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_accesses.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateKafkaHfAccessRequest, "{}"),
        )
        self.assertEqual(
            requests,
            ["PATCH /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_list_kafka_service_accesses(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","full_access":true,"grants":[{"name":"sample","operations":["write"],"pattern_type":"prefixed","resource_type":"topic"}],"id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"deleting","updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.kafka_accesses.list_kafka_service_accesses,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/accesses"
            ],
        )

    def test_create_kafka_service_access(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","full_access":false,"grants":[{"name":"sample","operations":["delete"],"pattern_type":"literal","resource_type":"topic"}],"id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_accesses.create_kafka_service_access,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateKafkaHfAccessRequest,
                '{"client_id":"00000000-0000-0000-0000-000000000000","name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/accesses"
            ],
        )
