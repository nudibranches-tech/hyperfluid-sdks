// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("get_invitation_access.retrieve_organization_invitation_access", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"assignments":[{"by_platform":false,"from_legacy":true,"role_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","role_name":"sample","scope":{"environments":[{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","slug":"sample"}],"type":"organization"}}],"groups":[{"by_platform":false,"id":"00000000-0000-0000-0000-000000000000","name":"sample"}],"mode":"legacy"}',
  });
  await client.getInvitationAccess.retrieveOrganizationInvitationAccess(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access",
  ]);
});
