// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("get_invitation_preview.preview_invitation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"email":"alice@example.com","expires_at":"2024-03-15T10:30:45.123+02:00","inviter_name":"sample","is_accepted":true,"is_declined":false,"is_expired":true,"organization_name":"sample","organization_slug":"sample"}',
  });
  await client.getInvitationPreview.previewInvitation("token");
  assert.deepEqual(requests, ["GET /api/v1/invitations/token/preview"]);
});
