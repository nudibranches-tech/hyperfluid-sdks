# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    UpdateDataDockSecuritySettingsBody,
    UpdateOrgSecuritySettingsBody,
)

from perseid_mock import call, decode, mock


class SecuritySettingsTest(unittest.TestCase):
    def test_get_data_dock_security_settings_handler(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"column_label_matching":false,"contextual_restrictions_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"00000000-0000-0000-0000-000000000000","read_only_mode":false,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":true,"table_label_matching":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.security.settings.get_data_dock_security_settings_handler,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"
            ],
        )

    def test_update_data_dock_security_settings_handler(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"column_label_matching":false,"contextual_restrictions_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"00000000-0000-0000-0000-000000000000","read_only_mode":false,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":true,"table_label_matching":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.security.settings.update_data_dock_security_settings_handler,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateDataDockSecuritySettingsBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"
            ],
        )

    def test_get_org_security_settings_handler(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","office_hours_enabled":true,"organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00","zero_trust_mode":false}',
        )
        call(
            client.security.settings.get_org_security_settings_handler,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"],
        )

    def test_update_org_security_settings_handler(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","office_hours_enabled":true,"organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00","zero_trust_mode":false}',
        )
        call(
            client.security.settings.update_org_security_settings_handler,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateOrgSecuritySettingsBody, "{}"),
        )
        self.assertEqual(
            requests,
            ["PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"],
        )
