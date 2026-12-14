// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CreateReleaseRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.products.releases.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","patch":-123456789,"spec_version":123456789,"stage":"signed_off","status":"released"}]',
  });
  await client.yggdrasil.products.releases.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/releases",
  ]);
});

test("yggdrasil.products.releases.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"describe","number":123456789,"title":"sample"}],"check_plans":[{"example":"sample","state":"unwritten","steps":[{"expect_status":-2147483648,"method":"sample","path":"sample"}]}],"checks":[{"content":"sample","path":"sample"}],"contributors":["00000000-0000-0000-0000-000000000000"],"digests":{"alpha":"sample"},"examples":["sample"],"next":{"step":"write_needs","who":[{"kind":"user"}]},"pins":[{"action":"return","at":"2024-03-15T10:30:45.123+02:00","environment":"staging","id":"00000000-0000-0000-0000-000000000000","release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}],"release":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","patch":-123456789,"spec_version":123456789,"stage":"signed_off","status":"running"},"unreviewed_commits":[{"from":"sample","to":"sample"}]}',
  });
  await client.yggdrasil.products.releases.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateReleaseRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/releases",
  ]);
});
