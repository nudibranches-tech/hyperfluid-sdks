# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import ResetKafkaConsumerGroupOffsetsRequest

from perseid_mock import call, decode, mock


class KafkaConsumerGroupsTest(unittest.TestCase):
    def test_list_kafka_service_consumer_groups(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"group_id":"sample","members":-2147483648,"state":"sample","topics":["sample"]}],"limit":9007199254740993,"page":-9007199254740993,"reachability":"unreachable","total":-9007199254740993}',
        )
        call(
            client.kafka_consumer_groups.list_kafka_service_consumer_groups,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups"
            ],
        )

    def test_retrieve_kafka_service_consumer_group(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"group_id":"sample","members":[{"assignments":[{"partition":2147483647,"topic":"sample"}],"client_id":"sample","host":"sample","member_id":"sample"}],"offsets":[{"end_offset":-9007199254740993,"partition":-123456789,"topic":"sample"}],"protocol":"sample","state":"sample"}',
        )
        call(
            client.kafka_consumer_groups.retrieve_kafka_service_consumer_group,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "group_id",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id"
            ],
        )

    def test_delete_kafka_service_consumer_group(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.kafka_consumer_groups.delete_kafka_service_consumer_group,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "group_id",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id"
            ],
        )

    def test_offsets_reset_kafka_service_consumer_group(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"dry_run":false,"offsets":[{"new_offset":-9007199254740993,"partition":-123456789,"topic":"sample"}]}',
        )
        call(
            client.kafka_consumer_groups.offsets_reset_kafka_service_consumer_group,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "group_id",
            body=decode(
                ResetKafkaConsumerGroupOffsetsRequest,
                '{"dry_run":false,"target":{"kind":"latest"},"topics":[{"topic":"sample"}]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id/offsets/reset"
            ],
        )
