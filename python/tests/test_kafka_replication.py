# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    UpdateKafkaHfReplicationRequest,
    CreateKafkaHfReplicationRequest,
)

from perseid_mock import call, decode, mock


class KafkaReplicationTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"connectors":[{"name":"sample","state":"sample","tasks":[{"id":-2147483648,"state":"sample"}]}],"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","phase":"pending","source_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","topics_pattern":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_replication.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.kafka_replication.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["DELETE /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"connectors":[{"name":"sample","state":"sample","tasks":[{"id":-2147483648,"state":"sample"}]}],"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","phase":"pending","source_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","topics_pattern":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_replication.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateKafkaHfReplicationRequest, "{}"),
        )
        self.assertEqual(
            requests,
            ["PATCH /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"connectors":[{"name":"sample","state":"sample","tasks":[{"id":123456789,"state":"sample"}]}],"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","phase":"running","source_kafka_service_id":"00000000-0000-0000-0000-000000000000","target_kafka_service_id":"00000000-0000-0000-0000-000000000000","topics_pattern":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.kafka_replication.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-replications"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"connectors":[{"name":"sample","state":"sample","tasks":[{"id":-2147483648,"state":"sample"}]}],"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","phase":"pending","source_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","topics_pattern":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_replication.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateKafkaHfReplicationRequest,
                '{"name":"sample","source_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","topics_pattern":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-replications"
            ],
        )
