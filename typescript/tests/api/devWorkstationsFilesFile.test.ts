// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  WriteFileRequestSerializer,
  MoveWorkstationPathRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_files.file.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"hash":"sample"}',
  });
  await client.devWorkstationsFiles.file.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    WriteFileRequestSerializer.parse(parseJson('{"content":"sample","path":"sample"}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/file",
  ]);
});

test("dev_workstations_files.file.move", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsFiles.file.move(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    MoveWorkstationPathRequestSerializer.parse(
      parseJson('{"from":"sample","to":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/file/move",
  ]);
});
