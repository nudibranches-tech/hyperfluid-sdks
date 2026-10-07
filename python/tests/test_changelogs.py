# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest

from perseid_mock import call, mock


class ChangelogsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"entries":[{"announce":false,"body_markdown":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","published_at":"2024-03-15T10:30:45.123+02:00","title":"sample","version":"sample"}]}',
        )
        call(client.changelogs.list)
        self.assertEqual(requests, ["GET /api/v1/changelogs"])
