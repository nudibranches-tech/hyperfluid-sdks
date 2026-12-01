// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateModelServingRequestSerializer,
  PatchModelServingRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("model_serving.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"config":{},"display_name":"sample","enabled":true,"model_id":"sample","model_type":"generation","name":"sample","ready_replicas":-123456789,"resources":{},"runtime":"encoder","total_replicas":-123456789}]',
  });
  await client.modelServing.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings",
  ]);
});

test("model_serving.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"config":{},"display_name":"sample","enabled":true,"model_id":"sample","model_type":"generation","name":"sample","ready_replicas":-123456789,"resources":{},"runtime":"encoder","total_replicas":-123456789}',
  });
  await client.modelServing.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateModelServingRequestSerializer.parse(
      parseJson(
        '{"display_name":"sample","model_id":"sample","model_type":"generation","runtime":"encoder"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings",
  ]);
});

test("model_serving.retrieve_gpu_availability", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"budget":-9007199254740993,"budget_remaining":9007199254740993,"entitled":false,"fleet_allocatable":123456789,"fleet_free":-2147483648,"fleet_schedulable_allocatable":2147483647,"held":-9007199254740993,"max_grantable":123456789}',
  });
  await client.modelServing.retrieveGpuAvailability(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/gpu-availability",
  ]);
});

test("model_serving.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"config":{},"display_name":"sample","enabled":true,"model_id":"sample","model_type":"generation","name":"sample","ready_replicas":-123456789,"resources":{},"runtime":"encoder","total_replicas":-123456789}',
  });
  await client.modelServing.retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6", "name");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name",
  ]);
});

test("model_serving.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.modelServing.delete("3fa85f64-5717-4562-b3fc-2c963f66afa6", "name");
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name",
  ]);
});

test("model_serving.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"config":{},"display_name":"sample","enabled":true,"model_id":"sample","model_type":"generation","name":"sample","ready_replicas":-123456789,"resources":{},"runtime":"encoder","total_replicas":-123456789}',
  });
  await client.modelServing.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    PatchModelServingRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name",
  ]);
});
