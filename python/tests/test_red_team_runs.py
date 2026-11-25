# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import StartRedTeamRunRequest

from perseid_mock import call, decode, mock


class RedTeamRunsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_revoked":false,"lineage":"ad_hoc","organization_id":"00000000-0000-0000-0000-000000000000","prior_context":"full","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requested_by_kind":"user","scope_paths":["sample"],"status":"incomplete","trigger":"manual"}]',
        )
        call(
            client.red_team.runs.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_revoked":false,"lineage":"ad_hoc","organization_id":"00000000-0000-0000-0000-000000000000","prior_context":"full","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requested_by_kind":"user","scope_paths":["sample"],"status":"incomplete","trigger":"manual"}',
        )
        call(
            client.red_team.runs.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                StartRedTeamRunRequest,
                '{"profile":"standard","repository_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_revoked":false,"lineage":"ad_hoc","organization_id":"00000000-0000-0000-0000-000000000000","prior_context":"full","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requested_by_kind":"user","scope_paths":["sample"],"status":"incomplete","trigger":"manual"}',
        )
        call(
            client.red_team.runs.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_cancel(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_revoked":false,"lineage":"ad_hoc","organization_id":"00000000-0000-0000-0000-000000000000","prior_context":"full","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requested_by_kind":"user","scope_paths":["sample"],"status":"incomplete","trigger":"manual"}',
        )
        call(
            client.red_team.runs.cancel,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel"
            ],
        )

    def test_retrieve_document(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"body":"sample","bytes":123456789,"kind":"needs_validation","run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sha256":"sample"}',
        )
        call(
            client.red_team.runs.retrieve_document,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "kind",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/documents/kind"
            ],
        )

    def test_export_findings(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"findings":[{"fingerprint":"sample","id":"00000000-0000-0000-0000-000000000000","record":{"verdict":"confirmed","conditions":[{"description":"sample","kind":"third_party_dependency"}],"confidence":{"reason":"sample","score":"high"},"description":"sample","evidence":[{"description":"sample","file":"sample","line":9007199254740993}],"execution":{"attacker_perspective":"sample","instructions":["sample"],"observed_result":"sample","payloads":["sample"]},"fingerprint":"sample","intended_behavior":"sample","remediation":{"strategy":"sample"},"root_cause":"sample","severity":{"impact":{"reason":"sample","score":"medium"},"likelihood":{"reason":"sample","score":"critical"},"overall_severity":"informational"},"title":"sample","trace":[{"description":"sample","file":"sample","kind":"entrypoint","line":-9007199254740993,"scope":"sample"}]},"run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","title":"sample","verdict":"rejected"}],"format":"sample","method":"sample","run":{"created_at":"2023-12-31T23:59:59.999-05:30","git_ref":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","lineage":"tracked","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","repository_url":"sample","status":"pending"},"version":-2147483648}',
        )
        call(
            client.red_team.runs.export_findings,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/export/findings"
            ],
        )

    def test_export_sarif(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}',
        )
        call(
            client.red_team.runs.export_sarif,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/export/sarif"
            ],
        )

    def test_list_validation_errors(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"errors":[{"pointer":"sample","rule":"invalid_enum"}],"run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","total":-2147483648}',
        )
        call(
            client.red_team.runs.list_validation_errors,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/validation-errors"
            ],
        )
