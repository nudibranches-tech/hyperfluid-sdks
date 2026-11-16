# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import AiAgentChannelLimitsDto

from perseid_mock import call, decode, mock


class AiAgentsChannelLimitsTest(unittest.TestCase):
    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allow_platform_tools":false,"discord":{"state":{"configured":false,"settled":false}},"matrix":{"relogin_pending":false,"relogin_required":true,"state":{"configured":false,"settled":false}},"slack":{"state":{"configured":false,"settled":true}}}',
        )
        call(
            client.ai_agents.channel_limits.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AiAgentChannelLimitsDto, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channel-limits"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"allow_platform_tools":false,"discord":{"state":{"configured":false,"settled":false}},"matrix":{"relogin_pending":false,"relogin_required":true,"state":{"configured":false,"settled":false}},"slack":{"state":{"configured":false,"settled":true}}}',
        )
        call(
            client.ai_agents.channel_limits.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channel-limits"
            ],
        )
