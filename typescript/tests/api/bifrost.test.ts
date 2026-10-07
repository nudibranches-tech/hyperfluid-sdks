// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("bifrost.list_features", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"full_text_search_enabled":false,"graphql_enabled":true,"mcp_enabled":false,"openapi_enabled":true,"postgresql_enabled":false,"vector_search_enabled":true}',
  });
  await client.bifrost.listFeatures();
  assert.deepEqual(requests, ["GET /api/v1/bifrost/features"]);
});

test("bifrost.retrieve_info", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"graphql_url_template":"sample","pgwire_endpoint":"sample","rest_url":"sample"}',
  });
  await client.bifrost.retrieveInfo();
  assert.deepEqual(requests, ["GET /api/v1/bifrost/info"]);
});
