// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, DigestSignaturesRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("image_trust.create_digest", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"signatures":[{"digest":"sample","signed":false,"signers":["sample"]}]}',
  });
  await client.imageTrust.createDigest(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    DigestSignaturesRequestSerializer.parse(parseJson('{"digests":["sample"]}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/image-trust/digests",
  ]);
});
