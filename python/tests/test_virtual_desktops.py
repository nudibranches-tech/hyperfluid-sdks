# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    OpenVirtualDesktopBluewarpSessionBody,
    SetVirtualDesktopTransportBody,
)

from perseid_mock import call, decode, mock


class VirtualDesktopsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"clipboard":false,"file_transfer":false,"guest_username":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","open_sessions":2147483647,"ready":false,"transport":{"bluewarp_allowed":true,"bluewarp_available":true,"bluewarp_ready":true,"default":"bluewarp","rdp_allowed":true},"virtual_machine_id":"00000000-0000-0000-0000-000000000000"}]}',
        )
        call(
            client.virtual_desktops.list,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops"
            ],
        )

    def test_create_organization_virtual_machine_bluewarp_session(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"expires_at":"2023-12-31T23:59:59.999-05:30","grants":["view"],"host_certificate_hashes":["sample"],"host_identity_sha256":"sample","lease_seconds":-9007199254740993,"output":{"fps":-123456789,"height":123456789,"width":2147483647},"relay_url":"sample","session_expires_at":"2024-03-15T10:30:45.123+02:00","session_id":"00000000-0000-0000-0000-000000000000","ticket":"sample","token":"sample"}',
        )
        call(
            client.virtual_desktops.create_organization_virtual_machine_bluewarp_session,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(
                OpenVirtualDesktopBluewarpSessionBody,
                '{"client":"native","key_algorithm":"Ed25519","key_thumbprint":"sample"}',
            ),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/bluewarp-sessions"
            ],
        )

    def test_renew_organization_virtual_machine_bluewarp_session(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"expires_at":"2023-12-31T23:59:59.999-05:30","grants":["view"],"token":"sample"}',
        )
        call(
            client.virtual_desktops.renew_organization_virtual_machine_bluewarp_session,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/bluewarp-sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/renew"
            ],
        )

    def test_create_organization_virtual_machine_desktop_session(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"clipboard":false,"destination":"sample","expires_at":"2023-12-31T23:59:59.999-05:30","file_transfer":true,"gateway_url":"sample","password":"sample","session_expires_at":"2023-12-31T23:59:59.999-05:30","session_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","token":"sample","username":"sample"}',
        )
        call(
            client.virtual_desktops.create_organization_virtual_machine_desktop_session,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
        )
        self.assertEqual(
            requests,
            [
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop-sessions"
            ],
        )

    def test_update_organization_virtual_machine_desktop_transport(self) -> None:
        client, requests = mock(204, None, "")
        call(
            client.virtual_desktops.update_organization_virtual_machine_desktop_transport,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(SetVirtualDesktopTransportBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop-transport"
            ],
        )
