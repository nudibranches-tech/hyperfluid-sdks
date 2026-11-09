# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateHfRabbitMqCrdRequestBody,
    PatchHfRabbitMqCrdRequestBody,
)

from perseid_mock import call, decode, mock


class HfRabbitMqsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","plugins":["mqtt"],"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}]',
        )
        call(
            client.hf_rabbit_mqs.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs"
            ],
        )

    def test_create_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","plugins":["mqtt"],"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.hf_rabbit_mqs.create_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateHfRabbitMqCrdRequestBody, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs/crd"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","plugins":["mqtt"],"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.hf_rabbit_mqs.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_retrieve_crd(self) -> None:
        client, requests = mock(200, "application/json", '{"plugins":["stream"]}')
        call(
            client.hf_rabbit_mqs.retrieve_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.hf_rabbit_mqs.delete_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_update_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.hf_rabbit_mqs.update_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PatchHfRabbitMqCrdRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_rotate_credentials(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.hf_rabbit_mqs.rotate_credentials,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs/3fa85f64-5717-4562-b3fc-2c963f66afa6/rotate-credentials"
            ],
        )
