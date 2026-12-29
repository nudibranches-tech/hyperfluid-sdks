// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, DeployFlinkSqlJobRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("flink_sql.list_flink_deployment_sql_catalogs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"catalogs":["sample"]}',
  });
  await client.flinkSql.listFlinkDeploymentSqlCatalogs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/catalogs",
  ]);
});

test("flink_sql.sql_deploy_flink_deployment", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","mode":"application","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"sample","ram_mib":-9007199254740993,"spec":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"updated_at":"2023-12-31T23:59:59.999-05:30","vcpu_millis":-9007199254740993}',
  });
  await client.flinkSql.sqlDeployFlinkDeployment(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    DeployFlinkSqlJobRequestSerializer.parse(
      parseJson('{"name":"sample","parallelism":123456789,"statement":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/deploy",
  ]);
});
