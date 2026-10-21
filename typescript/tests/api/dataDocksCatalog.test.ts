// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("data_docks.catalog.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"catalogs":[{"catalog_name":"sample","schemas":[{"schema_name":"sample","tables":[{"catalog_name":"sample","columns":[{"data_type":"Timestamp","name":"sample"}],"schema_name":"sample","table_name":"sample"}]}]}]}',
  });
  await client.dataDocks.catalog.retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalog",
  ]);
});

test("data_docks.catalog.refresh", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.dataDocks.catalog.refresh("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalog/refresh",
  ]);
});
