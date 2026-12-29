# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import ProduceKafkaMessageRequest

from perseid_mock import call, decode, mock


class KafkaMessagesTest(unittest.TestCase):
    def test_create_kafka_service_live_topic_message(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"offset":-9007199254740993,"partition":123456789,"timestamp_ms":-9007199254740993}',
        )
        call(
            client.kafka_messages.create_kafka_service_live_topic_message,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "topic_name",
            body=decode(
                ProduceKafkaMessageRequest, '{"value":"sample","value_encoding":"json"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/messages"
            ],
        )
