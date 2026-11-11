// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CreateInvitationRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("create_invitation.create_organization_invitation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","email":"alice@example.com","email_status":"pending","expires_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","status":"sample"}',
  });
  await client.createInvitation.createOrganizationInvitation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateInvitationRequestSerializer.parse(parseJson('{"email":"alice@example.com"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations",
  ]);
});
