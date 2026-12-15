// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("yggdrasil.builds.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"build":{"commit_sha":"sample","covered_shas":["sample"],"created_at":"2023-12-31T23:59:59.999-05:30","digests":{"alpha":"sample"},"id":"00000000-0000-0000-0000-000000000000","product_id":"00000000-0000-0000-0000-000000000000","status":"waiting","tests":[{"name":"sample","state":"passed"}]},"issues":["sample"],"items":[{"id":"sample","key":"sample","kind":"entity","title":"sample"}],"log_sections":[{"line":2147483647,"lines":-123456789,"step":"image"}]}',
  });
  await client.yggdrasil.builds.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("yggdrasil.builds.capture", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"findings":-2147483648,"mode":"screens","not_captured":-2147483648,"renders":2147483647,"requested_at":"2024-03-15T10:30:45.123+02:00","screens":-2147483648,"status":"failed"}',
  });
  await client.yggdrasil.builds.capture(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/capture",
  ]);
});

test("yggdrasil.builds.retrieve_log", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"build_id":"00000000-0000-0000-0000-000000000000","from":123456789,"lines":["sample"],"sections":[{"line":-2147483648,"lines":-2147483648,"step":"image"}],"to":-2147483648,"total":2147483647}',
  });
  await client.yggdrasil.builds.retrieveLog(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/log",
  ]);
});

test("yggdrasil.builds.retrieve_render", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/octet-stream",
    body: "sample",
  });
  assert.equal(
    await (
      await client.yggdrasil.builds.retrieveRender(
        "3fa85f64-5717-4562-b3fc-2c963f66afa6",
        "3fa85f64-5717-4562-b3fc-2c963f66afa6",
        "3fa85f64-5717-4562-b3fc-2c963f66afa6",
        "screen",
        "state",
        "file"
      )
    ).text(),
    "sample"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/builds/3fa85f64-5717-4562-b3fc-2c963f66afa6/renders/screen/state/file",
  ]);
});
