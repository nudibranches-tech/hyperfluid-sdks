# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import LiftAgentVerdictBody

from perseid_mock import call, decode, mock


class AgentVerdictsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"active":false,"created_at":"2024-03-15T10:30:45.123+02:00","evidence":{"rule":"looping_agent","count":123456789,"fingerprint":"sample","threshold":-123456789,"window_end":"2024-03-15T10:30:45.123+02:00","window_start":"2023-12-31T23:59:59.999-05:30"},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","rule":"looping_agent","service_account_id":"00000000-0000-0000-0000-000000000000"}]',
        )
        call(client.agent_verdicts.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent-verdicts"
            ],
        )

    def test_lift(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"active":false,"created_at":"2024-03-15T10:30:45.123+02:00","evidence":{"rule":"looping_agent","count":123456789,"fingerprint":"sample","threshold":-123456789,"window_end":"2024-03-15T10:30:45.123+02:00","window_start":"2023-12-31T23:59:59.999-05:30"},"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","rule":"looping_agent","service_account_id":"00000000-0000-0000-0000-000000000000"}',
        )
        call(
            client.agent_verdicts.lift,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(LiftAgentVerdictBody, '{"reason":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent-verdicts/3fa85f64-5717-4562-b3fc-2c963f66afa6/lift"
            ],
        )
