# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    CreateNextflowCrdRequestBody,
    PatchNextflowCrdRequestBody,
    LaunchNextflowRunRequestBody,
)

from perseid_mock import call, decode, mock


class NextflowTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"accepts_runs":false,"created_at":"2024-03-15T10:30:45.123+02:00","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","run_counts":{"active":-9007199254740993,"total":-9007199254740993},"slug":"sample","status":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}]',
        )
        call(
            client.nextflow.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows"
            ],
        )

    def test_create_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"accepts_runs":false,"created_at":"2024-03-15T10:30:45.123+02:00","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","run_counts":{"active":-9007199254740993,"total":-9007199254740993},"slug":"sample","status":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.nextflow.create_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(CreateNextflowCrdRequestBody, '{"name":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/crd"
            ],
        )

    def test_list_defaults(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"head_cpu":"sample","head_memory":"sample","max_buckets":-2147483648,"max_config_bytes":123456789,"max_params_bytes":-2147483648,"max_run_name_len":2147483647,"nextflow_version":"sample","run_timeout_minutes":123456789,"task_cpu":"sample","task_max_pods":2147483647,"task_memory":"sample","work_volume_size":"sample"}',
        )
        call(
            client.nextflow.list_defaults,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/defaults"
            ],
        )

    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"accepts_runs":false,"created_at":"2024-03-15T10:30:45.123+02:00","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","organization_id":"00000000-0000-0000-0000-000000000000","run_counts":{"active":-9007199254740993,"total":-9007199254740993},"slug":"sample","status":"sample","tags":["sample"],"updated_at":"2023-12-31T23:59:59.999-05:30"}',
        )
        call(
            client.nextflow.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_retrieve_crd(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"buckets":["sample"],"config":"sample","status":{"granted_buckets":["sample"],"phase":"sample","spec_observed":true,"unresolved_allowlists":["sample"]}}',
        )
        call(
            client.nextflow.retrieve_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_delete_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.nextflow.delete_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_update_crd(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.nextflow.update_crd,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PatchNextflowCrdRequestBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"
            ],
        )

    def test_list_runs(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","nextflow_id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","pipeline":"sample","profiles":["sample"],"status":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}]',
        )
        call(
            client.nextflow.list_runs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs"
            ],
        )

    def test_create_run(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","nextflow_id":"00000000-0000-0000-0000-000000000000","organization_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","pipeline":"sample","profiles":["sample"],"status":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.nextflow.create_run,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(LaunchNextflowRunRequestBody, '{"pipeline":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs"
            ],
        )

    def test_retrieve_run(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","name":"sample","nextflow_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","organization_id":"00000000-0000-0000-0000-000000000000","pipeline":"sample","profiles":["sample"],"status":"sample","updated_at":"2024-03-15T10:30:45.123+02:00"}',
        )
        call(
            client.nextflow.retrieve_run,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_delete_run(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.nextflow.delete_run,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6"
            ],
        )

    def test_cancel_run(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.nextflow.cancel_run,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/cancel"
            ],
        )

    def test_list_run_logs(self) -> None:
        client, requests = mock(200, "text/event-stream", "data: sample\n\n")
        for _ in call(
            client.nextflow.list_run_logs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        ):
            pass
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/logs"
            ],
        )

    def test_list_run_tasks(self) -> None:
        client, requests = mock(
            200, "application/json", '[{"name":"sample","phase":"sample"}]'
        )
        call(
            client.nextflow.list_run_tasks,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/tasks"
            ],
        )

    def test_list_run_task_logs(self) -> None:
        client, requests = mock(200, "text/event-stream", "data: sample\n\n")
        for _ in call(
            client.nextflow.list_run_task_logs,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "pod_name",
        ):
            pass
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/nextflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/tasks/pod_name/logs"
            ],
        )
