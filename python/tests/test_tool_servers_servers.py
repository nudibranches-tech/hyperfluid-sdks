# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    EnableMcpServerBody,
    UpdateMcpServerBody,
    SetMcpCredentialBody,
)

from perseid_mock import call, decode, mock


class ToolServersServersTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"offered":[{"available":false,"certifications":[{"name":"sample","state":"ends_soon","valid_until":"sample"}],"credential_mode":"platform","display_name":"sample","entry":"sample","limits":{"argument_bytes":-9007199254740993,"call_duration_seconds":-2147483648,"in_flight_per_key":123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":-123456789,"result_bytes":-9007199254740993},"missing_certifications":["sample"],"run_by_platform":false,"suggested_name":"sample","suspended_by_platform":false,"tools":[{"effect":"write","name":"sample"}]}],"servers":[{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"credential_missing","tools_approved":9007199254740993,"tools_enabled":9007199254740993,"write_tools_enabled":9007199254740993}],"write_tools_allowed":false}',
        )
        call(
            client.tool_servers.servers.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers"
            ],
        )

    def test_enable_mcp(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
        )
        call(
            client.tool_servers.servers.enable_mcp,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(EnableMcpServerBody, '{"entry":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
        )
        call(
            client.tool_servers.servers.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
        )
        call(
            client.tool_servers.servers.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            body=decode(
                UpdateMcpServerBody, '{"choices":{},"generation":9007199254740993}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.tool_servers.servers.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name"
            ],
        )

    def test_list_calls(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"calls":[{"at":"2023-12-31T23:59:59.999-05:30","call_id":"00000000-0000-0000-0000-000000000000","caller":{"id":"00000000-0000-0000-0000-000000000000","kind":"service_account"},"repeated":123456789,"state":"unknown"}],"complete_through":"2024-03-15T10:30:45.123+02:00","freshness":"late","since":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.tool_servers.servers.list_calls,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/calls"
            ],
        )

    def test_update_credential(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
        )
        call(
            client.tool_servers.servers.update_credential,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            body=decode(
                SetMcpCredentialBody,
                '{"target_generation":-9007199254740993,"token":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/credential"
            ],
        )

    def test_delete_credential(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
        )
        call(
            client.tool_servers.servers.delete_credential,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/credential"
            ],
        )

    def test_resume(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
        )
        call(
            client.tool_servers.servers.resume,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/resume"
            ],
        )

    def test_suspend(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"all_approved_tools":false,"certifications":[{"name":"sample","state":"expired","valid_until":"sample"}],"credential":{"mode":"none","state":"ready"},"effective_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":-123456789,"in_flight_per_key":-123456789,"in_flight_per_organization":123456789,"in_flight_per_server":-123456789,"result_bytes":9007199254740993},"generation":9007199254740993,"platform_limits":{"argument_bytes":9007199254740993,"call_duration_seconds":2147483647,"in_flight_per_key":-123456789,"in_flight_per_organization":-2147483648,"in_flight_per_server":123456789,"result_bytes":-9007199254740993},"summary":{"display_name":"sample","entry":"sample","missing_certifications":["sample"],"name":"sample","reason":"sample","state":"invalid","tools_approved":9007199254740993,"tools_enabled":-9007199254740993,"write_tools_enabled":-9007199254740993},"tools":[{"approved":true,"blocked_by_write_rule":true,"enabled":true,"name":"sample"}],"write_tools_allowed":true}',
        )
        call(
            client.tool_servers.servers.suspend,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/suspend"
            ],
        )
