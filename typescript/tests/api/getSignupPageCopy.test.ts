// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("get_signup_page_copy.retrieve_signup_page_copy", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bundles":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"locale":"sample"}',
  });
  await client.getSignupPageCopy.retrieveSignupPageCopy("locale");
  assert.deepEqual(requests, ["GET /api/v1/signup-page-copy/locale"]);
});
