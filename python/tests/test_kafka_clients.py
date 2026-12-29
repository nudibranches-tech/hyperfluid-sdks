# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import UpdateKafkaHfClientRequest, CreateKafkaHfClientRequest

from perseid_mock import call, decode, mock


class KafkaClientsTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"pending","role":"connect","secret_revealable":false,"secret_version":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_clients.retrieve, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests, ["GET /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(client.kafka_clients.delete, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            ["DELETE /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"pending","role":"connect","secret_revealable":false,"secret_version":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_clients.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateKafkaHfClientRequest, "{}"),
        )
        self.assertEqual(
            requests,
            ["PATCH /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_retrieve_connection_info(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"audience":"sample","cluster_ca_available":false,"granted_topics":["sample"],"sasl_mechanism":"sample","security_protocol":"sample"}',
        )
        call(
            client.kafka_clients.retrieve_connection_info,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/connection-info"
            ],
        )

    def test_list_kafka_service_clients(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"ready","role":"console","secret_revealable":false,"secret_version":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.kafka_clients.list_kafka_service_clients,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/clients"],
        )

    def test_create_kafka_service_client(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"pending","role":"connect","secret_revealable":false,"secret_version":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.kafka_clients.create_kafka_service_client,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateKafkaHfClientRequest, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/clients"
            ],
        )
