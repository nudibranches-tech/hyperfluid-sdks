# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import RetryRequest

from perseid_mock import call, decode, mock


class YggdrasilRunsTest(unittest.TestCase):
    def test_retry(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"attempt":-2147483648,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","nothing_to_change":false,"owner_id":"00000000-0000-0000-0000-000000000000","rebased_over":-123456789,"status":"taken_over","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":9007199254740993,"tokens_out":-9007199254740993}',
        )
        call(
            client.yggdrasil.runs.retry,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(RetryRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry"
            ],
        )

    def test_stop(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"attempt":-2147483648,"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","created_at":"2024-03-15T10:30:45.123+02:00","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","nothing_to_change":false,"owner_id":"00000000-0000-0000-0000-000000000000","rebased_over":-123456789,"status":"taken_over","steps":[{"state":"active","title":"sample"}],"task_keys":["sample"],"tokens_in":9007199254740993,"tokens_out":-9007199254740993}',
        )
        call(
            client.yggdrasil.runs.stop,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/stop"
            ],
        )

    def test_retrieve_timeline(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"created_at":"2024-03-15T10:30:45.123+02:00","run_id":"00000000-0000-0000-0000-000000000000","stages":[{"at":"2024-03-15T10:30:45.123+02:00","status":"queued"}],"status":"starting","usage":{"tokens_in":9007199254740993,"tokens_out":9007199254740993}}',
        )
        call(
            client.yggdrasil.runs.retrieve_timeline,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/timeline"
            ],
        )

    def test_retrieve_transcript(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"bytes":-2147483648,"complete":true,"messages":[{"completed":false,"content":"sample","created_at":"sample","id":"sample","parts":[{"kind":"text","text":"sample"}],"role":"assistant","session_id":"sample"}],"parts":[{"kind":"message","role":"prompt","text":"sample"}],"run_id":"00000000-0000-0000-0000-000000000000","shape":"parts"}',
        )
        call(
            client.yggdrasil.runs.retrieve_transcript,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/runs/3fa85f64-5717-4562-b3fc-2c963f66afa6/transcript"
            ],
        )
