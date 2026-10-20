// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, SetBindingsBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("alerting_settings.bindings.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"channel_ids":["00000000-0000-0000-0000-000000000000"],"signal":"sample"}]',
  });
  await client.alertingSettings.bindings.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings",
  ]);
});

test("alerting_settings.bindings.update", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.alertingSettings.bindings.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "signal",
    SetBindingsBodySerializer.parse(
      parseJson('{"channel_ids":["00000000-0000-0000-0000-000000000000"]}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings/signal",
  ]);
});
