# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    UpdateContextProviderBody,
    UpdateContextualRestrictionBody,
    UpdateDataDockSecuritySettingsBody,
    CreateContextProviderBody,
    CreateContextualRestrictionBody,
    UpdateOrgSecuritySettingsBody,
)

from perseid_mock import call, decode, mock


class SecurityTest(unittest.TestCase):
    def test_retrieve_context_provider(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","provider_type":"sample","sync_interval_seconds":-123456789,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.security.retrieve_context_provider,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_update_context_provider(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","provider_type":"sample","sync_interval_seconds":-123456789,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.security.update_context_provider,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateContextProviderBody, "{}"),
        )
        self.assertEqual(
            requests,
            ["PUT /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_delete_context_provider(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.security.delete_context_provider,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["DELETE /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_sync_context_provider(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.security.sync_context_provider,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/context-providers/3fa85f64-5717-4562-b3fc-2c963f66afa6/sync"
            ],
        )

    def test_retrieve_contextual_restriction(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":-2147483648,"updated_at":"2024-03-15T10:30:45.123+02:00","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
        )
        call(
            client.security.retrieve_contextual_restriction,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_contextual_restriction(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":-2147483648,"updated_at":"2024-03-15T10:30:45.123+02:00","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
        )
        call(
            client.security.update_contextual_restriction,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateContextualRestrictionBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_contextual_restriction(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.security.delete_contextual_restriction,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/contextual-restrictions/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_get_data_dock_security_settings_handler(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"column_label_matching":false,"contextual_restrictions_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","read_only_mode":true,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":false,"table_label_matching":true,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.security.get_data_dock_security_settings_handler,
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
            '{"column_label_matching":false,"contextual_restrictions_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","read_only_mode":true,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":false,"table_label_matching":true,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.security.update_data_dock_security_settings_handler,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateDataDockSecuritySettingsBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"
            ],
        )

    def test_list_org_context_providers(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"providers":[{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","provider_type":"sample","sync_interval_seconds":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
        )
        call(
            client.security.list_org_context_providers,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/context-providers"],
        )

    def test_create_org_context_provider(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","provider_type":"sample","sync_interval_seconds":-123456789,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.security.create_org_context_provider,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateContextProviderBody,
                '{"config":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"name":"sample","provider_type":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/context-providers"
            ],
        )

    def test_list_org_contextual_restrictions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"restrictions":[{"created_at":"2023-12-31T23:59:59.999-05:30","data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","priority":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}]}',
        )
        call(
            client.security.list_org_contextual_restrictions,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/contextual-restrictions"
            ],
        )

    def test_create_org_contextual_restriction(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"enabled":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","priority":-2147483648,"updated_at":"2024-03-15T10:30:45.123+02:00","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
        )
        call(
            client.security.create_org_contextual_restriction,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateContextualRestrictionBody,
                '{"data_selector":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"name":"sample","user_requirement":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/contextual-restrictions"
            ],
        )

    def test_retrieve_effective(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"column_label_matching":false,"contextual_restrictions_enabled":true,"office_hours_enabled":false,"read_only_mode":true,"rls_enabled_catalogs":["sample"],"rls_enabled_schemas":["sample"],"rls_enabled_tables":["sample"],"rls_label_column":"sample","sensitivity_enforcement":false,"table_label_matching":true,"zero_trust_mode":false}',
        )
        call(
            client.security.retrieve_effective,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/effective"
            ],
        )

    def test_get_org_security_settings_handler(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","office_hours_enabled":true,"organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00","zero_trust_mode":false}',
        )
        call(
            client.security.get_org_security_settings_handler,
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
            client.security.update_org_security_settings_handler,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateOrgSecuritySettingsBody, "{}"),
        )
        self.assertEqual(
            requests,
            ["PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/security/settings"],
        )

    def test_retrieve_org_user_context(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"attribute_sources":{"alpha":"sample"},"attributes":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"user_id":"sample"}',
        )
        call(
            client.security.retrieve_org_user_context,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "user_id",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/user_id/context"
            ],
        )
