# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import WriteFileRequest, MoveWorkstationPathRequest

from perseid_mock import call, decode, mock


class DevWorkstationsFilesFileTest(unittest.TestCase):
    def test_update(self) -> None:
        client, requests = mock(200, "application/json", '{"hash":"sample"}')
        call(
            client.dev_workstations_files.file.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(WriteFileRequest, '{"content":"sample","path":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/file"
            ],
        )

    def test_move(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.dev_workstations_files.file.move,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(MoveWorkstationPathRequest, '{"from":"sample","to":"sample"}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/file/move"
            ],
        )
