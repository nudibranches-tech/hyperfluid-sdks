# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    RestoreFlinkHfDeploymentRequest,
    TriggerFlinkHfSavepointRequest,
)

from perseid_mock import call, decode, mock


class FlinkSavepointsTest(unittest.TestCase):
    def test_restore_flink_deployment(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","mode":"application","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"sample","ram_mib":-9007199254740993,"spec":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"updated_at":"2023-12-31T23:59:59.999-05:30","vcpu_millis":-9007199254740993}',
        )
        call(
            client.flink_savepoints.restore_flink_deployment,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                RestoreFlinkHfDeploymentRequest,
                '{"savepoint_id":"00000000-0000-0000-0000-000000000000"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/restore"
            ],
        )

    def test_list_flink_deployment_savepoints(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","deployment_name":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","phase":"sample","trigger":"upgrade","updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(
            client.flink_savepoints.list_flink_deployment_savepoints,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/savepoints"
            ],
        )

    def test_create_flink_deployment_savepoint(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","deployment_name":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"sample","trigger":"manual","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.flink_savepoints.create_flink_deployment_savepoint,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(TriggerFlinkHfSavepointRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/savepoints"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.flink_savepoints.delete, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        )
        self.assertEqual(
            requests,
            ["DELETE /api/v1/flink-savepoints/3fa85f64-5717-4562-b3fc-2c963f66afa6"],
        )
