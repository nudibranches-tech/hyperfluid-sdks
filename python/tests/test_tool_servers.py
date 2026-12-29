# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class ToolServersTest(unittest.TestCase):
    def test_retrieve_organization_mcp_gateway_usage(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bucket_seconds":-9007199254740993,"callers":[{"caller":{"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"service_account"},"counts":{"calls":9007199254740993,"failed":9007199254740993,"refused":-9007199254740993,"succeeded":-9007199254740993,"unknown":9007199254740993}}],"coverage":{"counted_from":"2024-03-15T10:30:45.123+02:00","counted_through":"2023-12-31T23:59:59.999-05:30","freshness":"current"},"from":"2024-03-15T10:30:45.123+02:00","more_callers":false,"more_tools":true,"series":[{"counts":{"calls":9007199254740993,"failed":9007199254740993,"refused":-9007199254740993,"succeeded":9007199254740993,"unknown":-9007199254740993},"start":"2024-03-15T10:30:45.123+02:00"}],"servers":[{"counts":{"calls":9007199254740993,"failed":9007199254740993,"refused":9007199254740993,"succeeded":9007199254740993,"unknown":9007199254740993}}],"to":"2023-12-31T23:59:59.999-05:30","tools":[{"counts":{"calls":9007199254740993,"failed":9007199254740993,"refused":-9007199254740993,"succeeded":9007199254740993,"unknown":-9007199254740993}}],"totals":{"calls":9007199254740993,"failed":9007199254740993,"refused":-9007199254740993,"succeeded":9007199254740993,"unknown":9007199254740993}}',
        )
        call(
            client.tool_servers.retrieve_organization_mcp_gateway_usage,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/usage"
            ],
        )
