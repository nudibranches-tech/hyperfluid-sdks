# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import TagRewriteRequest

from perseid_mock import call, decode, mock


class TagsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"tags":[{"kinds":[{"count":-9007199254740993,"kind":"virtual_machine"}],"tag":"sample","total":9007199254740993}],"truncated":true}',
        )
        call(client.tags.list, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            ["GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags"],
        )

    def test_list_resources(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"id":"sample","kind":"saved_query","name":"sample","scheduled":true,"tags":["sample"]}]}',
        )
        call(client.tags.list_resources, UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"))
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags/resources"
            ],
        )

    def test_rewrite(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"dry_run":false,"skipped":[{"count":-9007199254740993,"kind":"airflow"}],"updated":[{"count":9007199254740993,"kind":"backup_target"}]}',
        )
        call(
            client.tags.rewrite,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(TagRewriteRequest, '{"action":"merge","from":["sample"]}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/tags/rewrite"
            ],
        )
