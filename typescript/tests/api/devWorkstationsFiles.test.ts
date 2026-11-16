// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CreateFolderRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_files.create_folder", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.devWorkstationsFiles.createFolder(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateFolderRequestSerializer.parse(parseJson('{"path":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/folder",
  ]);
});
