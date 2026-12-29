// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  EnrollIdentityLoginRequestSerializer,
  IssueTemporaryPasswordRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("managed_postgresql_identity_login.retrieve_organization_managed_postgresql_identity_login", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allowed_by_rule":false,"available":true,"database":"sample","enabled":true,"endpoints":[{"host":"sample","kind":"internal","port":123456789,"tls_server_name":"sample"}],"oauth_client_id":"sample","oauth_issuer":"sample","oauth_scope":"sample","preparing":true,"revocation_stale":false,"role_state":"ready","temporary_password":{"available":false,"max_minutes":2147483647,"state":"pending"}}',
  });
  await client.managedPostgresqlIdentityLogin.retrieveOrganizationManagedPostgresqlIdentityLogin(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login",
  ]);
});

test("managed_postgresql_identity_login.update_organization_managed_postgresql_identity_login_enrollment", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allowed_by_rule":false,"available":true,"database":"sample","enabled":true,"endpoints":[{"host":"sample","kind":"internal","port":123456789,"tls_server_name":"sample"}],"oauth_client_id":"sample","oauth_issuer":"sample","oauth_scope":"sample","preparing":true,"revocation_stale":false,"role_state":"ready","temporary_password":{"available":false,"max_minutes":2147483647,"state":"pending"}}',
  });
  await client.managedPostgresqlIdentityLogin.updateOrganizationManagedPostgresqlIdentityLoginEnrollment(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    EnrollIdentityLoginRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/enrollment",
  ]);
});

test("managed_postgresql_identity_login.delete_organization_managed_postgresql_identity_login_enrollment", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.managedPostgresqlIdentityLogin.deleteOrganizationManagedPostgresqlIdentityLoginEnrollment(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/enrollment",
  ]);
});

test("managed_postgresql_identity_login.update_organization_managed_postgresql_identity_login_password", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allowed_by_rule":false,"available":true,"database":"sample","enabled":true,"endpoints":[{"host":"sample","kind":"internal","port":123456789,"tls_server_name":"sample"}],"oauth_client_id":"sample","oauth_issuer":"sample","oauth_scope":"sample","preparing":true,"revocation_stale":false,"role_state":"ready","temporary_password":{"available":false,"max_minutes":2147483647,"state":"pending"}}',
  });
  await client.managedPostgresqlIdentityLogin.updateOrganizationManagedPostgresqlIdentityLoginPassword(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    IssueTemporaryPasswordRequestSerializer.parse(
      parseJson(
        '{"password_id":"00000000-0000-0000-0000-000000000000","scram_verifier":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/password",
  ]);
});

test("managed_postgresql_identity_login.revoke_managed_postgresql_temporary_password", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.managedPostgresqlIdentityLogin.revokeManagedPostgresqlTemporaryPassword(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-login/password",
  ]);
});
