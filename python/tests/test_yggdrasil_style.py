# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    SaveStyleDraft,
    SetStyleEditors,
    ImportStyle,
    SetStyleLogo,
    PublishStyle,
)

from perseid_mock import call, decode, mock


class YggdrasilStyleTest(unittest.TestCase):
    def test_retrieve(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"can_edit_style":false,"can_name_editors":true,"contrast":{"pairs":[{"bg":"accent-strong","fg":"border","min":0.1,"pass":true,"ratio":0.1}],"pass":false},"contrast_pairs":[{"bg":"info-surface","fg":"text","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-123456789,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":2147483647}',
        )
        call(
            client.yggdrasil.style.retrieve,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style"
            ],
        )

    def test_update(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"can_edit_style":false,"can_name_editors":true,"contrast":{"pairs":[{"bg":"accent-strong","fg":"border","min":0.1,"pass":true,"ratio":0.1}],"pass":false},"contrast_pairs":[{"bg":"info-surface","fg":"text","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-123456789,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":2147483647}',
        )
        call(
            client.yggdrasil.style.update,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SaveStyleDraft, '{"revision":-2147483648,"values":{}}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style"
            ],
        )

    def test_update_editors(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"can_edit_style":false,"can_name_editors":true,"contrast":{"pairs":[{"bg":"accent-strong","fg":"border","min":0.1,"pass":true,"ratio":0.1}],"pass":false},"contrast_pairs":[{"bg":"info-surface","fg":"text","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-123456789,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":2147483647}',
        )
        call(
            client.yggdrasil.style.update_editors,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SetStyleEditors, '{"revision":123456789}'),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/editors"
            ],
        )

    def test_export(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"alpha":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}}}',
        )
        call(
            client.yggdrasil.style.export,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/export"
            ],
        )

    def test_list_history(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '[{"action":"sample","changed_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6"}]',
        )
        call(
            client.yggdrasil.style.list_history,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/history"
            ],
        )

    def test_import(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"mapped":[{"path":"sample","token":"sample"}],"style":{"can_edit_style":false,"can_name_editors":false,"contrast":{"pairs":[{"bg":"surface-muted","fg":"info","min":0.1,"pass":false,"ratio":12345.6789012345}],"pass":true},"contrast_pairs":[{"bg":"surface","fg":"on-accent","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-2147483648,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":123456789}}',
        )
        call(
            client.yggdrasil.style.import_,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                ImportStyle,
                '{"document":{"key":"value","count":3,"ratio":0.5,"flags":[true,false],"nested":{"ok":true}},"revision":123456789}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/import"
            ],
        )

    def test_update_logo(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"can_edit_style":false,"can_name_editors":true,"contrast":{"pairs":[{"bg":"accent-strong","fg":"border","min":0.1,"pass":true,"ratio":0.1}],"pass":false},"contrast_pairs":[{"bg":"info-surface","fg":"text","min":12345.6789012345}],"defaults":{"colors":{"alpha":"sample"},"density_pct":-123456789,"font_stack":"sample","radius_px":123456789},"editors":{},"fonts":[{"family":"sample"}],"revision":2147483647}',
        )
        call(
            client.yggdrasil.style.update_logo,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                SetStyleLogo,
                '{"data_base64":"SGVsbG8sIHdvcmxkIQ==","media_type":"image/svg+xml","revision":-2147483648}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/logo"
            ],
        )

    def test_publish(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"published_at":"2024-03-15T10:30:45.123+02:00","published_by":"00000000-0000-0000-0000-000000000000","published_by_name":"sample","theme_sha256":"sample","version":2147483647,"contrast":{"pairs":[{"bg":"success","fg":"accent-strong","min":12345.6789012345,"pass":true,"ratio":0.1}],"pass":true},"ui_version":"sample","values":{}}',
        )
        call(
            client.yggdrasil.style.publish,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(PublishStyle, '{"revision":123456789}'),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/style/publish"
            ],
        )
