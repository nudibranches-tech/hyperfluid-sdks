// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, DecisionRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("decisions.decide_model_serving", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"answers":[{"index":-2147483648,"options":[{"label":"sample","probability":12345.6789012345}],"type":"score"}],"id":"sample","model":"sample","object":"sample","usage":{"decisions":2147483647,"prompt_tokens":-9007199254740993}}',
  });
  await client.decisions.decideModelServing(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    DecisionRequestSerializer.parse(
      parseJson('{"questions":[{"question":"sample","type":"noul"}],"state":"sample"}')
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
    body: '{"answers":[{"index":-2147483648,"options":[{"label":"sample","probability":12345.6789012345}],"type":"score"}],"id":"sample","model":"sample","object":"sample","usage":{"decisions":2147483647,"prompt_tokens":-9007199254740993}}',
  });
  await client.decisions.decideSharedModel(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    DecisionRequestSerializer.parse(
      parseJson('{"questions":[{"question":"sample","type":"noul"}],"state":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/shared-models/name/decisions",
  ]);
});
