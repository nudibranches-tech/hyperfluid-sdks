// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("redeem_invitation.redeem_invitation", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.redeemInvitation.redeemInvitation("token");
  assert.deepEqual(requests, ["POST /api/v1/invitations/token/redeem"]);
});
