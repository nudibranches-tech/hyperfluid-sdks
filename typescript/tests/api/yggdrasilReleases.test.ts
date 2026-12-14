// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  ApproveChangeRequestSerializer,
  SignOffRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.releases.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"describe","number":123456789,"title":"sample"}],"check_plans":[{"example":"sample","state":"unwritten","steps":[{"expect_status":-2147483648,"method":"sample","path":"sample"}]}],"checks":[{"content":"sample","path":"sample"}],"contributors":["00000000-0000-0000-0000-000000000000"],"digests":{"alpha":"sample"},"examples":["sample"],"next":{"step":"write_needs","who":[{"kind":"user"}]},"pins":[{"action":"return","at":"2024-03-15T10:30:45.123+02:00","environment":"staging","id":"00000000-0000-0000-0000-000000000000","release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}],"release":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","patch":-123456789,"spec_version":123456789,"stage":"signed_off","status":"running"},"unreviewed_commits":[{"from":"sample","to":"sample"}]}',
  });
  await client.yggdrasil.releases.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("yggdrasil.releases.approve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"can_approve":["00000000-0000-0000-0000-000000000000"],"facts":{"models":[{"external":true,"resource":"sample"}],"monthly_credits":-9007199254740993,"resources":[{"id":"sample","kind":"model"}]},"needed":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}],"partial":true,"rules":[{"rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":-123456789}],"subject_hash":"sample","unmet":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}]}',
  });
  await client.yggdrasil.releases.approve(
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
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6/approvals",
  ]);
});

test("yggdrasil.releases.list_rules", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"can_approve":["00000000-0000-0000-0000-000000000000"],"facts":{"models":[{"external":true,"resource":"sample"}],"monthly_credits":-9007199254740993,"resources":[{"id":"sample","kind":"model"}]},"needed":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}],"partial":true,"rules":[{"rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":-123456789}],"subject_hash":"sample","unmet":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}]}',
  });
  await client.yggdrasil.releases.listRules(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6/rules",
  ]);
});

test("yggdrasil.releases.sign_off", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"changes":[{"author_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","kind":"describe","number":123456789,"title":"sample"}],"check_plans":[{"example":"sample","state":"unwritten","steps":[{"expect_status":-2147483648,"method":"sample","path":"sample"}]}],"checks":[{"content":"sample","path":"sample"}],"contributors":["00000000-0000-0000-0000-000000000000"],"digests":{"alpha":"sample"},"examples":["sample"],"next":{"step":"write_needs","who":[{"kind":"user"}]},"pins":[{"action":"return","at":"2024-03-15T10:30:45.123+02:00","environment":"staging","id":"00000000-0000-0000-0000-000000000000","release_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}],"release":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","patch":-123456789,"spec_version":123456789,"stage":"signed_off","status":"running"},"unreviewed_commits":[{"from":"sample","to":"sample"}]}',
  });
  await client.yggdrasil.releases.signOff(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SignOffRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/releases/3fa85f64-5717-4562-b3fc-2c963f66afa6/sign-off",
  ]);
});
