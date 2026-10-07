# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import AiEditRequest

from perseid_mock import call, decode, mock


class DevWorkstationsAiTest(unittest.TestCase):
    def test_edit_dev_workstation(self) -> None:
        client, requests = mock(
            200, "application/json", '{"edited_code":"sample","model":"sample"}'
        )
        call(
            client.dev_workstations_ai.edit_dev_workstation,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(AiEditRequest, '{"instruction":"sample","selection":"sample"}'),
        )
        self.assertEqual(
            requests,
            ["POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai/edit"],
        )
