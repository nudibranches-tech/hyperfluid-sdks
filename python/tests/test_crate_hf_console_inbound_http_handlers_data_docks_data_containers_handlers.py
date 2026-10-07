# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersTest(
    unittest.TestCase
):
    def test_list_data_dock_data_containers(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"data_dock_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kind":"sample","name":"sample"}]',
        )
        call(
            client.crate_hf_console_inbound_http_handlers_data_docks_data_containers_handlers.list_data_dock_data_containers,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-containers"
            ],
        )
