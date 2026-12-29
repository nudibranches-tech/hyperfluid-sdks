// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("app_templates.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","singleton":true,"spec":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","version":"sample"}]',
  });
  await client.appTemplates.list();
  assert.deepEqual(requests, ["GET /api/v1/app-templates"]);
});

test("app_templates.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","singleton":true,"spec":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30","version":"sample"}',
  });
  await client.appTemplates.retrieve("name", "version");
  assert.deepEqual(requests, ["GET /api/v1/app-templates/name/version"]);
});

test("app_templates.retrieve_crd", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.appTemplates.retrieveCrd("name", "version");
  assert.deepEqual(requests, ["GET /api/v1/app-templates/name/version/crd"]);
});
