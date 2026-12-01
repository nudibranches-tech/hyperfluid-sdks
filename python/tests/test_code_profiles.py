# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import UpsertCodeProfileRequest

from perseid_mock import call, decode, mock


class CodeProfilesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"can_edit":false,"display_name":"sample","name":"sample","network":{},"secrets":[{"name":"sample","secret":{"name":"sample"}}],"sharing":"personal","variables":[{"name":"sample","value":"sample"}]}]',
        )
        call(
            client.code.profiles.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"can_edit":false,"display_name":"sample","name":"sample","network":{},"secrets":[{"name":"sample","secret":{"name":"sample"}}],"sharing":"personal","variables":[{"name":"sample","value":"sample"}]}',
        )
        call(
            client.code.profiles.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                UpsertCodeProfileRequest,
                '{"display_name":"sample","network":{},"sharing":"personal"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"can_edit":false,"display_name":"sample","name":"sample","network":{},"secrets":[{"name":"sample","secret":{"name":"sample"}}],"sharing":"personal","variables":[{"name":"sample","value":"sample"}]}',
        )
        call(
            client.code.profiles.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles/name"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"can_edit":false,"display_name":"sample","name":"sample","network":{},"secrets":[{"name":"sample","secret":{"name":"sample"}}],"sharing":"personal","variables":[{"name":"sample","value":"sample"}]}',
        )
        call(
            client.code.profiles.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            body=decode(
                UpsertCodeProfileRequest,
                '{"display_name":"sample","network":{},"sharing":"personal"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles/name"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.code.profiles.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles/name"
            ],
        )
