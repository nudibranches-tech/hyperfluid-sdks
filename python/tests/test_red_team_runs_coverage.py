# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class RedTeamRunsCoverageTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"coverage_id":"sample","status":"covered","unit":{"attack_class":"sample","attempts":[{"agent_id":"sample","local_checks":[{"agent_id":"sample","invariant":"sample","method":"source","result":"sample","reviewed_paths":["sample"]}],"reassignment_reason":"sample","result_fingerprints":["sample"],"reviewed_paths":["sample"],"status":"blocked","unresolved":["sample"],"wave":-123456789}],"boundary":"sample","canonical_refs":{"attack_class":"sample","boundary":"sample","subsystem":"sample","surface":"sample"},"coverage_id":"sample","excluded_blocks":[{"block":"sample","reason":"sample"}],"local_checks":[{"agent_id":"sample","invariant":"sample","method":"local","result":"sample","reviewed_paths":["sample"]}],"prior_status":"prior_needs_validation","result_fingerprints":["sample"],"reviewed_paths":["sample"],"selected_companion_blocks":["sample"],"starting_paths":["sample"],"status":"candidate","subsystem":"sample","surface":"sample","unresolved":["sample"],"wave":-2147483648}}]',
        )
        call(
            client.red_team.runs.coverage.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/coverage"
            ],
        )

    def test_retrieve_summary(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"coverage":{"blocked":-123456789,"candidate":-2147483648,"covered":2147483647,"deferred":2147483647,"in_progress":-2147483648,"not_applicable":123456789,"out_of_scope":2147483647,"planned":-123456789},"run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
        )
        call(
            client.red_team.runs.coverage.retrieve_summary,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/coverage/summary"
            ],
        )
