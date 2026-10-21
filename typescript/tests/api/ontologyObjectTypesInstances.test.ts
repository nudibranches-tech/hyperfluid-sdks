// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("ontology.object_types.instances.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"has_more":false,"instances":[{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}],"limit":-9007199254740993,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","offset":-9007199254740993}',
  });
  await client.ontology.objectTypes.instances.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances",
  ]);
});

test("ontology.object_types.instances.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
  });
  await client.ontology.objectTypes.instances.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "primary_key"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances/primary_key",
  ]);
});

test("ontology.object_types.instances.retrieve_link", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"has_more":false,"instances":[{"primary_key":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"properties":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}],"limit":-9007199254740993,"object_type_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","offset":-9007199254740993}',
  });
  await client.ontology.objectTypes.instances.retrieveLink(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "primary_key",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances/primary_key/links/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
