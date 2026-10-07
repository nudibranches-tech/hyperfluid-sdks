// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("decline_invitation.decline_invitation", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.declineInvitation.declineInvitation("token");
  assert.deepEqual(requests, ["POST /api/v1/invitations/token/decline"]);
});
