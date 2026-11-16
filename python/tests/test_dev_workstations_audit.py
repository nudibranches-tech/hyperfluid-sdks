# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class DevWorkstationsAuditTest(unittest.TestCase):
    def test_retrieve_dev_workstation_audit(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"agent_requests_recorded":false,"file_access_recorded":true,"preview_posture":"record","recording":true,"terminal_commands_recorded":true}',
        )
        call(
            client.dev_workstations_audit.retrieve_dev_workstation_audit,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit"],
        )

    def test_list_dev_workstation_audit_transcript(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"actor":"00000000-0000-0000-0000-000000000000","event":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"id":"00000000-0000-0000-0000-000000000000","recorded_at":"2024-03-15T10:30:45.123+02:00"}]',
        )
        call(
            client.dev_workstations_audit.list_dev_workstation_audit_transcript,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit/transcript"
            ],
        )
