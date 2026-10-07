// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("ci_runners.list_runner_flavors", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"custom_bounds":{"cpu_max":"sample","cpu_min":"sample","disk_max":"sample","disk_min":"sample","memory_max":"sample","memory_min":"sample"},"default_flavor":"c2","flavors":[{"flavor":"c2","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"}}]}',
  });
  await client.ciRunners.listRunnerFlavors();
  assert.deepEqual(requests, ["GET /api/v1/ci/runner-flavors"]);
});
