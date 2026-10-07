# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class DevWorkstationsPreviewPortsTest(unittest.TestCase):
    def test_list_dev_workstation_ports(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"ports":[{"declared":false,"detected":false,"port":2147483647}],"skipped":[{"port":-123456789,"reason":"sample"}]}',
        )
        call(
            client.dev_workstations_preview_ports.list_dev_workstation_ports,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ports"],
        )
