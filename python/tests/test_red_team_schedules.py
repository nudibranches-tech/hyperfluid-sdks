# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateRedTeamScheduleRequest, UpdateRedTeamScheduleRequest

from perseid_mock import call, decode, mock


class RedTeamSchedulesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2024-03-15T10:30:45.123+02:00","cron":"sample","enabled":true,"harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owned_by":"00000000-0000-0000-0000-000000000000","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","scope_paths":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.red_team.schedules.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/schedules"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","cron":"sample","enabled":true,"harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owned_by":"00000000-0000-0000-0000-000000000000","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","scope_paths":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.red_team.schedules.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateRedTeamScheduleRequest,
                '{"cron":"sample","profile":"standard","repository_id":"00000000-0000-0000-0000-000000000000"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/schedules"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","cron":"sample","enabled":true,"harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","owned_by":"00000000-0000-0000-0000-000000000000","profile":"quick","repository_id":"00000000-0000-0000-0000-000000000000","scope_paths":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.red_team.schedules.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                UpdateRedTeamScheduleRequest,
                '{"cron":"sample","enabled":false,"profile":"quick"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/schedules/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.red_team.schedules.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/red-team/schedules/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
