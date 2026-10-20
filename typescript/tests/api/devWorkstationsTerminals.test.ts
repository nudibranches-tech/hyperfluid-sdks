// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, RenameTerminalRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations.terminals.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '["sample"]',
  });
  await client.devWorkstations.terminals.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals",
  ]);
});

test("dev_workstations.terminals.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstations.terminals.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name",
  ]);
});

test("dev_workstations.terminals.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '["sample"]',
  });
  await client.devWorkstations.terminals.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    RenameTerminalRequestSerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "PATCH /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name",
  ]);
});
