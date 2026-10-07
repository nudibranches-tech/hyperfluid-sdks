// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateDataDockRequestBodySerializer,
  UpdateDataDockRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("data_docks.create_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","host":"sample","id":"00000000-0000-0000-0000-000000000000","name":"sample","port":-123456789,"refresh_interval":123456789,"slug":"sample","status":"Online"}',
  });
  await client.dataDocks.createCrd(
    CreateDataDockRequestBodySerializer.parse(
      parseJson(
        '{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","slug":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, ["POST /api/v1/data-docks/crd"]);
});

test("data_docks.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","host":"sample","id":"00000000-0000-0000-0000-000000000000","name":"sample","port":-123456789,"refresh_interval":123456789,"slug":"sample","status":"Online"}',
  });
  await client.dataDocks.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateDataDockRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("data_docks.retrieve_catalog", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"catalogs":[{"catalog_name":"sample","schemas":[{"schema_name":"sample","tables":[{"catalog_name":"sample","columns":[{"data_type":"Timestamp","name":"sample"}],"schema_name":"sample","table_name":"sample"}]}]}]}',
  });
  await client.dataDocks.retrieveCatalog("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalog",
  ]);
});

test("data_docks.refresh_catalog", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.dataDocks.refreshCatalog("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/catalog/refresh",
  ]);
});

test("data_docks.delete_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.dataDocks.deleteCrd("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("data_docks.sleep", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.dataDocks.sleep("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/sleep",
  ]);
});

test("data_docks.wake_up", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.dataDocks.wakeUp("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/wake-up",
  ]);
});
