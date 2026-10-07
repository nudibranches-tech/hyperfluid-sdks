# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateDashboardRequest,
    CopilotGenerateRequest,
    UpdateDashboardRequest,
    DuplicateDashboardRequest,
    TransferDashboardRequest,
)

from perseid_mock import call, decode, mock


class DashboardsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","status":"draft","updated_at":"2023-12-31T23:59:59.999-05:30","widget_count":9007199254740993}]',
        )
        call(client.dashboards.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            ["GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards"],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
        )
        call(
            client.dashboards.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateDashboardRequest, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            ["POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards"],
        )

    def test_copilot(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"model":"sample","widgets":[{"chart":{"chart_type":"table"},"data_dock_id":"00000000-0000-0000-0000-000000000000","sql":"sample","title":"sample"}]}',
        )
        call(
            client.dashboards.copilot,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CopilotGenerateRequest,
                '{"data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/copilot"
            ],
        )

    def test_list_trash(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","status":"draft","updated_at":"2023-12-31T23:59:59.999-05:30","widget_count":9007199254740993}]',
        )
        call(client.dashboards.list_trash, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/trash"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
        )
        call(
            client.dashboards.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
        )
        call(
            client.dashboards.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateDashboardRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dashboards.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_duplicate(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
        )
        call(
            client.dashboards.duplicate,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(DuplicateDashboardRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/duplicate"
            ],
        )

    def test_check_health(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"ok":true,"title":"sample","widget_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}]',
        )
        call(
            client.dashboards.check_health,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/health"
            ],
        )

    def test_restore(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
        )
        call(
            client.dashboards.restore,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/restore"
            ],
        )

    def test_transfer(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
        )
        call(
            client.dashboards.transfer,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                TransferDashboardRequest,
                '{"new_owner_id":"00000000-0000-0000-0000-000000000000"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/transfer"
            ],
        )

    def test_list_versions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","version_no":123456789,"widget_count":-9007199254740993}]',
        )
        call(
            client.dashboards.list_versions,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/versions"
            ],
        )

    def test_restore_version(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","spec_version":2147483647,"status":"published","updated_at":"2024-03-15T10:30:45.123+02:00","widgets":[{"chart":{"chart_type":"table"},"id":"00000000-0000-0000-0000-000000000000","layout":{"h":-123456789,"w":123456789,"x":-2147483648,"y":2147483647},"title":"sample"}]}',
        )
        call(
            client.dashboards.restore_version,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            1,
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/versions/1/restore"
            ],
        )
