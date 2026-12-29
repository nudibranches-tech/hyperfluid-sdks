// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, ExecuteFlinkSqlStatementRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("flink_sql.sessions.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"session_id":"00000000-0000-0000-0000-000000000000"}',
  });
  await client.flinkSql.sessions.create("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions",
  ]);
});

test("flink_sql.sessions.close", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.flinkSql.sessions.close(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("flink_sql.sessions.list_operation_results", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"columns":[{"data_type":"sample","name":"sample"}],"end_of_stream":true,"rows":[[{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}]],"truncated":false}',
  });
  await client.flinkSql.sessions.listOperationResults(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/operations/3fa85f64-5717-4562-b3fc-2c963f66afa6/results",
  ]);
});

test("flink_sql.sessions.create_statement", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"operation_id":"00000000-0000-0000-0000-000000000000"}',
  });
  await client.flinkSql.sessions.createStatement(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ExecuteFlinkSqlStatementRequestSerializer.parse(parseJson('{"statement":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/statements",
  ]);
});
