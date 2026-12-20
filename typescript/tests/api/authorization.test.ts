// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  AccessCheckRequestBodySerializer,
  CreateGroupRequestBodySerializer,
  UpdateGroupRequestBodySerializer,
  CreateGrantRequestBodySerializer,
  AddGroupMemberRequestBodySerializer,
  CreateOrganizationPolicyRequestBodySerializer,
  CreateRoleRequestBodySerializer,
  UpdateRoleRequestBodySerializer,
  SetRolePermissionsRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("authorization.check_access", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"action":"ontology:delete","allowed":true,"resource_id":"sample"}]',
  });
  await client.authorization.checkAccess(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AccessCheckRequestBodySerializer.parse(
      parseJson('{"checks":[{"action":"managed_postgresql_backup:delete"}]}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/check",
  ]);
});

test("authorization.delete_organization_grant", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.deleteOrganizationGrant(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.list_organization_groups", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}]',
  });
  await client.authorization.listOrganizationGroups(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups",
  ]);
});

test("authorization.create_organization_group", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}',
  });
  await client.authorization.createOrganizationGroup(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateGroupRequestBodySerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups",
  ]);
});

test("authorization.retrieve_organization_group", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}',
  });
  await client.authorization.retrieveOrganizationGroup(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.update_organization_group", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}',
  });
  await client.authorization.updateOrganizationGroup(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateGroupRequestBodySerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.delete_organization_group", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.deleteOrganizationGroup(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.list_organization_group_grants", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}]',
  });
  await client.authorization.listOrganizationGroupGrants(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants",
  ]);
});

test("authorization.create_organization_group_grant", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}',
  });
  await client.authorization.createOrganizationGroupGrant(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateGrantRequestBodySerializer.parse(
      parseJson('{"permission_id":"00000000-0000-0000-0000-000000000000"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants",
  ]);
});

test("authorization.list_organization_group_members", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"principal_id":"00000000-0000-0000-0000-000000000000","principal_name":"sample","principal_type":"sample"}]',
  });
  await client.authorization.listOrganizationGroupMembers(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members",
  ]);
});

test("authorization.create_organization_group_member", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.createOrganizationGroupMember(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AddGroupMemberRequestBodySerializer.parse(
      parseJson(
        '{"principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members",
  ]);
});

test("authorization.delete_organization_group_member", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.deleteOrganizationGroupMember(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "principal_type",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.update_organization_group_role", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.updateOrganizationGroupRole(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.delete_organization_group_role", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.deleteOrganizationGroupRole(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.list_organization_organization_policies", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"action":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requirements":[{"kind":"principal_attribute_equals","key":"sample","value":"sample"}],"resource_id":"sample","resource_type":"sample"}]',
  });
  await client.authorization.listOrganizationOrganizationPolicies(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies",
  ]);
});

test("authorization.create_organization_organization_policy", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"action":"sample","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","requirements":[{"kind":"principal_attribute_equals","key":"sample","value":"sample"}],"resource_id":"sample","resource_type":"sample"}',
  });
  await client.authorization.createOrganizationOrganizationPolicy(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateOrganizationPolicyRequestBodySerializer.parse(
      parseJson('{"action":"sample","resource_id":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies",
  ]);
});

test("authorization.delete_organization_organization_policy", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.deleteOrganizationOrganizationPolicy(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.list_organization_principal_groups", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","member_count":-9007199254740993,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000"}]',
  });
  await client.authorization.listOrganizationPrincipalGroups(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "principal_type",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/principals/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups",
  ]);
});

test("authorization.list_organization_principal_resolved_access", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"conditional":false,"effect":"sample","permission_key":"sample"}]',
  });
  await client.authorization.listOrganizationPrincipalResolvedAccess(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "principal_type",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/principals/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6/resolved-access",
  ]);
});

test("authorization.preview_role_change", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"becomes_sensitive":false,"holders":{"groups":-123456789,"service_accounts":-123456789,"users":-123456789,"via_requests":123456789},"lose_elsewhere_held":-2147483648,"needs_request":true,"open_requests_reclassified":-2147483648}',
  });
  await client.authorization.previewRoleChange(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/change-preview",
  ]);
});

test("authorization.list_organization_service_account_grants", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}]',
  });
  await client.authorization.listOrganizationServiceAccountGrants(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants",
  ]);
});

test("authorization.create_organization_service_account_grant", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}',
  });
  await client.authorization.createOrganizationServiceAccountGrant(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateGrantRequestBodySerializer.parse(
      parseJson('{"permission_id":"00000000-0000-0000-0000-000000000000"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants",
  ]);
});

test("authorization.update_organization_service_account_role", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.updateOrganizationServiceAccountRole(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.delete_organization_service_account_role", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.deleteOrganizationServiceAccountRole(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.list_organization_user_grants", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}]',
  });
  await client.authorization.listOrganizationUserGrants(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants",
  ]);
});

test("authorization.create_organization_user_grant", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","effect":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","principal_id":"00000000-0000-0000-0000-000000000000","principal_type":"sample"}',
  });
  await client.authorization.createOrganizationUserGrant(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateGrantRequestBodySerializer.parse(
      parseJson('{"permission_id":"00000000-0000-0000-0000-000000000000"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants",
  ]);
});

test("authorization.list_organization_user_role_bindings", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"role_id":"00000000-0000-0000-0000-000000000000","role_is_system":true,"role_name":"sample","scope":{"type":"organization"},"source":"sample"}]',
  });
  await client.authorization.listOrganizationUserRoleBindings(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/role-bindings",
  ]);
});

test("authorization.list_organization_user_roles", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}]',
  });
  await client.authorization.listOrganizationUserRoles(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles",
  ]);
});

test("authorization.update_organization_user_role", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.updateOrganizationUserRole(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.delete_organization_user_role", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.deleteOrganizationUserRole(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.list_permissions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"action":"sample","id":"00000000-0000-0000-0000-000000000000","key":"sample","resource_type":"sample"}]',
  });
  await client.authorization.listPermissions();
  assert.deepEqual(requests, ["GET /api/v1/permissions"]);
});

test("authorization.list_resource_families", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"family":"sample"}]',
  });
  await client.authorization.listResourceFamilies();
  assert.deepEqual(requests, ["GET /api/v1/resource-families"]);
});

test("authorization.create_role", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.authorization.createRole(
    CreateRoleRequestBodySerializer.parse(
      parseJson(
        '{"name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}'
      )
    )
  );
  assert.deepEqual(requests, ["POST /api/v1/roles"]);
});

test("authorization.retrieve_role", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.authorization.retrieveRole("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, ["GET /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
});

test("authorization.update_role", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","is_system":false,"name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.authorization.updateRole(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateRoleRequestBodySerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, ["PUT /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"]);
});

test("authorization.delete_role", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.deleteRole("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.list_role_permissions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"action":"sample","id":"00000000-0000-0000-0000-000000000000","key":"sample","resource_type":"sample"}]',
  });
  await client.authorization.listRolePermissions("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions",
  ]);
});

test("authorization.update_role_permissions", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.updateRolePermissions(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetRolePermissionsRequestBodySerializer.parse(
      parseJson('{"permission_ids":["00000000-0000-0000-0000-000000000000"]}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions",
  ]);
});

test("authorization.update_role_permission", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.updateRolePermission(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("authorization.delete_role_permission", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.authorization.deleteRolePermission(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
