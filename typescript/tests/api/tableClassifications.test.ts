// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateTableClassificationBodySerializer,
  AiClassifyRequestBodySerializer,
  UpdateTableClassificationBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("table_classifications.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"classifications":[{"ai_generated":false,"classified_at":"2024-03-15T10:30:45.123+02:00","compliance_tags":["sample"],"created_at":"2024-03-15T10:30:45.123+02:00","data_dock_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","organization_id":"00000000-0000-0000-0000-000000000000","sensitivity":"restricted","table_fqdn":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
  });
  await client.tableClassifications.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications",
  ]);
});

test("table_classifications.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ai_generated":true,"classified_at":"2024-03-15T10:30:45.123+02:00","compliance_tags":["sample"],"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sensitivity":"internal","table_fqdn":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.tableClassifications.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateTableClassificationBodySerializer.parse(
      parseJson(
        '{"data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sensitivity":"restricted","table_fqdn":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications",
  ]);
});

test("table_classifications.ai_classify", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"classified_count":-9007199254740993,"failed_count":9007199254740993,"results":[{"compliance_tags":["sample"],"confidence":-2.25,"reasoning":"sample","sensitivity":"internal","table_fqdn":"sample"}]}',
  });
  await client.tableClassifications.aiClassify(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AiClassifyRequestBodySerializer.parse(
      parseJson(
        '{"data_dock_id":"00000000-0000-0000-0000-000000000000","table_fqdns":["sample"]}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/ai-classify",
  ]);
});

test("table_classifications.list_stats", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ai_classified_count":-9007199254740993,"classified_count":9007199254740993,"confidential_count":-9007199254740993,"financial_count":9007199254740993,"internal_count":-9007199254740993,"legal_count":9007199254740993,"manual_classified_count":-9007199254740993,"pci_count":9007199254740993,"phi_count":-9007199254740993,"pii_count":9007199254740993,"public_count":-9007199254740993,"restricted_count":9007199254740993,"total_tables":-9007199254740993}',
  });
  await client.tableClassifications.listStats("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/stats",
  ]);
});

test("table_classifications.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.tableClassifications.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("table_classifications.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ai_generated":true,"classified_at":"2024-03-15T10:30:45.123+02:00","compliance_tags":["sample"],"created_at":"2023-12-31T23:59:59.999-05:30","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","sensitivity":"internal","table_fqdn":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.tableClassifications.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateTableClassificationBodySerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/table-classifications/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
