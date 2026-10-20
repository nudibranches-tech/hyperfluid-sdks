// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  ApplyOntologyProposalRequestSerializer,
  AssistantRequestSerializer,
  GenerateOntologyRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("ontology.apply", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"link_types_created":-9007199254740993,"link_types_skipped":9007199254740993,"object_types_created":-9007199254740993,"object_types_skipped":9007199254740993,"properties_created":-9007199254740993,"properties_skipped":9007199254740993}',
  });
  await client.ontology.apply(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ApplyOntologyProposalRequestSerializer.parse(
      parseJson(
        '{"catalog":"sample","data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","proposal":{"object_types":[{"api_name":"sample","backing_table":"sample","display_name":"sample","primary_key_column":"sample","properties":[{"api_name":"sample","data_type":"sample","display_name":"sample","source_column":"sample"}]}]},"schema":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/apply",
  ]);
});

test("ontology.assistant", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"answer":"sample"}',
  });
  await client.ontology.assistant(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    AssistantRequestSerializer.parse(parseJson('{"question":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/assistant",
  ]);
});

test("ontology.generate", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"object_types":[{"api_name":"sample","backing_table":"sample","display_name":"sample","primary_key_column":"sample","properties":[{"api_name":"sample","data_type":"sample","display_name":"sample","source_column":"sample"}]}]}',
  });
  await client.ontology.generate(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    GenerateOntologyRequestSerializer.parse(
      parseJson('{"data_dock_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/generate",
  ]);
});
