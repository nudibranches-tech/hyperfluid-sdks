// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  EnableMcpServerBodySerializer,
  UpdateMcpServerBodySerializer,
  SetMcpCredentialBodySerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("tool_servers.servers.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"offered":[{"available":false,"certifications":[{"name":"sample","state":"ends_soon","valid_until":"sample"}],"credential_mode":"platform","display_name":"sample","entry":"sample","limits":{"argument_bytes":-9007199254740993,"call_duration_seconds":-2147483648,"in_flight_per_key":123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":-123456789,"result_bytes":-9007199254740993},"missing_certifications":["sample"],"run_by_platform":false,"suggested_name":"sample","suspended_by_platform":false,"tools":[{"effect":"write","name":"sample"}]}],"servers":[{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"credential_missing","tools_approved":9007199254740993,"tools_enabled":9007199254740993,"write_tools_enabled":9007199254740993}],"write_tools_allowed":false}',
  });
  await client.toolServers.servers.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers",
  ]);
});

test("tool_servers.servers.enable_mcp", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
  });
  await client.toolServers.servers.enableMcp(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    EnableMcpServerBodySerializer.parse(parseJson('{"entry":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers",
  ]);
});

test("tool_servers.servers.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
  });
  await client.toolServers.servers.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name",
  ]);
});

test("tool_servers.servers.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
  });
  await client.toolServers.servers.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    UpdateMcpServerBodySerializer.parse(
      parseJson('{"choices":{},"generation":9007199254740993}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name",
  ]);
});

test("tool_servers.servers.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.toolServers.servers.delete("3fa85f64-5717-4562-b3fc-2c963f66afa6", "name");
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name",
  ]);
});

test("tool_servers.servers.list_calls", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"calls":[{"at":"2023-12-31T23:59:59.999-05:30","call_id":"00000000-0000-0000-0000-000000000000","caller":{"id":"00000000-0000-0000-0000-000000000000","kind":"service_account"},"repeated":123456789,"state":"unknown"}],"complete_through":"2024-03-15T10:30:45.123+02:00","freshness":"late","since":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.toolServers.servers.listCalls(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/calls",
  ]);
});

test("tool_servers.servers.update_credential", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
  });
  await client.toolServers.servers.updateCredential(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name",
    SetMcpCredentialBodySerializer.parse(
      parseJson('{"target_generation":-9007199254740993,"token":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/credential",
  ]);
});

test("tool_servers.servers.delete_credential", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
  });
  await client.toolServers.servers.deleteCredential(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/credential",
  ]);
});

test("tool_servers.servers.resume", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
  });
  await client.toolServers.servers.resume("3fa85f64-5717-4562-b3fc-2c963f66afa6", "name");
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/resume",
  ]);
});

test("tool_servers.servers.suspend", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
  });
  await client.toolServers.servers.suspend(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "name"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/suspend",
  ]);
});
