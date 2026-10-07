// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CreateSignupRequestBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("create_signup_request.create_signup_request", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"id":"00000000-0000-0000-0000-000000000000"}',
  });
  await client.createSignupRequest.createSignupRequest(
    CreateSignupRequestBodySerializer.parse(
      parseJson(
        '{"email":"alice@example.com","intended_use":"production","requested_size":"s","requester_kind":"company","use_case":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, ["POST /api/v1/signup-requests"]);
});
