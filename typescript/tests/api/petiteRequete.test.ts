// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  SqlCopilotRequestSerializer,
  ExecuteRequestSerializer,
  CreateSavedQueryRequestSerializer,
  UpdateSavedQueryRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("petite_requete.list_harbor_tiny_query_analytics_slow_queries", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"created_at":"2024-03-15T10:30:45.123+02:00","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","status":"sample","user_id":"00000000-0000-0000-0000-000000000000"}]',
  });
  await client.petiteRequete.listHarborTinyQueryAnalyticsSlowQueries(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/slow-queries",
  ]);
});

test("petite_requete.retrieve_harbor_tiny_query_analytics_summary", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"failed_queries":-9007199254740993,"success_rate":-0.000123456789,"successful_queries":9007199254740993,"total_queries":9007199254740993}',
  });
  await client.petiteRequete.retrieveHarborTinyQueryAnalyticsSummary(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/summary",
  ]);
});

test("petite_requete.list_harbor_tiny_query_analytics_trends", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"granularity":"sample","points":[{"bucket":"2023-12-31T23:59:59.999-05:30","failed_count":-9007199254740993,"query_count":9007199254740993}]}',
  });
  await client.petiteRequete.listHarborTinyQueryAnalyticsTrends(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/analytics/trends",
  ]);
});

test("petite_requete.list_harbor_tiny_query_history", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"created_at":"2024-03-15T10:30:45.123+02:00","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","sql_text":"sample","status":"sample","user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.petiteRequete.listHarborTinyQueryHistory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/history",
  ]);
});

test("petite_requete.list_harbor_tiny_query_limits", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"default_timeout_seconds":-9007199254740993,"max_timeout_seconds":9007199254740993,"min_timeout_seconds":-9007199254740993}',
  });
  await client.petiteRequete.listHarborTinyQueryLimits(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/limits",
  ]);
});

test("petite_requete.list_harbor_tiny_query_queries", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","tags":["sample"],"title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","visibility":"sample"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.petiteRequete.listHarborTinyQueryQueries(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/queries",
  ]);
});

test("petite_requete.list_harbor_tiny_query_queries_tags", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"tags":["sample"]}',
  });
  await client.petiteRequete.listHarborTinyQueryQueriesTags(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/tiny-query/queries/tags",
  ]);
});

test("petite_requete.tiny_query_copilot_generate", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"model":"sample","sql":"sample","statement_type":"sample"}',
  });
  await client.petiteRequete.tinyQueryCopilotGenerate(
    SqlCopilotRequestSerializer.parse(
      parseJson('{"data_dock_id":"00000000-0000-0000-0000-000000000000"}')
    )
  );
  assert.deepEqual(requests, ["POST /api/v1/tiny-query/copilot/generate"]);
});

test("petite_requete.tiny_query_execute", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"columns":[{"data_type":"sample","name":"sample"}],"execution_time_ms":9007199254740993,"has_more":false,"query_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rows":[[{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}]],"total_rows":9007199254740993}',
  });
  await client.petiteRequete.tinyQueryExecute(
    ExecuteRequestSerializer.parse(
      parseJson('{"data_dock_id":"00000000-0000-0000-0000-000000000000","sql":"sample"}')
    )
  );
  assert.deepEqual(requests, ["POST /api/v1/tiny-query/execute"]);
});

test("petite_requete.retrieve_tiny_query_history", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","status":"sample","user_id":"00000000-0000-0000-0000-000000000000"}',
  });
  await client.petiteRequete.retrieveTinyQueryHistory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/tiny-query/history/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("petite_requete.cancel_tiny_query_history", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.petiteRequete.cancelTinyQueryHistory(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/tiny-query/history/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel",
  ]);
});

test("petite_requete.create_tiny_query_query", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","tags":["sample"],"title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","visibility":"sample"}',
  });
  await client.petiteRequete.createTinyQueryQuery(
    CreateSavedQueryRequestSerializer.parse(
      parseJson(
        '{"data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","title":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, ["POST /api/v1/tiny-query/queries"]);
});

test("petite_requete.retrieve_tiny_query_query", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","tags":["sample"],"title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","visibility":"sample"}',
  });
  await client.petiteRequete.retrieveTinyQueryQuery(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("petite_requete.update_tiny_query_query", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sql_text":"sample","tags":["sample"],"title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","visibility":"sample"}',
  });
  await client.petiteRequete.updateTinyQueryQuery(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateSavedQueryRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("petite_requete.delete_tiny_query_query", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.petiteRequete.deleteTinyQueryQuery("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("petite_requete.run_tiny_query_query", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"columns":[{"data_type":"sample","name":"sample"}],"execution_time_ms":9007199254740993,"has_more":false,"query_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rows":[[{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}]],"total_rows":9007199254740993}',
  });
  await client.petiteRequete.runTinyQueryQuery("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/tiny-query/queries/3fa85f64-5717-4562-b3fc-2c963f66afa6/run",
  ]);
});

test("petite_requete.retrieve_tiny_query_result", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"has_more":false,"rows":[[{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}]],"total_rows":-9007199254740993}',
  });
  await client.petiteRequete.retrieveTinyQueryResult(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/tiny-query/results/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("petite_requete.create_tiny_query_run", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"query_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"completed"}',
  });
  await client.petiteRequete.createTinyQueryRun(
    ExecuteRequestSerializer.parse(
      parseJson('{"data_dock_id":"00000000-0000-0000-0000-000000000000","sql":"sample"}')
    )
  );
  assert.deepEqual(requests, ["POST /api/v1/tiny-query/runs"]);
});

test("petite_requete.retrieve_tiny_query_run", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"query_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"completed"}',
  });
  await client.petiteRequete.retrieveTinyQueryRun("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/tiny-query/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("petite_requete.retrieve_tiny_query_schema", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"catalogs":[{"catalog_name":"sample","schemas":[{"schema_name":"sample","tables":[{"catalog_name":"sample","columns":[{"data_type":"Timestamp","name":"sample"}],"schema_name":"sample","table_name":"sample"}]}]}]}',
  });
  await client.petiteRequete.retrieveTinyQuerySchema(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/tiny-query/schema/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
