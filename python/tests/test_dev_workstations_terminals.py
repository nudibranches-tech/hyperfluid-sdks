# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import RenameTerminalRequest

from perseid_mock import call, decode, mock


class DevWorkstationsTerminalsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(200, "application/json", '["sample"]')
        call(
            client.dev_workstations.terminals.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations.terminals.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(200, "application/json", '["sample"]')
        call(
            client.dev_workstations.terminals.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            body=decode(RenameTerminalRequest, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name"
            ],
        )
