// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("revoke_invitation.revoke_invitation", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.revokeInvitation.revokeInvitation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/invitations/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
