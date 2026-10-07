// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("dev_workstations_preview_proxy.authorize_preview", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: "{}",
  });
  await client.devWorkstationsPreviewProxy.authorizePreview(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    1
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview-authorize/1",
  ]);
});
