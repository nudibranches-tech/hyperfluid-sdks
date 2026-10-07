// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CheckoutRequestSerializer,
  CommitRequestSerializer,
  DiscardRequestSerializer,
  PrRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_git_ops.list_dev_workstation_agent_git_branches", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"branches":["sample"],"current":"sample"}',
  });
  await client.devWorkstationsGitOps.listDevWorkstationAgentGitBranches(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/branches",
  ]);
});

test("dev_workstations_git_ops.agent_git_checkout_dev_workstation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"branches":["sample"],"current":"sample"}',
  });
  await client.devWorkstationsGitOps.agentGitCheckoutDevWorkstation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CheckoutRequestSerializer.parse(parseJson('{"branch":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/checkout",
  ]);
});

test("dev_workstations_git_ops.agent_git_commit_dev_workstation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"sha":"sample"}',
  });
  await client.devWorkstationsGitOps.agentGitCommitDevWorkstation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CommitRequestSerializer.parse(parseJson('{"message":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/commit",
  ]);
});

test("dev_workstations_git_ops.retrieve_dev_workstation_agent_git_diff", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"clean":false,"diff":"sample","files":[{"path":"sample","status":"sample"}]}',
  });
  await client.devWorkstationsGitOps.retrieveDevWorkstationAgentGitDiff(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/diff",
  ]);
});

test("dev_workstations_git_ops.agent_git_discard_dev_workstation", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsGitOps.agentGitDiscardDevWorkstation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    DiscardRequestSerializer.parse(parseJson('{"path":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/discard",
  ]);
});

test("dev_workstations_git_ops.agent_git_dev_workstation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"branch":"sample","state":"sample","url":"sample"}',
  });
  await client.devWorkstationsGitOps.agentGitDevWorkstation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    PrRequestSerializer.parse(parseJson('{"title":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/pr",
  ]);
});

test("dev_workstations_git_ops.list_dev_workstation_agent_git_prs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"checks":"failure","from_workstation":true,"head_ref":"sample","number":9007199254740993,"state":"sample","title":"sample","url":"sample"}]',
  });
  await client.devWorkstationsGitOps.listDevWorkstationAgentGitPrs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/prs",
  ]);
});

test("dev_workstations_git_ops.list_dev_workstation_agent_git_repos", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"branch":"sample","cloned":true,"dir":"sample","dirty":true,"is_primary":true,"url":"sample"}]',
  });
  await client.devWorkstationsGitOps.listDevWorkstationAgentGitRepos(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/repos",
  ]);
});
