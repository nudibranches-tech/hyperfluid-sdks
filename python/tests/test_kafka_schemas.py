# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class KafkaSchemasTest(unittest.TestCase):
    def test_list_kafka_service_live_topic_schemas(self) -> None:
        client, requests = mock(200, "application/json", "{}")
        call(
            client.kafka_schemas.list_kafka_service_live_topic_schemas,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "topic_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/schemas"
            ],
        )
