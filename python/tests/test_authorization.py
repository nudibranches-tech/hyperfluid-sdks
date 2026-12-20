# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    AccessCheckRequestBody,
    CreateGroupRequestBody,
    UpdateGroupRequestBody,
    CreateGrantRequestBody,
    AddGroupMemberRequestBody,
    CreateOrganizationPolicyRequestBody,
    CreateRoleRequestBody,
    UpdateRoleRequestBody,
    SetRolePermissionsRequestBody,
)

from perseid_mock import call, decode, mock


class AuthorizationTest(unittest.TestCase):
    def test_check_access(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"action":"ontology:delete","allowed":true,"resource_id":"sample"}]',
        )
        call(
            client.authorization.check_access,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                AccessCheckRequestBody,
                '{"checks":[{"action":"managed_postgresql_backup:delete"}]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/check"
            ],
        )

    def test_delete_organization_grant(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.delete_organization_grant,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_organization_groups(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}]',
        )
        call(
            client.authorization.list_organization_groups,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups"],
        )

    def test_create_organization_group(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}',
        )
        call(
            client.authorization.create_organization_group,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateGroupRequestBody, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            ["POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups"],
        )

    def test_retrieve_organization_group(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}',
        )
        call(
            client.authorization.retrieve_organization_group,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_organization_group(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}',
        )
        call(
            client.authorization.update_organization_group,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateGroupRequestBody, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_organization_group(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.delete_organization_group,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_organization_group_grants(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}]',
        )
        call(
            client.authorization.list_organization_group_grants,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"
            ],
        )

    def test_create_organization_group_grant(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}',
        )
        call(
            client.authorization.create_organization_group_grant,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateGrantRequestBody,
                '{"permission_id":"00000000-0000-0000-0000-000000000000"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"
            ],
        )

    def test_list_organization_group_members(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"principal_id":"00000000-0000-0000-0000-000000000000","principal_name":"sample","principal_type":"sample"}]',
        )
        call(
            client.authorization.list_organization_group_members,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members"
            ],
        )

    def test_create_organization_group_member(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.create_organization_group_member,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                AddGroupMemberRequestBody,
                '{"principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members"
            ],
        )

    def test_delete_organization_group_member(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.delete_organization_group_member,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "principal_type",
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_organization_group_role(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.update_organization_group_role,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_organization_group_role(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.delete_organization_group_role,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_organization_organization_policies(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"action":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requirements":[{"kind":"principal_attribute_equals","key":"sample","value":"sample"}],"resource_id":"sample","resource_type":"sample"}]',
        )
        call(
            client.authorization.list_organization_organization_policies,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies"
            ],
        )

    def test_create_organization_organization_policy(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"action":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requirements":[{"kind":"principal_attribute_equals","key":"sample","value":"sample"}],"resource_id":"sample","resource_type":"sample"}',
        )
        call(
            client.authorization.create_organization_organization_policy,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateOrganizationPolicyRequestBody,
                '{"action":"sample","resource_id":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies"
            ],
        )

    def test_delete_organization_organization_policy(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.delete_organization_organization_policy,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_organization_principal_groups(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}]',
        )
        call(
            client.authorization.list_organization_principal_groups,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "principal_type",
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/principals/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups"
            ],
        )

    def test_list_organization_principal_resolved_access(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"conditional":false,"effect":"sample","permission_key":"sample"}]',
        )
        call(
            client.authorization.list_organization_principal_resolved_access,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "principal_type",
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/principals/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6/resolved-access"
            ],
        )

    def test_preview_role_change(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"becomes_sensitive":false,"holders":{"groups":-123456789,"service_accounts":-123456789,"users":-123456789,"via_requests":123456789},"lose_elsewhere_held":-2147483648,"needs_request":true,"open_requests_reclassified":-2147483648}',
        )
        call(
            client.authorization.preview_role_change,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/change-preview"
            ],
        )

    def test_list_organization_service_account_grants(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}]',
        )
        call(
            client.authorization.list_organization_service_account_grants,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"
            ],
        )

    def test_create_organization_service_account_grant(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}',
        )
        call(
            client.authorization.create_organization_service_account_grant,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateGrantRequestBody,
                '{"permission_id":"00000000-0000-0000-0000-000000000000"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"
            ],
        )

    def test_update_organization_service_account_role(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.update_organization_service_account_role,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_organization_service_account_role(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.delete_organization_service_account_role,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_organization_user_grants(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}]',
        )
        call(
            client.authorization.list_organization_user_grants,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"
            ],
        )

    def test_create_organization_user_grant(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}',
        )
        call(
            client.authorization.create_organization_user_grant,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateGrantRequestBody,
                '{"permission_id":"00000000-0000-0000-0000-000000000000"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"
            ],
        )

    def test_list_organization_user_role_bindings(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"role_id":"00000000-0000-0000-0000-000000000000","role_is_system":true,"role_name":"sample","scope":{"type":"organization"},"source":"sample"}]',
        )
        call(
            client.authorization.list_organization_user_role_bindings,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/role-bindings"
            ],
        )

    def test_list_organization_user_roles(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}]',
        )
        call(
            client.authorization.list_organization_user_roles,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles"
            ],
        )

    def test_update_organization_user_role(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.update_organization_user_role,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_organization_user_role(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.delete_organization_user_role,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_permissions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"action":"sample","id":"00000000-0000-0000-0000-000000000000","key":"sample","resource_type":"sample"}]',
        )
        call(client.authorization.list_permissions)
        self.assertEqual(requests, ["GET /api/v1/permissions"])

    def test_list_resource_families(self) -> None:
        client, requests = mock(200, "application/json", '[{"family":"sample"}]')
        call(client.authorization.list_resource_families)
        self.assertEqual(requests, ["GET /api/v1/resource-families"])

    def test_create_role(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.authorization.create_role,
            body=decode(
                CreateRoleRequestBody,
                '{"name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}',
            ),
        )
        self.assertEqual(requests, ["POST /api/v1/roles"])

    def test_retrieve_role(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.authorization.retrieve_role,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests, ["GET /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
        )

    def test_update_role(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.authorization.update_role,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateRoleRequestBody, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests, ["PUT /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
        )

    def test_delete_role(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.delete_role,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests, ["DELETE /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]
        )

    def test_list_role_permissions(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"action":"sample","id":"00000000-0000-0000-0000-000000000000","key":"sample","resource_type":"sample"}]',
        )
        call(
            client.authorization.list_role_permissions,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions"],
        )

    def test_update_role_permissions(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.update_role_permissions,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                SetRolePermissionsRequestBody,
                '{"permission_ids":["00000000-0000-0000-0000-000000000000"]}',
            ),
        )
        self.assertEqual(
            requests,
            ["PUT /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions"],
        )

    def test_update_role_permission(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.update_role_permission,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_role_permission(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.authorization.delete_role_permission,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
