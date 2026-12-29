// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("tool_servers.retrieve_organization_mcp_gateway_usage", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"bucket_seconds":-9007199254740993,"callers":[{"caller":{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"service_account"},"counts":{"calls":9007199254740993,"failed":9007199254740993,"refused":-9007199254740993,"succeeded":-9007199254740993,"unknown":9007199254740993}}],"coverage":{"counted_from":"2024-03-15T10:30:45.123+02:00","counted_through":"2023-12-31T23:59:59.999-05:30","freshness":"current"},"from":"2024-03-15T10:30:45.123+02:00","more_callers":false,"more_tools":true,"series":[{"counts":{"calls":9007199254740993,"failed":9007199254740993,"refused":-9007199254740993,"succeeded":9007199254740993,"unknown":-9007199254740993},"start":"2024-03-15T10:30:45.123+02:00"}],"servers":[{"counts":{"calls":9007199254740993,"failed":9007199254740993,"refused":9007199254740993,"succeeded":9007199254740993,"unknown":9007199254740993}}],"to":"2023-12-31T23:59:59.999-05:30","tools":[{"counts":{"calls":9007199254740993,"failed":9007199254740993,"refused":-9007199254740993,"succeeded":9007199254740993,"unknown":-9007199254740993}}],"totals":{"calls":9007199254740993,"failed":9007199254740993,"refused":-9007199254740993,"succeeded":9007199254740993,"unknown":9007199254740993}}',
  });
  await client.toolServers.retrieveOrganizationMcpGatewayUsage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/usage",
  ]);
});
