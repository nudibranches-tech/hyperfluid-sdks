// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UpdateProductRequestSerializer,
  SetBuilderEgressRequestSerializer,
  AllowBuilderEgressRequestSerializer,
  CreateChangeRequestSerializer,
  DescribeRequestSerializer,
  SetDraftRequestSerializer,
  SpecEditRequestSerializer,
  ForgeAccessRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.products.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-123456789,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"closed","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"}],"coverage":{"access_not_enforced":-123456789,"examples":-123456789,"failing":-123456789,"not_tested":123456789,"passing":2147483647,"rules_not_covered":123456789},"needs_owner":true,"needs_steward":false,"parts":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","spec_version":-2147483648,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"path":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":123456789,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"product":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":2147483647,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"},"releases":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","patch":-2147483648,"spec_version":123456789,"stage":"on_staging","status":"failed"}]}',
  });
  await client.yggdrasil.products.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("yggdrasil.products.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.yggdrasil.products.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("yggdrasil.products.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-123456789,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"closed","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"}],"coverage":{"access_not_enforced":-123456789,"examples":-123456789,"failing":-123456789,"not_tested":123456789,"passing":2147483647,"rules_not_covered":123456789},"needs_owner":true,"needs_steward":false,"parts":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","spec_version":-2147483648,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"path":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":123456789,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"product":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":2147483647,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"},"releases":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","patch":-2147483648,"spec_version":123456789,"stage":"on_staging","status":"failed"}]}',
  });
  await client.yggdrasil.products.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateProductRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("yggdrasil.products.retrieve_architecture", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"deployments":[{"place":"preview","ready":false}],"facts":{"commit_sha":"sample","databases":[{"declared_in":{"source":"release"},"engine":"sqlite","engine_from":{"source":"platform"},"id":"sample","name":"sample","part":"sample","tables":[{"columns":[{"added_in":"sample","name":"sample"}],"created_in":"sample","name":"sample"}]}],"issues":["sample"],"links":[{"declared_in":{"source":"dockerfile"},"from":"sample","kind":"uses","to":"sample"}],"migrations":[{"name":"sample","path":"sample","sql":"sample","tables":["sample"]}],"parts":[{"slug":"sample"}],"resources":[{"declared_in":{"source":"spec"},"id":"sample","kind":"secret","name":"sample","part":"sample"}],"volumes":[{"backed_up":false,"declared_in":{"source":"platform"},"mount_path":"sample","name":"sample","part":"sample"}]},"guardrails":[{"findings":[{"message":"sample","node":"sample","refs":["sample"]}],"id":"I2","status":"pass"}]}',
  });
  await client.yggdrasil.products.retrieveArchitecture(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/architecture",
  ]);
});

test("yggdrasil.products.retrieve_builder_egress", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allowed":["sample"],"may_allow":true}',
  });
  await client.yggdrasil.products.retrieveBuilderEgress(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/builder-egress",
  ]);
});

test("yggdrasil.products.update_builder_egress", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allowed":["sample"],"may_allow":true}',
  });
  await client.yggdrasil.products.updateBuilderEgress(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetBuilderEgressRequestSerializer.parse(parseJson('{"fqdns":["sample"]}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/builder-egress",
  ]);
});

test("yggdrasil.products.builder_egress", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"allowed":["sample"],"may_allow":true}',
  });
  await client.yggdrasil.products.builderEgress(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AllowBuilderEgressRequestSerializer.parse(parseJson('{"fqdn":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/builder-egress",
  ]);
});

test("yggdrasil.products.create_change", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","nothing_to_change":true,"owner_id":"00000000-0000-0000-0000-000000000000","rebased_over":-123456789,"status":"queued","steps":[{"state":"todo","title":"sample"}],"task_keys":["sample"],"tokens_in":9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}',
  });
  await client.yggdrasil.products.createChange(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateChangeRequestSerializer.parse(
      parseJson('{"start_from":"current","title":"sample","why":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/changes",
  ]);
});

test("yggdrasil.products.create_check", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"kind":"staging","observation":{"foreign":["sample"],"ready":true,"state":"matches"}}',
  });
  await client.yggdrasil.products.createCheck(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/checks",
  ]);
});

test("yggdrasil.products.describe", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"change_id":"00000000-0000-0000-0000-000000000000","number":123456789}',
  });
  await client.yggdrasil.products.describe(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    DescribeRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe",
  ]);
});

test("yggdrasil.products.update_draft", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-123456789,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"closed","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"}],"coverage":{"access_not_enforced":-123456789,"examples":-123456789,"failing":-123456789,"not_tested":123456789,"passing":2147483647,"rules_not_covered":123456789},"needs_owner":true,"needs_steward":false,"parts":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","spec_version":-2147483648,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"path":[{"created_at":"2024-03-15T10:30:45.123+02:00","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":123456789,"steward_required":true,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"product":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"product","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":2147483647,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"},"releases":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","patch":-2147483648,"spec_version":123456789,"stage":"on_staging","status":"failed"}]}',
  });
  await client.yggdrasil.products.updateDraft(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetDraftRequestSerializer.parse(
      parseJson('{"change_id":"00000000-0000-0000-0000-000000000000"}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/draft",
  ]);
});

test("yggdrasil.products.create_edit", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"change":{"also":[{"step":"fix_build","who":[{"kind":"user"}]}],"approvals":[{"approved_at":"2023-12-31T23:59:59.999-05:30","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":true,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-2147483648,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":123456789,"subject_hash":"sample"}],"can_merge":false,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["00000000-0000-0000-0000-000000000000"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"fix","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"draft","title":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"remove"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"plan","who":[{"kind":"group"}]},"runs":[{"attempt":-123456789,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":true,"owner_id":"00000000-0000-0000-0000-000000000000","rebased_over":-2147483648,"status":"running","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"cross_boundary"},"created":true}',
  });
  await client.yggdrasil.products.createEdit(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SpecEditRequestSerializer.parse(
      parseJson('{"edits":[{"capability":"sample","kind":"decision","op":"add"}]}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/edits",
  ]);
});

test("yggdrasil.products.list_events", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","carried":["00000000-0000-0000-0000-000000000000"],"data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"truncated":true}',
  });
  await client.yggdrasil.products.listEvents(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/events",
  ]);
});

test("yggdrasil.products.forge_access", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"url":"sample"}',
  });
  await client.yggdrasil.products.forgeAccess(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ForgeAccessRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/forge-access",
  ]);
});

test("yggdrasil.products.list_next_versions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"spec":{"capabilities":[{"slug":"sample","title":"sample"}]},"version":{"capabilities":["sample"],"n":-123456789,"title":"sample"}}]',
  });
  await client.yggdrasil.products.listNextVersions(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/next-versions",
  ]);
});

test("yggdrasil.products.export_openspec", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/octet-stream",
    body: "sample",
  });
  assert.equal(
    await (
      await client.yggdrasil.products.exportOpenspec(
        "3fa85f64-5717-4562-b3fc-2c963f66afa6",
        "3fa85f64-5717-4562-b3fc-2c963f66afa6",
        "3fa85f64-5717-4562-b3fc-2c963f66afa6"
      )
    ).text(),
    "sample"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/openspec",
  ]);
});

test("yggdrasil.products.retrieve_people", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"people":[{"roles":["technical_team"],"user_id":"00000000-0000-0000-0000-000000000000"}]}',
  });
  await client.yggdrasil.products.retrievePeople(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/people",
  ]);
});

test("yggdrasil.products.list_previews", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"app_slug":"sample","can_start":true,"can_stop":false,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","change_status":"open","number":-2147483648,"state":{"power":"starting"},"title":"sample"}]',
  });
  await client.yggdrasil.products.listPreviews(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/previews",
  ]);
});

test("yggdrasil.products.list_resource_kinds", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"kinds":[{"attachable":false,"config":[{"key":"sample","what":"sample"}],"kind":"secret","offered":false,"removal":"retain","summary":"sample"}],"models":[{"id":"sample","platform_hosted":false,"purposes":["sample"]}],"name_prefix":"sample"}',
  });
  await client.yggdrasil.products.listResourceKinds(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/resource-kinds",
  ]);
});

test("yggdrasil.products.retrieve_spec", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"capabilities":[{"name":"sample"}],"commit_sha":"sample","drift":["sample"],"edges":[{"from":"sample","to":"sample","type":"stores_in"}],"examples":[{"evidence":"failing","id":"sample","state":"checked"}],"files":[{"content":"sample","path":"sample"}],"interfaces":[{"document":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"key":"sample","version":"sample","visibility":"group"}],"issues":["sample"],"items":[{"hash":"sample","key":"sample","layer":"technical","path":"sample","title":"sample"}],"origins":[{"history":[{"at":"2024-03-15T10:30:45.123+02:00","op":"remove","version":-2147483648}],"key":"sample"}],"parts":[{"part":{"kind":"service","name":"sample","path":"sample","slug":"sample"},"spec":{}}],"resources":[{"id":"sample","kind":"postgres","name":"sample","part":"sample"}],"spec":{},"spec_hash":"sample","versions":[-2147483648]}',
  });
  await client.yggdrasil.products.retrieveSpec(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/products/3fa85f64-5717-4562-b3fc-2c963f66afa6/spec",
  ]);
});
