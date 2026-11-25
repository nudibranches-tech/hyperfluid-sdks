# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import RedTeamOwnerValidationRequest, RedTeamTriageRequest

from perseid_mock import call, decode, mock


class RedTeamFindingsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"absent_from_last_complete_run":false,"fingerprint":"sample","first_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","last_seen_run_id":"00000000-0000-0000-0000-000000000000","last_verdict":"rejected","repository_id":"00000000-0000-0000-0000-000000000000","title":"sample"}]',
        )
        call(
            client.red_team.findings.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"identity":{"absent_from_last_complete_run":false,"fingerprint":"sample","first_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","last_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_verdict":"rejected","repository_id":"00000000-0000-0000-0000-000000000000","title":"sample"},"occurrences":[{"fingerprint":"sample","id":"00000000-0000-0000-0000-000000000000","record":{"verdict":"confirmed","conditions":[{"description":"sample","kind":"user_interaction"}],"confidence":{"reason":"sample","score":"medium"},"description":"sample","evidence":[{"description":"sample","file":"sample","line":-9007199254740993}],"execution":{"attacker_perspective":"sample","instructions":["sample"],"observed_result":"sample","payloads":["sample"]},"fingerprint":"sample","intended_behavior":"sample","remediation":{"strategy":"sample"},"root_cause":"sample","severity":{"impact":{"reason":"sample","score":"informational"},"likelihood":{"reason":"sample","score":"critical"},"overall_severity":"medium"},"title":"sample","trace":[{"description":"sample","file":"sample","kind":"sink","line":-9007199254740993,"scope":"sample"}]},"run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","title":"sample","verdict":"needs_validation"}]}',
        )
        call(
            client.red_team.findings.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_events(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"actor_kind":"system","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","identity_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"verdict_change","to_state":"fixed"}]',
        )
        call(
            client.red_team.findings.list_events,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/events"
            ],
        )

    def test_update_owner_validation(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"absent_from_last_complete_run":false,"fingerprint":"sample","first_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","last_seen_run_id":"00000000-0000-0000-0000-000000000000","last_verdict":"rejected","repository_id":"00000000-0000-0000-0000-000000000000","title":"sample"}',
        )
        call(
            client.red_team.findings.update_owner_validation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(RedTeamOwnerValidationRequest, '{"validated":true}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/owner-validation"
            ],
        )

    def test_retest(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","deadline_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","key_revoked":false,"lineage":"ad_hoc","organization_id":"00000000-0000-0000-0000-000000000000","prior_context":"full","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","requested_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requested_by_kind":"user","scope_paths":["sample"],"status":"incomplete","trigger":"manual"}',
        )
        call(
            client.red_team.findings.retest,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/retest"
            ],
        )

    def test_update_triage(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"absent_from_last_complete_run":false,"fingerprint":"sample","first_seen_run_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","last_seen_run_id":"00000000-0000-0000-0000-000000000000","last_verdict":"rejected","repository_id":"00000000-0000-0000-0000-000000000000","title":"sample"}',
        )
        call(
            client.red_team.findings.update_triage,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(RedTeamTriageRequest, '{"state":"false_positive"}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/findings/3fa85f64-5717-4562-b3fc-2c963f66afa6/triage"
            ],
        )
