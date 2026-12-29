# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class FlinkJobsTest(unittest.TestCase):
    def test_retrieve_flink_deployment_job(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"job_id":"sample","name":"sample","state":"sample","tasks":{"canceled":9007199254740993,"failed":9007199254740993,"finished":9007199254740993,"running":9007199254740993,"total":9007199254740993}}',
        )
        call(
            client.flink_jobs.retrieve_flink_deployment_job,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            ["GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job"],
        )

    def test_list_flink_deployment_job_checkpoints(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"counts":{"completed":-9007199254740993,"failed":-9007199254740993,"in_progress":9007199254740993,"restored":9007199254740993,"total":-9007199254740993},"history":[{"id":-9007199254740993,"is_savepoint":true,"status":"sample"}]}',
        )
        call(
            client.flink_jobs.list_flink_deployment_job_checkpoints,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job/checkpoints"
            ],
        )

    def test_retrieve_flink_deployment_job_graph(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"edges":[{"ship_strategy":"sample","source":"sample","target":"sample"}],"vertices":[{"id":"sample","name":"sample","parallelism":9007199254740993,"records_in":9007199254740993,"records_out":9007199254740993,"status":"sample"}]}',
        )
        call(
            client.flink_jobs.retrieve_flink_deployment_job_graph,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job/graph"
            ],
        )
