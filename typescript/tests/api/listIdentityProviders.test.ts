// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("list_identity_providers.list_invitation_identity_providers", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"alias":"sample","display_name":"sample","enforced":false}]',
  });
  await client.listIdentityProviders.listInvitationIdentityProviders("token");
  assert.deepEqual(requests, ["GET /api/v1/invitations/token/identity-providers"]);
});
