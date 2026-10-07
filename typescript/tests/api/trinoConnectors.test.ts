// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("trino_connectors.list_organization_trino_connectors", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"connector_kind":"sample","docs_url":"sample","family":"sample","params_schema":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"supports_managed_credentials":true}]',
  });
  await client.trinoConnectors.listOrganizationTrinoConnectors(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/trino/connectors",
  ]);
});
