// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, VerifySignupRequestBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("verify_signup_request.verify_signup_request", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.verifySignupRequest.verifySignupRequest(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    VerifySignupRequestBodySerializer.parse(parseJson('{"code":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/signup-requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/verify",
  ]);
});
