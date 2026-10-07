// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("faker_get_field_types.list_data_containers_faker_field_types", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"category":"sample","description":"sample","field_type":"sample","name":"sample"}],"templates":[{"fields":[{"field_type":"sample","name":"sample","type_name":"sample"}],"name":"sample"}]}',
  });
  await client.fakerGetFieldTypes.listDataContainersFakerFieldTypes();
  assert.deepEqual(requests, ["GET /api/v1/data-containers/faker/field-types"]);
});
