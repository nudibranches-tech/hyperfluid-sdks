// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  SaveStyleDraftSerializer,
  SetStyleEditorsSerializer,
  ImportStyleSerializer,
  SetStyleLogoSerializer,
  PublishStyleSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.style.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"can_edit_style":false,"can_name_editors":true,"contrast":{"pairs":[{"bg":"accent-strong","fg":"border","min":0.1,"pass":true,"ratio":0.1}],"pass":false},"contrast_pairs":[{"bg":"info-surface","fg":"text","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-123456789,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":2147483647}',
  });
  await client.yggdrasil.style.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style",
  ]);
});

test("yggdrasil.style.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"can_edit_style":false,"can_name_editors":true,"contrast":{"pairs":[{"bg":"accent-strong","fg":"border","min":0.1,"pass":true,"ratio":0.1}],"pass":false},"contrast_pairs":[{"bg":"info-surface","fg":"text","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-123456789,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":2147483647}',
  });
  await client.yggdrasil.style.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SaveStyleDraftSerializer.parse(parseJson('{"revision":-2147483648,"values":{}}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style",
  ]);
});

test("yggdrasil.style.update_editors", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"can_edit_style":false,"can_name_editors":true,"contrast":{"pairs":[{"bg":"accent-strong","fg":"border","min":0.1,"pass":true,"ratio":0.1}],"pass":false},"contrast_pairs":[{"bg":"info-surface","fg":"text","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-123456789,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":2147483647}',
  });
  await client.yggdrasil.style.updateEditors(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetStyleEditorsSerializer.parse(parseJson('{"revision":123456789}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/editors",
  ]);
});

test("yggdrasil.style.export", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
  });
  await client.yggdrasil.style.export(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/export",
  ]);
});

test("yggdrasil.style.list_history", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"action":"sample","changed_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}]',
  });
  await client.yggdrasil.style.listHistory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/history",
  ]);
});

test("yggdrasil.style.import", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"mapped":[{"path":"sample","token":"sample"}],"style":{"can_edit_style":false,"can_name_editors":false,"contrast":{"pairs":[{"bg":"surface-muted","fg":"info","min":0.1,"pass":false,"ratio":12345.6789012345}],"pass":true},"contrast_pairs":[{"bg":"surface","fg":"on-accent","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-2147483648,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":123456789}}',
  });
  await client.yggdrasil.style.import(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ImportStyleSerializer.parse(
      parseJson(
        '{"document":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"revision":123456789}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/import",
  ]);
});

test("yggdrasil.style.update_logo", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"can_edit_style":false,"can_name_editors":true,"contrast":{"pairs":[{"bg":"accent-strong","fg":"border","min":0.1,"pass":true,"ratio":0.1}],"pass":false},"contrast_pairs":[{"bg":"info-surface","fg":"text","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-123456789,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":2147483647}',
  });
  await client.yggdrasil.style.updateLogo(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetStyleLogoSerializer.parse(
      parseJson(
        '{"data_base64":"SGVsbG8sIHdvcmxkIQ==","media_type":"image/svg+xml","revision":-2147483648}'
      )
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/logo",
  ]);
});

test("yggdrasil.style.publish", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"published_at":"2023-12-31T23:59:59.999-05:30","published_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","published_by_name":"sample","theme_sha256":"sample","version":123456789,"contrast":{"pairs":[{"bg":"accent-strong","fg":"success-surface","min":-0.000123456789,"pass":false,"ratio":0.1}],"pass":false},"ui_version":"sample","values":{}}',
  });
  await client.yggdrasil.style.publish(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PublishStyleSerializer.parse(parseJson('{"revision":123456789}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/publish",
  ]);
});
