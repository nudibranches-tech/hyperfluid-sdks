# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateEgressListRequest, UpdateEgressListRequest

from perseid_mock import call, decode, mock


class EgressListsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":true,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"}],"name":"sample","resource_version":"sample"}]',
        )
        call(
            client.egress.lists.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":true,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"}],"name":"sample","resource_version":"sample"}',
        )
        call(
            client.egress.lists.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateEgressListRequest, '{"rules":[{}]}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":true,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"}],"name":"sample","resource_version":"sample"}',
        )
        call(
            client.egress.lists.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":true,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"}],"name":"sample","resource_version":"sample"}',
        )
        call(
            client.egress.lists.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name",
            body=decode(UpdateEgressListRequest, '{"rules":[{}]}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.egress.lists.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name"
            ],
        )

    def test_retrieve_impact(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"attached":[{"kind":"sample","name":"sample"}],"count":123456789}',
        )
        call(
            client.egress.lists.retrieve_impact,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "list_name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name/impact"
            ],
        )
