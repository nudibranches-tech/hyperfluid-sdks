// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("dev_workstations_forgejo.list_dev_forgejo_repositories", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"clone_url":"sample","default_branch":"sample","full_name":"sample"}]',
  });
  await client.devWorkstationsForgejo.listDevForgejoRepositories(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/forgejo/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories",
  ]);
});

test("dev_workstations_forgejo.list_dev_forgejo_repository_branches", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '["sample"]',
  });
  await client.devWorkstationsForgejo.listDevForgejoRepositoryBranches(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "owner",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/forgejo/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories/owner/name/branches",
  ]);
});
