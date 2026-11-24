# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class RedTeamTest(unittest.TestCase):
    def test_get_red_team_environment_overview(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"active_runs":-2147483648,"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","open_findings":{"confirmed":123456789,"needs_validation":-2147483648,"rejected":123456789},"open_severities":{"critical":-2147483648,"high":-2147483648,"informational":2147483647,"low":123456789,"medium":-123456789},"repositories":-2147483648,"runs_this_month":2147483647}',
        )
        call(
            client.red_team.get_red_team_environment_overview,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/overview"
            ],
        )

    def test_get_red_team_organization_overview(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"environments":[{"active_runs":-123456789,"harbor_id":"00000000-0000-0000-0000-000000000000","open_findings":{"confirmed":-2147483648,"needs_validation":-123456789,"rejected":-123456789},"open_severities":{"critical":123456789,"high":-123456789,"informational":-123456789,"low":-2147483648,"medium":2147483647},"repositories":-2147483648,"runs_this_month":123456789}]}',
        )
        call(
            client.red_team.get_red_team_organization_overview,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/overview"
            ],
        )
