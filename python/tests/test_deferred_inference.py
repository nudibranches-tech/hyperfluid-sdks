# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import SetLlmAsyncRetentionBody

from perseid_mock import call, decode, mock


class DeferredInferenceTest(unittest.TestCase):
    def test_list_organization_sapience_async_counts(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"batches":-9007199254740993,"files":9007199254740993,"requests":-9007199254740993}',
        )
        call(
            client.deferred_inference.list_organization_sapience_async_counts,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-counts"
            ],
        )

    def test_retrieve_organization_sapience_async_retention(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"available":false,"default_hours":123456789,"hours":-2147483648,"max_hours":123456789,"min_hours":-2147483648,"source":"organization"}',
        )
        call(
            client.deferred_inference.retrieve_organization_sapience_async_retention,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-retention"
            ],
        )

    def test_update_organization_sapience_async_retention(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"available":false,"default_hours":123456789,"hours":-2147483648,"max_hours":123456789,"min_hours":-2147483648,"source":"organization"}',
        )
        call(
            client.deferred_inference.update_organization_sapience_async_retention,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SetLlmAsyncRetentionBody, '{"hours":-2147483648}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/async-retention"
            ],
        )

    def test_retrieve_organization_sapience_async_usage(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"active_jobs":-9007199254740993,"limits":{"max_batch_lines":-123456789,"max_completion_window_hours":-123456789,"max_file_bytes":-9007199254740993,"max_queued_items_per_org":123456789,"max_stored_bytes_per_org":9007199254740993,"metadata_retention_days":123456789,"per_org_in_flight":123456789},"queued_items":-9007199254740993,"queued_items_limit":9007199254740993,"retention_hours_default":-2147483648,"stored_bytes":9007199254740993,"stored_bytes_limit":-9007199254740993}',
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
