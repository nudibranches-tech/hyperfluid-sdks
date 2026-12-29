# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class KafkaTopicsTest(unittest.TestCase):
    def test_retrieve_kafka_service_broker(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"brokers":[{"host":"sample","id":-2147483648,"port":2147483647}],"partition_count":9007199254740993,"reachability":"unreachable","topic_count":9007199254740993}',
        )
        call(
            client.kafka_topics.retrieve_kafka_service_broker,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/broker"],
        )
