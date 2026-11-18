# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class PipelinesRunsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"runs":[{"average_step_duration_millis":-9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","failures":9007199254740993,"files_processed":9007199254740993,"files_scanned":-9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_heartbeat_at":"2023-12-31T23:59:59.999-05:30","organization_id":"00000000-0000-0000-0000-000000000000","pipeline_id":"00000000-0000-0000-0000-000000000000","run_duration_millis":-9007199254740993,"status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}]}',
        )
        call(
            client.pipelines.runs.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/pipelines/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"run":{"average_step_duration_millis":-9007199254740993,"created_at":"2023-12-31T23:59:59.999-05:30","failures":9007199254740993,"files_processed":9007199254740993,"files_scanned":-9007199254740993,"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","last_heartbeat_at":"2023-12-31T23:59:59.999-05:30","organization_id":"00000000-0000-0000-0000-000000000000","pipeline_id":"00000000-0000-0000-0000-000000000000","run_duration_millis":-9007199254740993,"status":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}}',
        )
        call(
            client.pipelines.runs.retrieve,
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

    def test_list_logs(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"end":-9007199254740993,"entries":[{"message":"sample","ts":"sample"}],"histogram":[{"count":9007199254740993,"ts":-9007199254740993}],"limit":123456789,"range":"30m","resource_id":"sample","resource_type":"sample","sources":[{"hits":-9007199254740993}],"start":9007199254740993,"truncated":false}',
        )
        call(
            client.pipelines.runs.list_logs,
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
