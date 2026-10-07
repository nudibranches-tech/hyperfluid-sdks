// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("console_config.retrieve_config", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"app_version":"sample","bifrost_api_url":"sample","bifrost_sql_endpoint":"sample","ceph_zones":[{"id":"sample","name":"sample"}],"console_base_domain":"sample","console_public_url":"sample","console_service_account_client_id":"sample","feature_flags":["sapience_resources_enabled"],"llm_gateway_public_url":"sample","managed_mail":{"enabled":true},"oidc_base_url":"sample","oidc_expected_audiences":["sample"],"sapience_api_url":"sample"}',
  });
  await client.consoleConfig.retrieveConfig();
  assert.deepEqual(requests, ["GET /api/v1/config"]);
});
