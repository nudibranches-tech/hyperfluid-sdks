// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, SetThresholdsBodySerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("alerting_settings.thresholds.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}]',
  });
  await client.alertingSettings.thresholds.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds",
  ]);
});

test("alerting_settings.thresholds.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}',
  });
  await client.alertingSettings.thresholds.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "signal",
    SetThresholdsBodySerializer.parse(
      parseJson('{"critical_pct":-2147483648,"warning_pct":123456789}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal",
  ]);
});

test("alerting_settings.thresholds.delete", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}',
  });
  await client.alertingSettings.thresholds.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "signal"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal",
  ]);
});
