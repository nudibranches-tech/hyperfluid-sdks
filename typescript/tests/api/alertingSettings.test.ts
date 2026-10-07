// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  SetBindingsBodySerializer,
  ChannelBodySerializer,
  SetThresholdsBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("alerting_settings.list_organization_alerting_bindings", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"channel_ids":["00000000-0000-0000-0000-000000000000"],"signal":"sample"}]',
  });
  await client.alertingSettings.listOrganizationAlertingBindings(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/bindings",
  ]);
});

test("alerting_settings.update_organization_alerting_binding", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.alertingSettings.updateOrganizationAlertingBinding(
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

test("alerting_settings.list_organization_alerting_channels", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","kind":"slack_webhook","name":"sample","recipients":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.alertingSettings.listOrganizationAlertingChannels(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels",
  ]);
});

test("alerting_settings.create_organization_alerting_channel", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","kind":"slack_webhook","name":"sample","recipients":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.alertingSettings.createOrganizationAlertingChannel(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ChannelBodySerializer.parse(parseJson('{"kind":"email","name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels",
  ]);
});

test("alerting_settings.update_organization_alerting_channel", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","enabled":true,"id":"00000000-0000-0000-0000-000000000000","kind":"slack_webhook","name":"sample","recipients":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.alertingSettings.updateOrganizationAlertingChannel(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ChannelBodySerializer.parse(parseJson('{"kind":"email","name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("alerting_settings.delete_organization_alerting_channel", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.alertingSettings.deleteOrganizationAlertingChannel(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("alerting_settings.test_organization_alerting_channel", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.alertingSettings.testOrganizationAlertingChannel(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/channels/3fa85f64-5717-4562-b3fc-2c963f66afa6/test",
  ]);
});

test("alerting_settings.list_organization_alerting_events", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"fired_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","resource_id":"sample","resource_name":"sample","severity":"sample","signal":"sample","status":"sample","value_pct":0.1}]',
  });
  await client.alertingSettings.listOrganizationAlertingEvents(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/events",
  ]);
});

test("alerting_settings.list_organization_alerting_thresholds", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}]',
  });
  await client.alertingSettings.listOrganizationAlertingThresholds(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds",
  ]);
});

test("alerting_settings.update_organization_alerting_threshold", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}',
  });
  await client.alertingSettings.updateOrganizationAlertingThreshold(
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

test("alerting_settings.delete_organization_alerting_threshold", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"critical_is_override":false,"critical_pct":123456789,"signal":"sample","warning_is_override":true,"warning_pct":-2147483648}',
  });
  await client.alertingSettings.deleteOrganizationAlertingThreshold(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "signal"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/alerting/thresholds/signal",
  ]);
});
