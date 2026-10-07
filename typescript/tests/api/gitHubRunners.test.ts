// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateGithubConnectionRequestSerializer,
  UpdateGithubConnectionRequestSerializer,
  CreateGithubRunnerRequestSerializer,
  UpdateGithubRunnerRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("git_hub_runners.list_organization_github_connections", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"base_url":"sample","created_at":"2024-03-15T10:30:45.123+02:00","kind":"sample","name":"sample"}]',
  });
  await client.gitHubRunners.listOrganizationGithubConnections(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections",
  ]);
});

test("git_hub_runners.create_organization_github_connection", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"base_url":"sample","created_at":"2024-03-15T10:30:45.123+02:00","kind":"sample","name":"sample"}',
  });
  await client.gitHubRunners.createOrganizationGithubConnection(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateGithubConnectionRequestSerializer.parse(
      parseJson('{"credential":{"kind":"pat","token":"sample"},"name":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections",
  ]);
});

test("git_hub_runners.update_organization_github_connection", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"base_url":"sample","created_at":"2024-03-15T10:30:45.123+02:00","kind":"sample","name":"sample"}',
  });
  await client.gitHubRunners.updateOrganizationGithubConnection(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    UpdateGithubConnectionRequestSerializer.parse(
      parseJson('{"credential":{"kind":"pat","token":"sample"}}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name",
  ]);
});

test("git_hub_runners.delete_organization_github_connection", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.gitHubRunners.deleteOrganizationGithubConnection(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name",
  ]);
});

test("git_hub_runners.list_organization_github_connection_targets", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"can_manage_runners":false,"kind":"user","login":"sample"}]',
  });
  await client.gitHubRunners.listOrganizationGithubConnectionTargets(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-connections/name/targets",
  ]);
});

test("git_hub_runners.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"connection":"sample","egress_mode":"allowlist","flavor":{"kind":"s"},"github_config_url":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","max_runners":-123456789,"min_runners":123456789,"name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"current_runners":-2147483648,"failed_runners":123456789,"pending_runners":-2147483648,"running_runners":-2147483648}}]',
  });
  await client.gitHubRunners.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners",
  ]);
});

test("git_hub_runners.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"connection":"sample","egress_mode":"allowlist","flavor":{"kind":"s"},"github_config_url":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","max_runners":-123456789,"min_runners":123456789,"name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"current_runners":-2147483648,"failed_runners":123456789,"pending_runners":-2147483648,"running_runners":-2147483648}}',
  });
  await client.gitHubRunners.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateGithubRunnerRequestSerializer.parse(
      parseJson(
        '{"connection":"sample","name":"sample","scope":{"kind":"org","login":"sample"}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners",
  ]);
});

test("git_hub_runners.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"connection":"sample","egress_mode":"allowlist","flavor":{"kind":"s"},"github_config_url":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","max_runners":-123456789,"min_runners":123456789,"name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"current_runners":-2147483648,"failed_runners":123456789,"pending_runners":-2147483648,"running_runners":-2147483648}}',
  });
  await client.gitHubRunners.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name",
  ]);
});

test("git_hub_runners.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.gitHubRunners.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name",
  ]);
});

test("git_hub_runners.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"connection":"sample","egress_mode":"allowlist","flavor":{"kind":"s"},"github_config_url":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","max_runners":-123456789,"min_runners":123456789,"name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","resources":{"dind_cpu":"sample","dind_memory":"sample","disk":"sample","runner_cpu":"sample","runner_memory":"sample"},"status":{"current_runners":-2147483648,"failed_runners":123456789,"pending_runners":-2147483648,"running_runners":-2147483648}}',
  });
  await client.gitHubRunners.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    UpdateGithubRunnerRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/github-runners/name",
  ]);
});
