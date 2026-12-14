// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateNodeRequestSerializer,
  CreateStreamRequestSerializer,
  UpdateNodeRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.nodes.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"group","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":123456789,"steward_required":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
  });
  await client.yggdrasil.nodes.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateNodeRequestSerializer.parse(
      parseJson('{"kind":"product","name":"sample","slug":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes",
  ]);
});

test("yggdrasil.nodes.stream", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/event-stream",
    body: 'data: {"type":"steps","steps":["repository"]}\n\n',
  });
  for await (const event of await client.yggdrasil.nodes.stream(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateStreamRequestSerializer.parse(
      parseJson('{"node":{"kind":"part","name":"sample","slug":"sample"}}')
    )
  )) {
    void event;
  }
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/stream",
  ]);
});

test("yggdrasil.nodes.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"children":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":-2147483648,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}],"needs_owner":true,"needs_steward":false,"node":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":-123456789,"steward_required":true,"updated_at":"2023-12-31T23:59:59.999-05:30"},"path":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"group","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":2147483647,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
  });
  await client.yggdrasil.nodes.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("yggdrasil.nodes.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.yggdrasil.nodes.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("yggdrasil.nodes.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"children":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":-2147483648,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}],"needs_owner":true,"needs_steward":false,"node":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":-123456789,"steward_required":true,"updated_at":"2023-12-31T23:59:59.999-05:30"},"path":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"group","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":2147483647,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
  });
  await client.yggdrasil.nodes.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateNodeRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
