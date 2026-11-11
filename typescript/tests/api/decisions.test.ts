// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, SystemOneRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("decisions.decide_model_serving", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"answers":{"alpha":{"type":"choice","choice":"sample","confidence":0.1,"probabilities":{"alpha":0.1}}},"model":"sample","usage":{"input_tokens":-9007199254740993,"output_tokens":-9007199254740993}}',
  });
  await client.decisions.decideModelServing(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    SystemOneRequestSerializer.parse(
      parseJson(
        '{"questions":{"alpha":{"type":"choice"}},"state":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/model-servings/name/decisions",
  ]);
});

test("decisions.decide_shared_model", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"answers":{"alpha":{"type":"choice","choice":"sample","confidence":0.1,"probabilities":{"alpha":0.1}}},"model":"sample","usage":{"input_tokens":-9007199254740993,"output_tokens":-9007199254740993}}',
  });
  await client.decisions.decideSharedModel(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    SystemOneRequestSerializer.parse(
      parseJson(
        '{"questions":{"alpha":{"type":"choice"}},"state":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/shared-models/name/decisions",
  ]);
});
