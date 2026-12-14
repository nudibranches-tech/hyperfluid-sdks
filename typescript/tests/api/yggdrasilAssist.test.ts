// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  DraftQuestionRequestSerializer,
  DraftRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.assist.create_answer", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"answer":"sample"}',
  });
  await client.yggdrasil.assist.createAnswer(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    DraftQuestionRequestSerializer.parse(
      parseJson('{"question":"sample","sentence":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/assist/answers",
  ]);
});

test("yggdrasil.assist.create_draft", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "text/event-stream",
    body: 'data: {"type":"capability","purpose":"sample","slug":"sample","title":"sample"}\n\n',
  });
  for await (const event of await client.yggdrasil.assist.createDraft(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    DraftRequestSerializer.parse(parseJson('{"sentence":"sample"}'))
  )) {
    void event;
  }
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/assist/drafts",
  ]);
});
