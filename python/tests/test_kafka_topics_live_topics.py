# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class KafkaTopicsLiveTopicsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"drift":"unmanaged","internal":false,"name":"sample","partitions":-2147483648,"replication_factor":123456789}],"limit":9007199254740993,"page":-9007199254740993,"reachability":"unreachable","total":-9007199254740993}',
        )
        call(
            client.kafka_topics.live_topics.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics"
            ],
        )

    def test_adopt(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_topics.live_topics.adopt,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "topic_name",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/adopt"
            ],
        )

    def test_list_configs(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"configs":[{"name":"sample","read_only":false,"sensitive":true,"source":"sample"}]}',
        )
        call(
            client.kafka_topics.live_topics.list_configs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "topic_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/configs"
            ],
        )
