# this file is @generated
# ruff: noqa: I001  (where the package sorts depends on whether it is generated yet)
import unittest
from uuid import UUID

from hyperfluid.models import (
    OpenVirtualDesktopBluewarpSessionBody,
    OptOutOfDesktopChannelsBody,
)

from perseid_mock import call, decode, mock


class VirtualDesktopsTest(unittest.TestCase):
    def test_list(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"items":[{"clipboard":false,"file_transfer":true,"guest_username":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","open_sessions":-2147483648,"ready":false,"transport":{"bluewarp_ready":false,"restart_required":true},"virtual_machine_id":"00000000-0000-0000-0000-000000000000"}]}',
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
            '{"channels":{"audio":{"in":"not_on_this_desktop","out":"off_by_organization"},"clipboard":{"from_desktop":"allowed","to_desktop":"not_on_this_desktop"},"display":{"resize":"next_session"},"drive":{"read":"off_while_recording","write":"off_while_recording"},"file":{"from_desktop":"off_while_recording","to_desktop":"next_session"}},"expires_at":"2024-03-15T10:30:45.123+02:00","grants":["audio_in"],"host_certificate_hashes":["sample"],"host_identity_sha256":"sample","lease_seconds":9007199254740993,"output":{"fps":2147483647,"height":2147483647,"width":123456789},"relay_url":"sample","session_expires_at":"2023-12-31T23:59:59.999-05:30","session_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ticket":"sample","token":"sample"}',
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
            '{"channels":{"audio":{"in":"not_on_this_desktop","out":"off_by_organization"},"clipboard":{"from_desktop":"allowed","to_desktop":"not_on_this_desktop"},"display":{"resize":"next_session"},"drive":{"read":"off_while_recording","write":"off_while_recording"},"file":{"from_desktop":"off_while_recording","to_desktop":"next_session"}},"expires_at":"2024-03-15T10:30:45.123+02:00","grants":["audio_in"],"token":"sample"}',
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

    def test_update_organization_virtual_machine_desktop_channels(self) -> None:
        client, requests = mock(
            200,
            "application/json",
            '{"clipboard":false,"file_transfer":false,"guest_username":"sample","owner_is_member":false,"owner_user_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ready":false}',
        )
        call(
            client.virtual_desktops.update_organization_virtual_machine_desktop_channels,
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            UUID("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            body=decode(OptOutOfDesktopChannelsBody, "{}"),
        )
        self.assertEqual(
            requests,
            [
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop/channels"
            ],
        )
