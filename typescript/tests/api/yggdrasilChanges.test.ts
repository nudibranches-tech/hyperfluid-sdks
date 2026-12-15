// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  ApproveChangeRequestSerializer,
  CommentRequestSerializer,
  RequestChangesRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.changes.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}',
  });
  await client.yggdrasil.changes.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("yggdrasil.changes.approve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}',
  });
  await client.yggdrasil.changes.approve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ApproveChangeRequestSerializer.parse(
      parseJson(
        '{"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":123456789,"subject_hash":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/approvals",
  ]);
});

test("yggdrasil.changes.close", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}',
  });
  await client.yggdrasil.changes.close(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/close",
  ]);
});

test("yggdrasil.changes.create_comment", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}',
  });
  await client.yggdrasil.changes.createComment(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CommentRequestSerializer.parse(parseJson('{"body":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/comments",
  ]);
});

test("yggdrasil.changes.retrieve_compare", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"ahead":-2147483648,"behind":-2147483648,"commits":[{"author_email":"alice@example.com","author_name":"sample","console_write":false,"message":"sample","sha":"sample","subject":"sample"}],"files":[{"path":"sample","status":"modified"}],"head":"sample","root":"sample"}',
  });
  await client.yggdrasil.changes.retrieveCompare(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/compare",
  ]);
});

test("yggdrasil.changes.retrieve_design", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"after":{"commit_sha":"sample"},"before":{"commit_sha":"sample"},"change":{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","number":-2147483648},"rows":[{"changed":true,"findings_fixed":[{"check":"sample","message":"sample"}],"findings_new":[{"check":"sample","message":"sample"}],"screen_id":"sample","screen_key":"sample","state":"sample","status":"unchanged","width":123456789}],"screens":[{"id":"sample","key":"sample","title":"sample"}]}',
  });
  await client.yggdrasil.changes.retrieveDesign(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/design",
  ]);
});

test("yggdrasil.changes.merge", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}',
  });
  await client.yggdrasil.changes.merge(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/merge",
  ]);
});

test("yggdrasil.changes.preview_draft", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: "{}",
  });
  await client.yggdrasil.changes.previewDraft(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview/draft",
  ]);
});

test("yggdrasil.changes.preview_frame", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"checked_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.yggdrasil.changes.previewFrame(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview/frame",
  ]);
});

test("yggdrasil.changes.preview_start", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"app_slug":"sample","can_start":true,"can_stop":false,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","change_status":"open","number":-2147483648,"state":{"power":"starting"},"title":"sample"}',
  });
  await client.yggdrasil.changes.previewStart(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview/start",
  ]);
});

test("yggdrasil.changes.preview_stop", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"app_slug":"sample","can_start":true,"can_stop":false,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","change_status":"open","number":-2147483648,"state":{"power":"starting"},"title":"sample"}',
  });
  await client.yggdrasil.changes.previewStop(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview/stop",
  ]);
});

test("yggdrasil.changes.retrieve_readiness", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"blockers":["sample"],"can_put_in_use":true,"checks":{"access_not_enforced":123456789,"examples":-2147483648,"failing":123456789,"not_tested":-123456789,"passing":2147483647,"rules_not_covered":-2147483648},"evaluation":{"facts":{"models":[{"external":true,"resource":"sample"}],"monthly_credits":9007199254740993,"resources":[{"id":"sample","kind":"model"}]},"needed":[{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-2147483648}],"partial":true,"rules":[{"rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":-123456789}]},"gate":{"items":[{"approved_by":[{"at":"2024-03-15T10:30:45.123+02:00","name":"sample","user_id":"00000000-0000-0000-0000-000000000000"}],"met":true,"needed":{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789}}],"subject_hash":"sample"},"needs":["sample"]}',
  });
  await client.yggdrasil.changes.retrieveReadiness(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/readiness",
  ]);
});

test("yggdrasil.changes.create_request_change", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}',
  });
  await client.yggdrasil.changes.createRequestChange(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    RequestChangesRequestSerializer.parse(
      parseJson(
        '{"body":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","subject_hash":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/request-changes",
  ]);
});

test("yggdrasil.changes.ship", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"change":{"also":[{"step":"fix_build","who":[{"kind":"user"}]}],"approvals":[{"approved_at":"2023-12-31T23:59:59.999-05:30","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":true,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-2147483648,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":123456789,"subject_hash":"sample"}],"can_merge":false,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["00000000-0000-0000-0000-000000000000"],"created_at":"2024-03-15T10:30:45.123+02:00","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"fix","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"draft","title":"sample","updated_at":"2024-03-15T10:30:45.123+02:00","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"remove"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"plan","who":[{"kind":"group"}]},"runs":[{"attempt":-123456789,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":true,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"taken_over","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":9007199254740993}],"scope":"cross_boundary"},"reached":"promote"}',
  });
  await client.yggdrasil.changes.ship(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/ship",
  ]);
});

test("yggdrasil.changes.submit", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}',
  });
  await client.yggdrasil.changes.submit(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/submit",
  ]);
});

test("yggdrasil.changes.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}',
  });
  await client.yggdrasil.changes.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/update",
  ]);
});

test("yggdrasil.changes.withdraw", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"also":[{"step":"update_plan","who":[{"kind":"group"}]}],"approvals":[{"approved_at":"2024-03-15T10:30:45.123+02:00","approver_id":"00000000-0000-0000-0000-000000000000","approver_name":"sample","counts":false,"rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789,"subject_hash":"sample"}],"behind":true,"blockers":["sample"],"can_approve":[{"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":123456789,"subject_hash":"sample"}],"can_merge":true,"change":{"author_id":"00000000-0000-0000-0000-000000000000","base_sha":"sample","branch":"sample","contributors":["3fa85f64-5717-4562-b3fc-2c963f66afa6"],"created_at":"2023-12-31T23:59:59.999-05:30","head_sha":"sample","id":"00000000-0000-0000-0000-000000000000","kind":"revert","number":-2147483648,"product_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","slug":"sample","status":"merged","title":"sample","updated_at":"2023-12-31T23:59:59.999-05:30","why":"sample"},"deltas":[{"key":"sample","layer":"functional","op":"modify"}],"events":[{"actor_kind":"sample","at":"2024-03-15T10:30:45.123+02:00","data":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kind":"sample"}],"files":[{"content":"sample","path":"sample"}],"issues":["sample"],"next":{"step":"review_proposals","who":[{"kind":"user"}]},"runs":[{"attempt":2147483647,"change_id":"00000000-0000-0000-0000-000000000000","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","nothing_to_change":false,"owner_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rebased_over":-2147483648,"status":"succeeded","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":-9007199254740993,"tokens_out":-9007199254740993}],"scope":"contained"}',
  });
  await client.yggdrasil.changes.withdraw(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/withdraw",
  ]);
});
