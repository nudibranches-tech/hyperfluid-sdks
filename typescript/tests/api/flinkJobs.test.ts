// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("flink_jobs.retrieve_flink_deployment_job", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"job_id":"sample","name":"sample","state":"sample","tasks":{"canceled":9007199254740993,"failed":9007199254740993,"finished":9007199254740993,"running":9007199254740993,"total":9007199254740993}}',
  });
  await client.flinkJobs.retrieveFlinkDeploymentJob(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job",
  ]);
});

test("flink_jobs.list_flink_deployment_job_checkpoints", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"counts":{"completed":-9007199254740993,"failed":-9007199254740993,"in_progress":9007199254740993,"restored":9007199254740993,"total":-9007199254740993},"history":[{"id":-9007199254740993,"is_savepoint":true,"status":"sample"}]}',
  });
  await client.flinkJobs.listFlinkDeploymentJobCheckpoints(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job/checkpoints",
  ]);
});

test("flink_jobs.retrieve_flink_deployment_job_graph", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"edges":[{"ship_strategy":"sample","source":"sample","target":"sample"}],"vertices":[{"id":"sample","name":"sample","parallelism":9007199254740993,"records_in":9007199254740993,"records_out":9007199254740993,"status":"sample"}]}',
  });
  await client.flinkJobs.retrieveFlinkDeploymentJobGraph(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job/graph",
  ]);
});
