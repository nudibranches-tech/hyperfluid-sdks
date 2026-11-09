# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from hyperfluid.models import AcknowledgeChangelogsRequest

from perseid_mock import call, decode, mock


class ChangelogsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"entries":[{"acknowledged":false,"announce":false,"body_markdown":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","published_at":"2023-12-31T23:59:59.999-05:30","title":"sample","version":"sample"}]}',
        )
        call(client.changelogs.list)
        self.assertEqual(requests, ["GET /api/v1/changelogs"])

    def test_create_acknowledgement(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.changelogs.create_acknowledgement,
            body=decode(
                AcknowledgeChangelogsRequest,
                '{"entry_ids":["00000000-0000-0000-0000-000000000000"]}',
            ),
        )
        self.assertEqual(requests, ["POST /api/v1/changelogs/acknowledgements"])
