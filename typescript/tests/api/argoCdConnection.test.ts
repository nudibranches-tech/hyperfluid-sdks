// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  PutArgocdConnectionRequestSerializer,
  TestArgocdConnectionRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("argo_cd.connection.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"open_records":[{"argo_instance":"sample","at":"2024-03-15T10:30:45.123+02:00","by_name":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"pause"}],"project":"sample","project_warnings":[{"kind":"destination_outside_environments","namespace":"sample"}],"token_last4":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","url":"sample"}',
  });
  await client.argoCd.connection.retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection",
  ]);
});

test("argo_cd.connection.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"open_records":[{"argo_instance":"sample","at":"2024-03-15T10:30:45.123+02:00","by_name":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"pause"}],"project":"sample","project_warnings":[{"kind":"destination_outside_environments","namespace":"sample"}],"token_last4":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","url":"sample"}',
  });
  await client.argoCd.connection.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PutArgocdConnectionRequestSerializer.parse(
      parseJson('{"project":"sample","url":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection",
  ]);
});

test("argo_cd.connection.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.argoCd.connection.delete("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection",
  ]);
});

test("argo_cd.connection.test", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ok":false,"project_warnings":[{"kind":"destination_outside_environments","namespace":"sample"}],"visible_applications":-123456789}',
  });
  await client.argoCd.connection.test(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    TestArgocdConnectionRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection/test",
  ]);
});
