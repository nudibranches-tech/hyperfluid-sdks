# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import CreateNodeRequest, CreateStreamRequest, UpdateNodeRequest

from perseid_mock import call, decode, mock


class YggdrasilNodesTest(unittest.TestCase):
    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"group","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":123456789,"steward_required":false,"updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.yggdrasil.nodes.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateNodeRequest, '{"kind":"product","name":"sample","slug":"sample"}'
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes"
            ],
        )

    def test_stream(self) -> None:
        client, requests = mock(
            200,
            "text/event-stream",
            'data: {"type":"steps","steps":["repository"]}\n\n',
        )
        for _ in call(
            client.yggdrasil.nodes.stream,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateStreamRequest,
                '{"node":{"kind":"part","name":"sample","slug":"sample"}}',
            ),
        ):
            pass
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/stream"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"children":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":-2147483648,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}],"needs_owner":true,"needs_steward":false,"node":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":-123456789,"steward_required":true,"updated_at":"2023-12-31T23:59:59.999-05:30"},"path":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"group","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":2147483647,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
        )
        call(
            client.yggdrasil.nodes.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.yggdrasil.nodes.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"children":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":-2147483648,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}],"needs_owner":true,"needs_steward":false,"node":{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"00000000-0000-0000-0000-000000000000","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"part","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":-123456789,"steward_required":true,"updated_at":"2023-12-31T23:59:59.999-05:30"},"path":[{"created_at":"2023-12-31T23:59:59.999-05:30","created_by":"3fa85f64-5717-4562-b3fc-2c963f66afa6","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"group","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","slug":"sample","spec_version":2147483647,"steward_required":false,"updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
        )
        call(
            client.yggdrasil.nodes.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateNodeRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )
