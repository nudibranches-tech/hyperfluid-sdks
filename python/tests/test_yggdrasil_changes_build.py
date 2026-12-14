# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import BuildRequest

from perseid_mock import call, decode, mock


class YggdrasilChangesBuildTest(unittest.TestCase):
    def test_create(self) -> None:
        client, requests = mock(200, "application/json", "{}")
        call(
            client.yggdrasil.changes.build.create,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(BuildRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/build"
            ],
        )

    def test_stream(self) -> None:
        client, requests = mock(
            200,
            "text/event-stream",
            'data: {"type":"steps","steps":["repository"]}\n\n',
        )
        for _ in call(
            client.yggdrasil.changes.build.stream,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(BuildRequest, "{}"),
        ):
            pass
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/build/stream"
            ],
        )
