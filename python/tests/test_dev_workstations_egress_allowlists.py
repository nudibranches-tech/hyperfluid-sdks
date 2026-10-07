# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateOrUpdateEgressAllowlistRequest

from perseid_mock import call, decode, mock


class DevWorkstationsEgressAllowlistsTest(unittest.TestCase):
    def test_list_dev_harbor_egress_allowlists(self) -> None:
        client, requests = mock(
            200, "application/json", '[{"fqdns":["sample"],"name":"sample"}]'
        )
        call(
            client.dev_workstations_egress_allowlists.list_dev_harbor_egress_allowlists,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists"
            ],
        )

    def test_create_dev_harbor_egress_allowlist(self) -> None:
        client, requests = mock(
            200, "application/json", '{"fqdns":["sample"],"name":"sample"}'
        )
        call(
            client.dev_workstations_egress_allowlists.create_dev_harbor_egress_allowlist,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateOrUpdateEgressAllowlistRequest, '{"fqdns":["sample"]}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists"
            ],
        )

    def test_retrieve_dev_harbor_egress_allowlist(self) -> None:
        client, requests = mock(
            200, "application/json", '{"fqdns":["sample"],"name":"sample"}'
        )
        call(
            client.dev_workstations_egress_allowlists.retrieve_dev_harbor_egress_allowlist,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name"
            ],
        )

    def test_update_dev_harbor_egress_allowlist(self) -> None:
        client, requests = mock(
            200, "application/json", '{"fqdns":["sample"],"name":"sample"}'
        )
        call(
            client.dev_workstations_egress_allowlists.update_dev_harbor_egress_allowlist,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            body=decode(CreateOrUpdateEgressAllowlistRequest, '{"fqdns":["sample"]}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name"
            ],
        )

    def test_delete_dev_harbor_egress_allowlist(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_egress_allowlists.delete_dev_harbor_egress_allowlist,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/dev/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress-allowlists/name"
            ],
        )
