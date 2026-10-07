# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import DataDockSearchRequest

from perseid_mock import call, decode, mock


class SuperSearchHandlersTest(unittest.TestCase):
    def test_search_data_dock(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"results":[{"record":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"score":-2.25,"sources":["sample"]}],"took_ms":9007199254740993,"total":-9007199254740993}',
        )
        call(
            client.super_search_handlers.search_data_dock,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                DataDockSearchRequest,
                '{"catalog":"sample","columns":["sample"],"query":"sample","schema":"sample","table":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            ["POST /api/v1/data-docks/3fa85f64-5717-4562-b3fc-2c963f66afa6/search"],
        )
