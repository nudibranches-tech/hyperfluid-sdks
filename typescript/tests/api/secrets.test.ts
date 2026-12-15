// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateSecretRequestBodySerializer,
  UpdateSecretRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("secrets.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"current_path":"sample","secrets":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","name":"sample","scope":"user","secret_path":"sample","secret_type":"oci_registry_config","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}],"total":9007199254740993}',
  });
  await client.secrets.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets",
  ]);
});

test("secrets.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","scope":"user","secret_path":"sample","secret_type":"scm_credential","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.secrets.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateSecretRequestBodySerializer.parse(
      parseJson(
        '{"name":"sample","secret_type":"plaintext","value":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets",
  ]);
});

test("secrets.count", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"count":-9007199254740993}',
  });
  await client.secrets.count("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/count",
  ]);
});

test("secrets.list_tags", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"tags":["sample"]}',
  });
  await client.secrets.listTags("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/tags",
  ]);
});

test("secrets.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","scope":"user","secret_path":"sample","secret_type":"scm_credential","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.secrets.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("secrets.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","scope":"user","secret_path":"sample","secret_type":"scm_credential","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.secrets.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateSecretRequestBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("secrets.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.secrets.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("secrets.retrieve_value", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"name":"sample","value":{"type":"plaintext","value":"sample"}}',
  });
  await client.secrets.retrieveValue(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/secrets/3fa85f64-5717-4562-b3fc-2c963f66afa6/value",
  ]);
});
