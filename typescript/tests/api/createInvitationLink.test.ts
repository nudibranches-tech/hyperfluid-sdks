// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("create_invitation_link.create_invitation_link", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"expires_at":"2023-12-31T23:59:59.999-05:30","invite_url":"sample"}',
  });
  await client.createInvitationLink.createInvitationLink(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations/3fa85f64-5717-4562-b3fc-2c963f66afa6/link",
  ]);
});
