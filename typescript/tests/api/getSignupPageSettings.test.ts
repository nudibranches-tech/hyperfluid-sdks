// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("get_signup_page_settings.list_signup_page_settings", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"background_intensity":-2147483648,"intended_use_mode":"optional","intended_use_options":[{"key":"sample","label":"sample"}],"partner_logo_urls":["sample"],"requester_kind_mode":"required","requester_kind_options":[{"asks_org_name":true,"key":"sample","label":"sample"}],"size_options":[{"description":"sample","key":"sample","title":"sample"}],"use_case_mode":"hidden"}',
  });
  await client.getSignupPageSettings.listSignupPageSettings();
  assert.deepEqual(requests, ["GET /api/v1/signup-page-settings"]);
});
