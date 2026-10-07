// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("dev_workstations_preview_ports.list_dev_workstation_ports", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ports":[{"declared":false,"detected":false,"port":2147483647}],"skipped":[{"port":-123456789,"reason":"sample"}]}',
  });
  await client.devWorkstationsPreviewPorts.listDevWorkstationPorts(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ports",
  ]);
});
