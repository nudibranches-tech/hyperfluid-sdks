# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from perseid_mock import call, mock


class DevWorkstationsPreviewProxyTest(unittest.TestCase):
    def test_authorize_preview(self) -> None:
        client, requests = mock(200, "application/json", "{}")
        call(
            client.dev_workstations_preview_proxy.authorize_preview,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            1,
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview-authorize/1"
            ],
        )
