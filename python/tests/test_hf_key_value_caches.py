# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateHfKeyValueCacheCrdRequestBody,
    PatchHfKeyValueCacheCrdRequestBody,
)

from perseid_mock import call, decode, mock


class HfKeyValueCachesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","image":"sample","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.hf_key_value_caches.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-key-value-caches"
            ],
        )

    def test_create_hf_key_value_cache_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","image":"sample","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.hf_key_value_caches.create_hf_key_value_cache_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateHfKeyValueCacheCrdRequestBody, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-key-value-caches/crd"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","image":"sample","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.hf_key_value_caches.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-key-value-caches/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_retrieve_crd(self) -> None:
        client, requests = mock(200, "application/json", '{"image":"sample"}')
        call(
            client.hf_key_value_caches.retrieve_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-key-value-caches/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.hf_key_value_caches.delete_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-key-value-caches/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_update_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.hf_key_value_caches.update_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PatchHfKeyValueCacheCrdRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-key-value-caches/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )
