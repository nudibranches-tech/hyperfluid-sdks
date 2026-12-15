// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  InstructRequestSerializer,
  ChooseRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.changes.instructions.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"at":"2024-03-15T10:30:45.123+02:00","choices":[{"approvals":[{"approver":{"type":"group","group_id":"00000000-0000-0000-0000-000000000000"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"00000000-0000-0000-0000-000000000000","rule_version":-123456789}],"label":"sample","later":true,"needs":[{"kind":"secret"}],"verdict":["sample"]}],"dropped":2147483647,"kept":["sample"],"pending":true,"proposed":[{"capability":"sample","kind":"sample","op":"sample"}],"state":"failed"}]',
  });
  await client.yggdrasil.changes.instructions.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions",
  ]);
});

test("yggdrasil.changes.instructions.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"at":"2024-03-15T10:30:45.123+02:00","by":"00000000-0000-0000-0000-000000000000","change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","choices":[{"approvals":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":2147483647}],"label":"sample","later":true,"needs":[{"kind":"secret"}],"verdict":["sample"]}],"edits":-123456789,"id":"00000000-0000-0000-0000-000000000000","state":"needs_choice","task_keys":["sample"],"text":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.yggdrasil.changes.instructions.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    InstructRequestSerializer.parse(parseJson('{"text":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions",
  ]);
});

test("yggdrasil.changes.instructions.choose", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"at":"2024-03-15T10:30:45.123+02:00","by":"00000000-0000-0000-0000-000000000000","change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","choices":[{"approvals":[{"approver":{"type":"group","group_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"},"fact":{"condition":{"type":"external"},"items":["sample"]},"reason":"sample","rule_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","rule_version":2147483647}],"label":"sample","later":true,"needs":[{"kind":"secret"}],"verdict":["sample"]}],"edits":-123456789,"id":"00000000-0000-0000-0000-000000000000","state":"needs_choice","task_keys":["sample"],"text":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.yggdrasil.changes.instructions.choose(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ChooseRequestSerializer.parse(parseJson('{"choice":-2147483648}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/instructions/3fa85f64-5717-4562-b3fc-2c963f66afa6/choose",
  ]);
});
