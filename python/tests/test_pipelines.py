# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    TestImapConnectionRequest,
    UpdatePipelineRequest,
    UpdatePipelineConfigRequest,
    CountRefRequest,
    UpdateRefRequest,
    CreatePipelineRequestV2,
)

from perseid_mock import call, decode, mock


class PipelinesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","org_id":"00000000-0000-0000-0000-000000000000","status":true,"suspended":true,"type":"sample"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
        )
        call(client.pipelines.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines"
            ],
        )

    def test_get_pipelines_stats(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"active":-9007199254740993,"by_type":[{"count":-9007199254740993,"type":"sample"}],"recent":[{"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","org_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":false,"suspended":false,"type":"sample"}],"suspended":9007199254740993,"total":-9007199254740993}',
        )
        call(
            client.pipelines.get_pipelines_stats,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/stats"
            ],
        )

    def test_test_imap_connection(self) -> None:
        client, requests = mock(
            200, "application/json", '{"message":"sample","success":true}'
        )
        call(
            client.pipelines.test_imap_connection,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                TestImapConnectionRequest,
                '{"folder":"sample","host":"sample","port":2147483647,"username":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/test-imap-connection"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","groups":[{"fields":[{"copyable":false,"label":"sample","sensitive":false,"value":"sample"}],"title":"sample"}],"harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","schedule":"sample","status":true,"suspended":false,"type":"sample"}',
        )
        call(
            client.pipelines.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.pipelines.delete,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.pipelines.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(UpdatePipelineRequest, '{"suspend":true}'),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_update_config(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.pipelines.update_config,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                UpdatePipelineConfigRequest,
                '{"type":"share_point","bucket_name":"sample","source":{"client_id":"sample","site_url":"sample","tenant_id":"sample"}}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/config"
            ],
        )

    def test_refresh_credentials(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"pipeline_id":"00000000-0000-0000-0000-000000000000","refreshed_at":"2024-03-15T10:30:45.123+02:00","sources":["sample"]}',
        )
        call(
            client.pipelines.refresh_credentials,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/refresh-credentials"
            ],
        )

    def test_count_pipeline_refs(self) -> None:
        client, requests = mock(200, "text/plain", "sample")
        call(
            client.pipelines.count_pipeline_refs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/refs"
            ],
        )

    def test_resume(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.pipelines.resume,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/resume"
            ],
        )

    def test_list_runs(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"runs":[{"average_step_duration_millis":-9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","failures":9007199254740993,"files_processed":9007199254740993,"files_scanned":-9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_heartbeat_at":"2023-12-31T23:59:59.999-05:30","organization_id":"00000000-0000-0000-0000-000000000000","pipeline_id":"00000000-0000-0000-0000-000000000000","run_duration_millis":-9007199254740993,"status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
        )
        call(
            client.pipelines.list_runs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs"
            ],
        )

    def test_retrieve_run(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"run":{"average_step_duration_millis":-9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","failures":9007199254740993,"files_processed":9007199254740993,"files_scanned":-9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_heartbeat_at":"2023-12-31T23:59:59.999-05:30","organization_id":"00000000-0000-0000-0000-000000000000","pipeline_id":"00000000-0000-0000-0000-000000000000","run_duration_millis":-9007199254740993,"status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}}',
        )
        call(
            client.pipelines.retrieve_run,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_list_run_logs(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"1h","resource_id":"sample","resource_type":"sample","sources":[{"hits":9007199254740993}],"start":-9007199254740993,"truncated":true}',
        )
        call(
            client.pipelines.list_run_logs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"
            ],
        )

    def test_get_pipeline_stats(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"completed_runs":-9007199254740993,"failed_runs":9007199254740993,"total_failures":9007199254740993,"total_runs":-9007199254740993}',
        )
        call(
            client.pipelines.get_pipeline_stats,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/stats"
            ],
        )

    def test_suspend(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.pipelines.suspend,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/suspend"
            ],
        )

    def test_trigger(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.pipelines.trigger,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/trigger"
            ],
        )

    def test_count_refs(self) -> None:
        client, requests = mock(200, "text/plain", "sample")
        call(client.pipelines.count_refs, body=decode(CountRefRequest, "{}"))
        self.assertEqual(requests, ["GET /api/v1/refs/count"])

    def test_list_refs_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"attempts":-9007199254740993,"created_at":"2024-03-15T10:30:45.123+02:00","key":"sample","pipeline_checksum":"sample","pipeline_id":"00000000-0000-0000-0000-000000000000","status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(client.pipelines.list_refs_list)
        self.assertEqual(requests, ["GET /api/v1/refs/list"])

    def test_update_ref(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"attempts":-9007199254740993,"created_at":"2024-03-15T10:30:45.123+02:00","key":"sample","pipeline_checksum":"sample","pipeline_id":"00000000-0000-0000-0000-000000000000","status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.pipelines.update_ref,
            "key",
            body=decode(
                UpdateRefRequest,
                '{"attempts":-9007199254740993,"key":"sample","pipeline_checksum":"sample","pipeline_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","status":"skipped"}',
            ),
        )
        self.assertEqual(requests, ["PUT /api/v1/refs/key"])

    def test_create(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","org_id":"00000000-0000-0000-0000-000000000000","status":true,"suspended":false,"type":"sample"}',
        )
        call(
            client.pipelines.create,
            body=decode(
                CreatePipelineRequestV2,
                '{"type":"file_sorter","classification":{"labels":[{"type":"static","description":"sample","id":"sample"}],"model_name":"sample"},"destination":{},"metadata_storage":{"data_container_id":"00000000-0000-0000-0000-000000000000","schema_name":"sample","table_name":"sample"},"pipeline":{"harbor_id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_slug":"sample"},"routing":{},"source":{"type":"data_container","data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}}',
            ),
        )
        self.assertEqual(requests, ["POST /api/v2/pipelines"])
