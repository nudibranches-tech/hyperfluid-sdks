// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, AiEditRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("dev_workstations_ai.edit_dev_workstation", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"edited_code":"sample","model":"sample"}',
  });
  await client.devWorkstationsAi.editDevWorkstation(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AiEditRequestSerializer.parse(
      parseJson('{"instruction":"sample","selection":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai/edit",
  ]);
});
