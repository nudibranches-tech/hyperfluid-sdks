# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import AcknowledgeDirectAccessChangeBody

from perseid_mock import call, decode, mock


class AccessRequestsAccessDirectChangesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"changes":[{"actor_unknown":true,"change":"sample","created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","untrusted_text":{}}],"unacknowledged":-2147483648}',
        )
        call(
            client.access_requests.access.direct_changes.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/direct-changes"
            ],
        )

    def test_acknowledge(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"actor_unknown":false,"change":"sample","created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","untrusted_text":{}}',
        )
        call(
            client.access_requests.access.direct_changes.acknowledge,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AcknowledgeDirectAccessChangeBody, '{"note":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/direct-changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/acknowledge"
            ],
        )
