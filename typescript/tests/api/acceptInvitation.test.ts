// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, AcceptInvitationBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("accept_invitation.accept_invitation", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.acceptInvitation.acceptInvitation(
    "token",
    AcceptInvitationBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, ["POST /api/v1/invitations/token/accept"]);
});
