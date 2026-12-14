// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  DropDescribeRequestSerializer,
  KeepDescribeRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("yggdrasil.changes.describe.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"assistant":{"state":"reading"},"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","counts":{"dropped":123456789,"from_files":-2147483648,"kept":123456789,"proposed":-123456789},"crawl":{"state":"captured"},"rows":[{"area":"interfaces","by_ai":false,"id":"sample","origin":{"source":"assistant"},"proposal":{"type":"item","edit":{"capability":"sample","kind":"journey","op":"modify"}},"status":"dropped","title":"sample"}]}',
  });
  await client.yggdrasil.changes.describe.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe",
  ]);
});

test("yggdrasil.changes.describe.assistant", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"assistant":{"state":"reading"},"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","counts":{"dropped":123456789,"from_files":-2147483648,"kept":123456789,"proposed":-123456789},"crawl":{"state":"captured"},"rows":[{"area":"interfaces","by_ai":false,"id":"sample","origin":{"source":"assistant"},"proposal":{"type":"item","edit":{"capability":"sample","kind":"journey","op":"modify"}},"status":"dropped","title":"sample"}]}',
  });
  await client.yggdrasil.changes.describe.assistant(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/assistant",
  ]);
});

test("yggdrasil.changes.describe.drop", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"assistant":{"state":"reading"},"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","counts":{"dropped":123456789,"from_files":-2147483648,"kept":123456789,"proposed":-123456789},"crawl":{"state":"captured"},"rows":[{"area":"interfaces","by_ai":false,"id":"sample","origin":{"source":"assistant"},"proposal":{"type":"item","edit":{"capability":"sample","kind":"journey","op":"modify"}},"status":"dropped","title":"sample"}]}',
  });
  await client.yggdrasil.changes.describe.drop(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    DropDescribeRequestSerializer.parse(parseJson('{"ids":["sample"]}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/drop",
  ]);
});

test("yggdrasil.changes.describe.keep", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"assistant":{"state":"reading"},"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","counts":{"dropped":123456789,"from_files":-2147483648,"kept":123456789,"proposed":-123456789},"crawl":{"state":"captured"},"rows":[{"area":"interfaces","by_ai":false,"id":"sample","origin":{"source":"assistant"},"proposal":{"type":"item","edit":{"capability":"sample","kind":"journey","op":"modify"}},"status":"dropped","title":"sample"}]}',
  });
  await client.yggdrasil.changes.describe.keep(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    KeepDescribeRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/keep",
  ]);
});
