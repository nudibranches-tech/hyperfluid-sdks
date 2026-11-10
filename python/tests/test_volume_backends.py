# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import HarborStorageBudget

from perseid_mock import call, decode, mock


class VolumeBackendsTest(unittest.TestCase):
    def test_retrieve_organization_harbor_storage_budget(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"budget":{},"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","updated_by":"sample"}',
        )
        call(
            client.volume_backends.retrieve_organization_harbor_storage_budget,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget"
            ],
        )

    def test_update_organization_harbor_storage_budget(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"budget":{},"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","updated_by":"sample"}',
        )
        call(
            client.volume_backends.update_organization_harbor_storage_budget,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(HarborStorageBudget, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget"
            ],
        )

    def test_delete_organization_harbor_storage_budget(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.volume_backends.delete_organization_harbor_storage_budget,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budget"
            ],
        )

    def test_list_organization_storage_budgets(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"budgets":[{"budget":{},"harbor_id":"00000000-0000-0000-0000-000000000000","harbor_slug":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","updated_by":"sample"}]}',
        )
        call(
            client.volume_backends.list_organization_storage_budgets,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-budgets"
            ],
        )

    def test_list_organization_storage_limits(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"backends":["sample"],"cells":[{"inert":false,"key":"sample","over_limit":true,"scope":"backend_product","status":"ok","unit":"sample"}],"harbors":[{"budget":{},"cells":[{"budget":-9007199254740993,"clipped":true,"effective":-9007199254740993,"key":"sample","over_limit":false,"scope":"total","status":"ok","usage":9007199254740993}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_slug":"sample"}],"organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","products":["VirtualMachine"],"unplaced_gib":9007199254740993}',
        )
        call(
            client.volume_backends.list_organization_storage_limits,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/storage-limits"
            ],
        )

    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"catalogue":"Enforced","items":[{"access_modes":["ReadWriteOnce"],"display_name":"sample","id":"sample","is_default":false,"ready":false,"volume_modes":["Filesystem"]}]}',
        )
        call(client.volume_backends.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backends"
            ],
        )
