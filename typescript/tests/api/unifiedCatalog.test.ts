// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("unified_catalog.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"by_catalog":{"alpha":["sample"]},"by_data_dock":{"alpha":["sample"]},"by_schema":{"alpha":["sample"]},"data_dock_counts":{"alpha":123456789},"last_updated":"2023-12-31T23:59:59.999-05:30","search_index":{"alpha":["sample"]},"tables":{"alpha":{"catalog_name":"sample","column_count":2147483647,"columns":[{"data_type":"sample","name":"sample"}],"data_dock_host":"sample","data_dock_id":"sample","data_dock_name":"sample","data_dock_port":-123456789,"data_dock_type":"sample","id":"sample","schema_name":"sample","status":"sample","table_name":"sample"}},"total_count":123456789}',
  });
  await client.unifiedCatalog.retrieve();
  assert.deepEqual(requests, ["GET /api/v1/unified-catalog"]);
});
