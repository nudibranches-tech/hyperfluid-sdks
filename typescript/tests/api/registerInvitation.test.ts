// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, RegisterInvitationRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("register_invitation.register_invitation", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.registerInvitation.registerInvitation(
    "token",
    RegisterInvitationRequestSerializer.parse(
      parseJson('{"first_name":"sample","last_name":"sample","password":"sample"}')
    )
  );
  assert.deepEqual(requests, ["POST /api/v1/invitations/token/register"]);
});
