// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, DesignUpgradeRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.products.design.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"checks":[{"check":"sample","findings":-123456789,"ran":false}],"features":[{"name":"sample"}],"issues":["sample"],"languages":["sample"],"roles":[{"id":"sample","name":"sample"}],"screens":[{"components":[{"marker":"sample","name":"sample","origin":"custom"}],"failed":-123456789,"findings":2147483647,"id":"sample","journeys":[{"journey":"sample","step":-2147483648,"title":"sample"}],"key":"sample","purpose":"sample","roles":["sample"],"serves":["sample"],"states":[{"findings":[{"check":"sample","message":"sample","width":123456789}],"renders":[{"width":2147483647}],"state":"sample"}],"title":"sample","widths":[-2147483648]}],"source":{"commit_sha":"sample","places":["preview"],"version":2147483647},"sources":[{"places":["staging"],"version":-2147483648}],"translations":[{"language":"sample","screens":["sample"]}]}',
  });
  await client.yggdrasil.products.design.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/design",
  ]);
});

test("yggdrasil.products.design.upgrade", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"change":{"id":"00000000-0000-0000-0000-000000000000","number":-2147483648},"from":"sample","run_id":"00000000-0000-0000-0000-000000000000","to":"sample"}',
  });
  await client.yggdrasil.products.design.upgrade(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    DesignUpgradeRequestSerializer.parse(parseJson('{"target":"template"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/design/upgrade",
  ]);
});
