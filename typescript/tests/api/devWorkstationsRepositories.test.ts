// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, WorkstationRepositoryInputSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_repositories.list_dev_workstation_repositories", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"dir":"sample","is_primary":false,"provider":"sample","repo_ref":"sample","url":"sample"}]',
  });
  await client.devWorkstationsRepositories.listDevWorkstationRepositories(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories",
  ]);
});

test("dev_workstations_repositories.create_dev_workstation_repository", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"cloned":false,"repository":{"dir":"sample","is_primary":true,"provider":"sample","repo_ref":"sample","url":"sample"}}',
  });
  await client.devWorkstationsRepositories.createDevWorkstationRepository(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    WorkstationRepositoryInputSerializer.parse(parseJson('{"url":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories",
  ]);
});

test("dev_workstations_repositories.delete_dev_workstation_repository", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsRepositories.deleteDevWorkstationRepository(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
