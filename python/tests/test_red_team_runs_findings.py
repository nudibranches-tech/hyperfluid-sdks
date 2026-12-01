# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class RedTeamRunsFindingsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"fingerprint":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","record":{"verdict":"confirmed","conditions":[{"description":"sample","kind":"system_configuration"}],"confidence":{"reason":"sample","score":"medium"},"description":"sample","evidence":[{"description":"sample","file":"sample","line":-9007199254740993}],"execution":{"attacker_perspective":"sample","instructions":["sample"],"observed_result":"sample","payloads":["sample"]},"fingerprint":"sample","intended_behavior":"sample","remediation":{"strategy":"sample"},"root_cause":"sample","severity":{"impact":{"reason":"sample","score":"critical"},"likelihood":{"reason":"sample","score":"informational"},"overall_severity":"medium"},"title":"sample","trace":[{"description":"sample","file":"sample","kind":"entrypoint","line":9007199254740993,"scope":"sample"}]},"run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","title":"sample","verdict":"rejected"}]',
        )
        call(
            client.red_team.runs.findings.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/findings"
            ],
        )

    def test_retrieve_code_handoff(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"finding_id":"00000000-0000-0000-0000-000000000000","prompt":"sample","repository_provider":"sample","repository_url":"sample","run_id":"00000000-0000-0000-0000-000000000000"}',
        )
        call(
            client.red_team.runs.findings.retrieve_code_handoff,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/code-handoff"
            ],
        )
