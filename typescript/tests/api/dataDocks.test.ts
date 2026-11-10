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
    body: '{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","host":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","port":123456789,"refresh_interval":-2147483648,"slug":"sample","status":"Deleting"}',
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
    body: '{"connection_kind":{"type":"TrinoInternal","content":{"worker_replicas":123456789}},"description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","host":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","port":123456789,"refresh_interval":-2147483648,"slug":"sample","status":"Deleting"}',
  });
  await client.dataDocks.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateDataDockRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6",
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
