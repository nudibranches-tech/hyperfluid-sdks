// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateHfRabbitMqCrdRequestBodySerializer,
  PatchHfRabbitMqCrdRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("hf_rabbit_mqs.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","plugins":["mqtt"],"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}]',
  });
  await client.hfRabbitMqs.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs",
  ]);
});

test("hf_rabbit_mqs.create_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","plugins":["mqtt"],"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.hfRabbitMqs.createCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateHfRabbitMqCrdRequestBodySerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs/crd",
  ]);
});

test("hf_rabbit_mqs.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","plugins":["mqtt"],"slug":"sample","tags":["sample"],"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.hfRabbitMqs.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("hf_rabbit_mqs.retrieve_crd", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"plugins":["stream"]}',
  });
  await client.hfRabbitMqs.retrieveCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("hf_rabbit_mqs.delete_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.hfRabbitMqs.deleteCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("hf_rabbit_mqs.update_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.hfRabbitMqs.updateCrd(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PatchHfRabbitMqCrdRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd",
  ]);
});

test("hf_rabbit_mqs.rotate_credentials", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.hfRabbitMqs.rotateCredentials(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/hf-rabbitmqs/3fa85f64-5717-4562-b3fc-2c963f66afa6/rotate-credentials",
  ]);
});
