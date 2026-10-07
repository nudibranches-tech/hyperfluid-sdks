# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateKafkaHfTopicRequest, UpdateKafkaHfTopicRequest

from perseid_mock import call, decode, mock


class KafkaTopicsTest(unittest.TestCase):
    def test_list_kafka_service_topics(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.kafka_topics.list_kafka_service_topics,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics"],
        )

    def test_create_kafka_service_topic(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_topics.create_kafka_service_topic,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateKafkaHfTopicRequest, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            ["POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics"],
        )

    def test_retrieve_kafka_service_topic(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_topics.retrieve_kafka_service_topic,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_kafka_service_topic(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.kafka_topics.delete_kafka_service_topic,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_kafka_service_topic(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_topics.update_kafka_service_topic,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateKafkaHfTopicRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
