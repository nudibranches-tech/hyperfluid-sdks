# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import DeployFlinkSqlJobRequest

from perseid_mock import call, decode, mock


class FlinkSqlTest(unittest.TestCase):
    def test_list_flink_deployment_sql_catalogs(self) -> None:
        client, requests = mock(200, "application/json", '{"catalogs":["sample"]}')
        call(
            client.flink_sql.list_flink_deployment_sql_catalogs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/catalogs"
            ],
        )

    def test_sql_deploy_flink_deployment(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","mode":"application","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","phase":"sample","ram_mib":-9007199254740993,"spec":{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}},"updated_at":"2023-12-31T23:59:59.999-05:30","vcpu_millis":-9007199254740993}',
        )
        call(
            client.flink_sql.sql_deploy_flink_deployment,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                DeployFlinkSqlJobRequest,
                '{"name":"sample","parallelism":123456789,"statement":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/sql/deploy"
            ],
        )
