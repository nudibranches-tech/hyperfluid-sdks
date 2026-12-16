# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class InventoryTest(unittest.TestCase):
    def test_retrieve_organization_overview(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"attention":[{"id":"sample","kind":"nextflow","name":"sample","status":"running"}],"attention_total":9007199254740993,"counts":[{"failing":9007199254740993,"in_progress":9007199254740993,"kind":"forgejo_runner","running":9007199254740993,"stopped":-9007199254740993,"unknown":-9007199254740993}],"created_this_week":9007199254740993,"environments":[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","slug":"sample"}],"organization_has_environments":true,"recent":[{"at":"2024-03-15T10:30:45.123+02:00","id":"sample","kind":"compute_dock","name":"sample"}]}',
        )
        call(
            client.inventory.retrieve_organization_overview,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/overview"],
        )

    def test_list_organization_resources(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"id":"sample","kind":"pipeline","name":"sample","owner_is_me":true,"status":"failing"}],"kinds":["container_app"],"page":-9007199254740993,"per_page":9007199254740993,"total":-9007199254740993}',
        )
        call(
            client.inventory.list_organization_resources,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/resources"
            ],
        )
