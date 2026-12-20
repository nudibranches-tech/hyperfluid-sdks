# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class DeferredInferenceTest(unittest.TestCase):
    def test_retrieve_organization_sapience_async_usage(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"active_jobs":-9007199254740993,"queued_items":9007199254740993,"queued_items_limit":-9007199254740993,"retention_hours_default":123456789,"stored_bytes":-9007199254740993,"stored_bytes_limit":9007199254740993}',
        )
        call(
            client.deferred_inference.retrieve_organization_sapience_async_usage,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-usage"
            ],
        )
