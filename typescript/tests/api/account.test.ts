// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, UpdateAccountProfileSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("account.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"identity_providers":[{"alias":"sample","display_name":"sample","enforced_by_platform":true,"linked":true,"suspended_by_platform":false}],"mfa_required":true,"otp_authenticators":[{"id":"sample"}],"username":"sample"}',
  });
  await client.account.retrieve();
  assert.deepEqual(requests, ["GET /api/v1/users/me/account"]);
});

test("account.list_users_connected_apps", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"id":"hfctl","sessions":[{"current":true,"id":"sample","last_access_at":"2023-12-31T23:59:59.999-05:30","started_at":"2023-12-31T23:59:59.999-05:30"}]}]',
  });
  await client.account.listUsersConnectedApps();
  assert.deepEqual(requests, ["GET /api/v1/users/me/connected-apps"]);
});

test("account.disconnect_my_app", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.account.disconnectMyApp("app_id");
  assert.deepEqual(requests, ["DELETE /api/v1/users/me/connected-apps/app_id"]);
});

test("account.delete_user_connected_app_session", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.account.deleteUserConnectedAppSession("app_id", "session_id");
  assert.deepEqual(requests, [
    "DELETE /api/v1/users/me/connected-apps/app_id/sessions/session_id",
  ]);
});

test("account.unlink_my_identity_provider", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.account.unlinkMyIdentityProvider("alias");
  assert.deepEqual(requests, ["DELETE /api/v1/users/me/identity-providers/alias"]);
});

test("account.update_users_profile", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.account.updateUsersProfile(
    UpdateAccountProfileSerializer.parse(
      parseJson('{"first_name":"sample","last_name":"sample"}')
    )
  );
  assert.deepEqual(requests, ["PUT /api/v1/users/me/profile"]);
});

test("account.list_users_sessions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"clients":["sample"],"current":true,"id":"sample","last_access_at":"2023-12-31T23:59:59.999-05:30","started_at":"2024-03-15T10:30:45.123+02:00"}]',
  });
  await client.account.listUsersSessions();
  assert.deepEqual(requests, ["GET /api/v1/users/me/sessions"]);
});

test("account.revoke_my_other_sessions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"revoked":-9007199254740993}',
  });
  await client.account.revokeMyOtherSessions();
  assert.deepEqual(requests, ["DELETE /api/v1/users/me/sessions"]);
});

test("account.revoke_my_session", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.account.revokeMySession("session_id");
  assert.deepEqual(requests, ["DELETE /api/v1/users/me/sessions/session_id"]);
});
