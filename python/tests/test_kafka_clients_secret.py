# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class KafkaClientsSecretTest(unittest.TestCase):
    def test_reveal(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"audience":"sample","client_secret":"sample","keycloak_client_id":"sample","token_endpoint":"sample"}',
        )
        call(
            client.kafka_clients.secret.reveal,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/secret/reveal"
            ],
        )

    def test_rotate(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.kafka_clients.secret.rotate,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/secret/rotate"
            ],
        )
