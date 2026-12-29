// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  PutVirtualDesktopChannelRulesBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("virtual_desktops.channel_rules.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ceiling":{"clipboard_max_bytes":-9007199254740993,"families":[{"allowed":false,"family":"display"}],"file_max_bytes":9007199254740993},"effective":{"clipboard_max_bytes":-9007199254740993,"file_max_bytes":-9007199254740993,"rights":["drive_to_host"]},"revision":-9007199254740993,"rule":{"limits":{},"rights":["file_from_host"]}}',
  });
  await client.virtualDesktops.channelRules.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops/channel-rules",
  ]);
});

test("virtual_desktops.channel_rules.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ceiling":{"clipboard_max_bytes":-9007199254740993,"families":[{"allowed":false,"family":"display"}],"file_max_bytes":9007199254740993},"effective":{"clipboard_max_bytes":-9007199254740993,"file_max_bytes":-9007199254740993,"rights":["drive_to_host"]},"revision":-9007199254740993,"rule":{"limits":{},"rights":["file_from_host"]}}',
  });
  await client.virtualDesktops.channelRules.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PutVirtualDesktopChannelRulesBodySerializer.parse(
      parseJson('{"revision":9007199254740993,"rights":["clipboard_from_host"]}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops/channel-rules",
  ]);
});
