# this file is @generated
"""Virtual desktops API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BluewarpClientKind,
    BluewarpClientKindLiteral,
    BluewarpKeyAlgorithm,
    BluewarpKeyAlgorithmLiteral,
    DesktopTransport,
    DesktopTransportLiteral,
    ListMyVirtualDesktopsResponse,
    OpenVirtualDesktopBluewarpSessionBody,
    OpenVirtualDesktopBluewarpSessionResponse,
    OpenVirtualDesktopSessionResponse,
    RenewVirtualDesktopBluewarpSessionResponse,
    SetVirtualDesktopTransportBody,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)

if t.TYPE_CHECKING:
    pass


class AsyncVirtualDesktops(ApiBaseAsync):
    """Virtual desktops API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncVirtualDesktopsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncVirtualDesktopsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListMyVirtualDesktopsResponse:
        """The virtual desktops the caller owns in one environment, with whether each
        can be opened now."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-desktops",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ListMyVirtualDesktopsResponse)

    async def create_organization_virtual_machine_bluewarp_session(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        client: BluewarpClientKind | BluewarpClientKindLiteral,
        key_algorithm: BluewarpKeyAlgorithm | BluewarpKeyAlgorithmLiteral,
        key_thumbprint: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OpenVirtualDesktopBluewarpSessionResponse:
        """Opens a Bluewarp session on the caller's own desktop.

        Every check runs first, in the RDP mint's order with the transport steps
        (build contract 1.9). The session is written and its `Authorized` audit
        row acknowledged, the relay ticket registered, and only then the
        60-second token signed. The token is bound to the key whose thumbprint the
        body names and is verified by the desktop's host; there is no username and
        no password. Never cached.

        :param key_thumbprint: base64url (no padding) of SHA-256 of the raw public key: 43 characters."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/bluewarp-sessions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    OpenVirtualDesktopBluewarpSessionBody(
                        client=client,
                        key_algorithm=key_algorithm,
                        key_thumbprint=key_thumbprint,
                    ),
                    OpenVirtualDesktopBluewarpSessionBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, OpenVirtualDesktopBluewarpSessionResponse)

    async def renew_organization_virtual_machine_bluewarp_session(
        self,
        organization_id: UUID,
        instance_id: UUID,
        session_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RenewVirtualDesktopBluewarpSessionResponse:
        """Renews the caller's running Bluewarp session.

        Re-runs the mint's checks (membership and permission by the route's
        guards; feature, desktop, owner, transport, recording, quarantine here) and
        signs a token with the same session, key, hard end and host, whose grants
        can only narrow. A refusal answers its code and the host then ends the
        session when its lease runs out. Never cached."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/bluewarp-sessions/{session_id}/renew",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, RenewVirtualDesktopBluewarpSessionResponse)

    async def create_organization_virtual_machine_desktop_session(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OpenVirtualDesktopSessionResponse:
        """Opens a session on the caller's own desktop.

        Every check runs first (README 1.8). The session is written and its
        `Authorized` audit row acknowledged before the 60-second token is signed;
        the response carries the one-session guest password and is never cached."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/desktop-sessions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, OpenVirtualDesktopSessionResponse)

    async def update_organization_virtual_machine_desktop_transport(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        reason: str | None | Unset = UNSET,
        transport: DesktopTransport | DesktopTransportLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Sets or removes a desktop's transport override.

        The desktop's owner, or anyone holding `virtual_machine:desktop_break_glass`
        on it with a `reason`. The override must name a transport the rules allow;
        `null` removes it. Audited (`virtual_desktop_transport`) before the write.
        A running desktop is restarted by the operator to apply it: the same
        conditional write sets a fresh `spec.restartRequest` (the caller does not
        restart it). A stopped desktop moves at its next start; meanwhile the
        change is reported as `pending`.

        :param reason: Required, 1 to 500 characters, when the caller is not the owner (break-glass)."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/desktop-transport",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetVirtualDesktopTransportBody(
                        reason=reason,
                        transport=transport,
                    ),
                    SetVirtualDesktopTransportBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )


class AsyncVirtualDesktopsWithRawResponse:
    """The methods of :class:`AsyncVirtualDesktops`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncVirtualDesktops) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_organization_virtual_machine_bluewarp_session = (
            async_to_raw_response_wrapper(
                resource.create_organization_virtual_machine_bluewarp_session
            )
        )
        self.renew_organization_virtual_machine_bluewarp_session = (
            async_to_raw_response_wrapper(
                resource.renew_organization_virtual_machine_bluewarp_session
            )
        )
        self.create_organization_virtual_machine_desktop_session = (
            async_to_raw_response_wrapper(
                resource.create_organization_virtual_machine_desktop_session
            )
        )
        self.update_organization_virtual_machine_desktop_transport = (
            async_to_raw_response_wrapper(
                resource.update_organization_virtual_machine_desktop_transport
            )
        )


class VirtualDesktops(ApiBaseSync):
    """Virtual desktops API."""

    @property
    def with_raw_response(self) -> VirtualDesktopsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return VirtualDesktopsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListMyVirtualDesktopsResponse:
        """The virtual desktops the caller owns in one environment, with whether each
        can be opened now."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/virtual-desktops",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, ListMyVirtualDesktopsResponse)

    def create_organization_virtual_machine_bluewarp_session(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        client: BluewarpClientKind | BluewarpClientKindLiteral,
        key_algorithm: BluewarpKeyAlgorithm | BluewarpKeyAlgorithmLiteral,
        key_thumbprint: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OpenVirtualDesktopBluewarpSessionResponse:
        """Opens a Bluewarp session on the caller's own desktop.

        Every check runs first, in the RDP mint's order with the transport steps
        (build contract 1.9). The session is written and its `Authorized` audit
        row acknowledged, the relay ticket registered, and only then the
        60-second token signed. The token is bound to the key whose thumbprint the
        body names and is verified by the desktop's host; there is no username and
        no password. Never cached.

        :param key_thumbprint: base64url (no padding) of SHA-256 of the raw public key: 43 characters."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/bluewarp-sessions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    OpenVirtualDesktopBluewarpSessionBody(
                        client=client,
                        key_algorithm=key_algorithm,
                        key_thumbprint=key_thumbprint,
                    ),
                    OpenVirtualDesktopBluewarpSessionBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, OpenVirtualDesktopBluewarpSessionResponse)

    def renew_organization_virtual_machine_bluewarp_session(
        self,
        organization_id: UUID,
        instance_id: UUID,
        session_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RenewVirtualDesktopBluewarpSessionResponse:
        """Renews the caller's running Bluewarp session.

        Re-runs the mint's checks (membership and permission by the route's
        guards; feature, desktop, owner, transport, recording, quarantine here) and
        signs a token with the same session, key, hard end and host, whose grants
        can only narrow. A refusal answers its code and the host then ends the
        session when its lease runs out. Never cached."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/bluewarp-sessions/{session_id}/renew",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, RenewVirtualDesktopBluewarpSessionResponse)

    def create_organization_virtual_machine_desktop_session(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OpenVirtualDesktopSessionResponse:
        """Opens a session on the caller's own desktop.

        Every check runs first (README 1.8). The session is written and its
        `Authorized` audit row acknowledged before the 60-second token is signed;
        the response carries the one-session guest password and is never cached."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/desktop-sessions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )
        return decode_response(response, OpenVirtualDesktopSessionResponse)

    def update_organization_virtual_machine_desktop_transport(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        reason: str | None | Unset = UNSET,
        transport: DesktopTransport | DesktopTransportLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Sets or removes a desktop's transport override.

        The desktop's owner, or anyone holding `virtual_machine:desktop_break_glass`
        on it with a `reason`. The override must name a transport the rules allow;
        `null` removes it. Audited (`virtual_desktop_transport`) before the write.
        A running desktop is restarted by the operator to apply it: the same
        conditional write sets a fresh `spec.restartRequest` (the caller does not
        restart it). A stopped desktop moves at its next start; meanwhile the
        change is reported as `pending`.

        :param reason: Required, 1 to 500 characters, when the caller is not the owner (break-glass)."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/desktop-transport",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetVirtualDesktopTransportBody(
                        reason=reason,
                        transport=transport,
                    ),
                    SetVirtualDesktopTransportBody,
                ),
                error_types={
                    "default": _models.ApiErrorBody,
                },
                extra_headers=extra_headers,
                extra_query=extra_query,
                extra_body=extra_body,
                timeout=timeout,
                max_retries=max_retries,
            )
        )


class VirtualDesktopsWithRawResponse:
    """The methods of :class:`VirtualDesktops`, returning an :class:`APIResponse`."""

    def __init__(self, resource: VirtualDesktops) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create_organization_virtual_machine_bluewarp_session = (
            to_raw_response_wrapper(
                resource.create_organization_virtual_machine_bluewarp_session
            )
        )
        self.renew_organization_virtual_machine_bluewarp_session = (
            to_raw_response_wrapper(
                resource.renew_organization_virtual_machine_bluewarp_session
            )
        )
        self.create_organization_virtual_machine_desktop_session = (
            to_raw_response_wrapper(
                resource.create_organization_virtual_machine_desktop_session
            )
        )
        self.update_organization_virtual_machine_desktop_transport = (
            to_raw_response_wrapper(
                resource.update_organization_virtual_machine_desktop_transport
            )
        )
