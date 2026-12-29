# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import ApproveKafkaRebalanceRequest

from perseid_mock import call, decode, mock


class KafkaServicesRebalanceTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(200, "application/json", '{"state":"sample"}')
        call(
            client.kafka_services.rebalance.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(200, "application/json", '{"state":"sample"}')
        call(
            client.kafka_services.rebalance.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance"
            ],
        )

    def test_approve(self) -> None:
        client, requests = mock(200, "application/json", '{"state":"sample"}')
        call(
            client.kafka_services.rebalance.approve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(ApproveKafkaRebalanceRequest, '{"request_id":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance/approve"
            ],
        )
