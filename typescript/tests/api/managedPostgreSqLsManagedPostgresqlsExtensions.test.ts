// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  SetManagedPostgresqlExtensionsRequestBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("managed_postgre_sq_ls.managed_postgresqls.extensions.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"engine":"sample","extensions":[{"available":false,"category":"sample","depends_on":["sample"],"description":"sample","name":"sample","network_egress":true,"requires_restart":true}],"uncatalogued":[{"name":"sample","phase":"absent"}]}',
  });
  await client.managedPostgreSqLs.managedPostgresqls.extensions.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/extensions",
  ]);
});

test("managed_postgre_sq_ls.managed_postgresqls.extensions.update", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.managedPostgreSqLs.managedPostgresqls.extensions.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    SetManagedPostgresqlExtensionsRequestBodySerializer.parse(
      parseJson('{"extensions":[{"name":"sample"}]}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/managed-postgresqls/3fa85f64-5717-4562-b3fc-2c963f66afa6/extensions",
  ]);
});
