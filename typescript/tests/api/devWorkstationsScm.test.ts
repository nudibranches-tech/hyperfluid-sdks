// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("dev_workstations_scm.list_dev_scm_repositories", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"clone_url":"sample","default_branch":"sample","full_name":"sample","html_url":"sample","private":true,"updated_at":"sample"}]',
  });
  await client.devWorkstationsScm.listDevScmRepositories(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/scm/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories",
  ]);
});

test("dev_workstations_scm.list_scm_repositories", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"clone_url":"sample","default_branch":"sample","full_name":"sample","html_url":"sample","private":true,"updated_at":"sample"}]',
  });
  await client.devWorkstationsScm.listScmRepositories(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/scm/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories",
  ]);
});
