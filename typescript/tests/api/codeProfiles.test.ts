// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, UpsertCodeProfileRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("code.profiles.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"can_edit":false,"display_name":"sample","name":"sample","network":{},"secrets":[{"name":"sample","secret":{"name":"sample"}}],"sharing":"personal","variables":[{"name":"sample","value":"sample"}]}]',
  });
  await client.code.profiles.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles",
  ]);
});

test("code.profiles.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"can_edit":false,"display_name":"sample","name":"sample","network":{},"secrets":[{"name":"sample","secret":{"name":"sample"}}],"sharing":"personal","variables":[{"name":"sample","value":"sample"}]}',
  });
  await client.code.profiles.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpsertCodeProfileRequestSerializer.parse(
      parseJson('{"display_name":"sample","network":{},"sharing":"personal"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles",
  ]);
});

test("code.profiles.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"can_edit":false,"display_name":"sample","name":"sample","network":{},"secrets":[{"name":"sample","secret":{"name":"sample"}}],"sharing":"personal","variables":[{"name":"sample","value":"sample"}]}',
  });
  await client.code.profiles.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles/name",
  ]);
});

test("code.profiles.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"can_edit":false,"display_name":"sample","name":"sample","network":{},"secrets":[{"name":"sample","secret":{"name":"sample"}}],"sharing":"personal","variables":[{"name":"sample","value":"sample"}]}',
  });
  await client.code.profiles.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    UpsertCodeProfileRequestSerializer.parse(
      parseJson('{"display_name":"sample","network":{},"sharing":"personal"}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles/name",
  ]);
});

test("code.profiles.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.code.profiles.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/profiles/name",
  ]);
});
