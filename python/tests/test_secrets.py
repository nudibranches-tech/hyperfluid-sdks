# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateSecretRequestBody, UpdateSecretRequestBody

from perseid_mock import call, decode, mock


class SecretsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"current_path":"sample","secrets":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","name":"sample","scope":"user","secret_path":"sample","secret_type":"oci_registry_config","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}],"total":9007199254740993}',
        )
        call(client.secrets.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets"],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","scope":"user","secret_path":"sample","secret_type":"scm_credential","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.secrets.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateSecretRequestBody,
                '{"name":"sample","secret_type":"plaintext","value":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
            ),
        )
        self.assertEqual(
            requests,
            ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets"],
        )

    def test_count(self) -> None:
        client, requests = mock(200, "application/json", '{"count":-9007199254740993}')
        call(client.secrets.count, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/count"
            ],
        )

    def test_list_tags(self) -> None:
        client, requests = mock(200, "application/json", '{"tags":["sample"]}')
        call(client.secrets.list_tags, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/tags"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","scope":"user","secret_path":"sample","secret_type":"scm_credential","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.secrets.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","scope":"user","secret_path":"sample","secret_type":"scm_credential","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.secrets.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateSecretRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.secrets.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_retrieve_value(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"name":"sample","value":{"type":"plaintext","value":"sample"}}',
        )
        call(
            client.secrets.retrieve_value,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6/value"
            ],
        )
