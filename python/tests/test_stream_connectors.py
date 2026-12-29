# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateStreamConnectorRequest,
    UpdateStreamConnectorRequest,
    StreamConnectorActionRequest,
)

from perseid_mock import call, decode, mock


class StreamConnectorsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":-2147483648,"state":"sample"}],"updated_at":"2024-03-15T10:30:45.123+02:00"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.stream_connectors.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors"
            ],
        )

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":2147483647,"state":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.stream_connectors.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                CreateStreamConnectorRequest,
                '{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors"
            ],
        )

    def test_list_catalog(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"config_schema":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"default_tasks_max":123456789,"direction":"sink","display_name":"sample","external_endpoint":false,"kind":"sample","license":"sample","max_tasks_max":123456789,"plugin_version":"sample"}]',
        )
        call(
            client.stream_connectors.list_catalog,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/stream-connectors/catalog"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":2147483647,"state":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.stream_connectors.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.stream_connectors.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["DELETE /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":2147483647,"state":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.stream_connectors.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdateStreamConnectorRequest, "{}"),
        )
        self.assertEqual(
            requests,
            ["PATCH /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )

    def test_create_action(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"config":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","has_credentials":false,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"00000000-0000-0000-0000-000000000000","kind":"sample","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","tasks":[{"id":2147483647,"state":"sample"}],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.stream_connectors.create_action,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(StreamConnectorActionRequest, '{"action":"pause"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/stream-connectors/3fa85f64-5717-4562-b3fc-2c963f66afa6/actions"
            ],
        )
