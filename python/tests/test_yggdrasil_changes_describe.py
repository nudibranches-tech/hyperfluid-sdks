# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import DropDescribeRequest, KeepDescribeRequest

from perseid_mock import call, decode, mock


class YggdrasilChangesDescribeTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"assistant":{"state":"reading"},"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","counts":{"dropped":123456789,"from_files":-2147483648,"kept":123456789,"proposed":-123456789},"crawl":{"state":"captured"},"rows":[{"area":"interfaces","by_ai":false,"id":"sample","origin":{"source":"assistant"},"proposal":{"type":"item","edit":{"capability":"sample","kind":"journey","op":"modify"}},"status":"dropped","title":"sample"}]}',
        )
        call(
            client.yggdrasil.changes.describe.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe"
            ],
        )

    def test_assistant(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"assistant":{"state":"reading"},"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","counts":{"dropped":123456789,"from_files":-2147483648,"kept":123456789,"proposed":-123456789},"crawl":{"state":"captured"},"rows":[{"area":"interfaces","by_ai":false,"id":"sample","origin":{"source":"assistant"},"proposal":{"type":"item","edit":{"capability":"sample","kind":"journey","op":"modify"}},"status":"dropped","title":"sample"}]}',
        )
        call(
            client.yggdrasil.changes.describe.assistant,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/assistant"
            ],
        )

    def test_drop(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"assistant":{"state":"reading"},"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","counts":{"dropped":123456789,"from_files":-2147483648,"kept":123456789,"proposed":-123456789},"crawl":{"state":"captured"},"rows":[{"area":"interfaces","by_ai":false,"id":"sample","origin":{"source":"assistant"},"proposal":{"type":"item","edit":{"capability":"sample","kind":"journey","op":"modify"}},"status":"dropped","title":"sample"}]}',
        )
        call(
            client.yggdrasil.changes.describe.drop,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(DropDescribeRequest, '{"ids":["sample"]}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/drop"
            ],
        )

    def test_keep(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"assistant":{"state":"reading"},"change_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","counts":{"dropped":123456789,"from_files":-2147483648,"kept":123456789,"proposed":-123456789},"crawl":{"state":"captured"},"rows":[{"area":"interfaces","by_ai":false,"id":"sample","origin":{"source":"assistant"},"proposal":{"type":"item","edit":{"capability":"sample","kind":"journey","op":"modify"}},"status":"dropped","title":"sample"}]}',
        )
        call(
            client.yggdrasil.changes.describe.keep,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(KeepDescribeRequest, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/changes/3fa85f64-5717-4562-b3fc-2c963f66afa6/describe/keep"
            ],
        )
