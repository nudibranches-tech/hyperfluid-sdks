// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateEgressListRequestSerializer,
  UpdateEgressListRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("egress.lists.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":true,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"}],"name":"sample","resource_version":"sample"}]',
  });
  await client.egress.lists.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists",
  ]);
});

test("egress.lists.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":true,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"}],"name":"sample","resource_version":"sample"}',
  });
  await client.egress.lists.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateEgressListRequestSerializer.parse(parseJson('{"rules":[{}]}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists",
  ]);
});

test("egress.lists.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":true,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"}],"name":"sample","resource_version":"sample"}',
  });
  await client.egress.lists.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "list_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name",
  ]);
});

test("egress.lists.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"attached_by":[{"kind":"sample","name":"sample"}],"inherit":false,"items":[{"destination":"sample","held_by_environment":true,"held_by_organization":true,"key":"sample","list":"sample","offered_by_platform":false,"rule":{},"status":"proposed"}],"name":"sample","resource_version":"sample"}',
  });
  await client.egress.lists.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "list_name",
    UpdateEgressListRequestSerializer.parse(parseJson('{"rules":[{}]}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name",
  ]);
});

test("egress.lists.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.egress.lists.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "list_name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name",
  ]);
});

test("egress.lists.retrieve_impact", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"attached":[{"kind":"sample","name":"sample"}],"count":123456789}',
  });
  await client.egress.lists.retrieveImpact(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "list_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/egress/lists/list_name/impact",
  ]);
});
