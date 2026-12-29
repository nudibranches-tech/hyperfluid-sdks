# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import PutVirtualDesktopChannelRulesBody

from perseid_mock import call, decode, mock


class VirtualDesktopsChannelRulesTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"ceiling":{"clipboard_max_bytes":-9007199254740993,"families":[{"allowed":false,"family":"display"}],"file_max_bytes":9007199254740993},"effective":{"clipboard_max_bytes":-9007199254740993,"file_max_bytes":-9007199254740993,"rights":["drive_to_host"]},"revision":-9007199254740993,"rule":{"limits":{},"rights":["file_from_host"]}}',
        )
        call(
            client.virtual_desktops.channel_rules.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops/channel-rules"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"ceiling":{"clipboard_max_bytes":-9007199254740993,"families":[{"allowed":false,"family":"display"}],"file_max_bytes":9007199254740993},"effective":{"clipboard_max_bytes":-9007199254740993,"file_max_bytes":-9007199254740993,"rights":["drive_to_host"]},"revision":-9007199254740993,"rule":{"limits":{},"rights":["file_from_host"]}}',
        )
        call(
            client.virtual_desktops.channel_rules.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                PutVirtualDesktopChannelRulesBody,
                '{"revision":9007199254740993,"rights":["clipboard_from_host"]}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops/channel-rules"
            ],
        )
