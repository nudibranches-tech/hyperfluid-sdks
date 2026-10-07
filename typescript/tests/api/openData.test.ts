// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CreateConnectorIngestRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("open_data.retrieve_catalog", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"datasets":[{"columns":[{"description":"sample","name":"sample","trino_type":"sample"}],"csv_delimiter":"sample","description":"sample","estimated_size_mb":2147483647,"id":"sample","license":"sample","name":"sample","provider":"sample","update_frequency":"sample","url":"sample"}]}',
  });
  await client.openData.retrieveCatalog();
  assert.deepEqual(requests, ["GET /api/v1/open-data/catalog"]);
});

test("open_data.list_connectors", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"connectors":[{"category":"sample","description":"sample","params_schema":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"region":"sample","slug":"sample","title":"sample"}]}',
  });
  await client.openData.listConnectors();
  assert.deepEqual(requests, ["GET /api/v1/opendata/connectors"]);
});

test("open_data.create_ingestion", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","org_id":"00000000-0000-0000-0000-000000000000","status":true,"suspended":false,"type":"sample"}',
  });
  await client.openData.createIngestion(
    CreateConnectorIngestRequestSerializer.parse(
      parseJson(
        '{"connector_slug":"sample","data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","params":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"pipeline":{"harbor_id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","organization_slug":"sample"},"schema_name":"sample","table_name":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, ["POST /api/v1/opendata/ingestions"]);
});
