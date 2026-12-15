# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import InstructRequest, ChooseRequest

from perseid_mock import call, decode, mock


class YggdrasilChangesInstructionsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"at":"2024-03-15T10:30:45.123+02:00","choices":[{"approvals":[{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}],"label":"sample","later":true,"needs":[{"kind":"secret"}],"verdict":["sample"]}],"dropped":2147483647,"kept":["sample"],"pending":true,"proposed":[{"capability":"sample","kind":"sample","op":"sample"}],"state":"failed"}]',
        )
        call(
            client.yggdrasil.changes.instructions.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"at":"2024-03-15T10:30:45.123+02:00","by":"00000000-0000-0000-0000-000000000000","change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","choices":[{"approvals":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":2147483647}],"label":"sample","later":true,"needs":[{"kind":"secret"}],"verdict":["sample"]}],"edits":-123456789,"id":"00000000-0000-0000-0000-000000000000","state":"needs_choice","task_keys":["sample"],"text":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.yggdrasil.changes.instructions.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(InstructRequest, '{"text":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions"
            ],
        )

    def test_choose(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"at":"2024-03-15T10:30:45.123+02:00","by":"00000000-0000-0000-0000-000000000000","change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","choices":[{"approvals":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":2147483647}],"label":"sample","later":true,"needs":[{"kind":"secret"}],"verdict":["sample"]}],"edits":-123456789,"id":"00000000-0000-0000-0000-000000000000","state":"needs_choice","task_keys":["sample"],"text":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.yggdrasil.changes.instructions.choose,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(ChooseRequest, '{"choice":-2147483648}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions/3fa85f64-5717-4562-b3fc-2c963f66afa6/choose"
            ],
        )
