# this file is @generated
"""Virtual desktops API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BluewarpClientKind,
    BluewarpClientKindLiteral,
    BluewarpKeyAlgorithm,
    BluewarpKeyAlgorithmLiteral,
    ListMyVirtualDesktopsResponse,
    OpenVirtualDesktopBluewarpSessionBody,
    OpenVirtualDesktopBluewarpSessionResponse,
    OptOutOfDesktopChannelsBody,
    RenewVirtualDesktopBluewarpSessionResponse,
    VirtualMachineDesktopResponse,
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
from .virtual_desktops_channel_rules import (
    AsyncVirtualDesktopsChannelRules,
    AsyncVirtualDesktopsChannelRulesWithRawResponse,
    VirtualDesktopsChannelRules,
    VirtualDesktopsChannelRulesWithRawResponse,
)

if t.TYPE_CHECKING:
    pass


class AsyncVirtualDesktops(ApiBaseAsync):
    """Virtual desktops API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncVirtualDesktopsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncVirtualDesktopsWithRawResponse(self)

    @functools.cached_property
    def channel_rules(self) -> AsyncVirtualDesktopsChannelRules:
        """The channel rules API."""
        return AsyncVirtualDesktopsChannelRules(self._cfg, self._httpx_client)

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

        The token lasts 60 seconds. It is bound to the key whose thumbprint the body names and is
        verified by the desktop's host; there is no username and no password. Never cached.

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

        Runs the same checks as the creation of the session. The new token keeps the session,
        its end and its host, and its rights can only narrow. A refusal answers its code, and
        the session ends when its lease runs out."""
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

    async def update_organization_virtual_machine_desktop_channels(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        clipboard: bool | None = None,
        file_transfer: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineDesktopResponse:
        """Turns channels off on an existing desktop, for good.

        `{"clipboard": false}`, `{"file_transfer": false}` (which also turns the
        shared folder off) or both. A desktop can only turn a channel off: nothing
        turns it back on, whatever the organization's channel rule says. The
        desktop does not restart; its next session gets the change, and a running
        session at its next renewal, within about two minutes. Turning off what is
        already off changes nothing and answers the same. Audited
        (`virtual_machine_change`, action `desktop_channels_opted_out`) before it is
        made.

        :param clipboard: `false`: no clipboard on this desktop, whatever the organization allows.
        :param file_transfer: `false`: no file transfer and no shared folder on this desktop, whatever the organization allows."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/desktop/channels",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    OptOutOfDesktopChannelsBody(
                        clipboard=clipboard,
                        file_transfer=file_transfer,
                    ),
                    OptOutOfDesktopChannelsBody,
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
        return decode_response(response, VirtualMachineDesktopResponse)


class AsyncVirtualDesktopsWithRawResponse:
    """The methods of :class:`AsyncVirtualDesktops`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncVirtualDesktops) -> None:
        self._resource = resource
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
        self.update_organization_virtual_machine_desktop_channels = (
            async_to_raw_response_wrapper(
                resource.update_organization_virtual_machine_desktop_channels
            )
        )

    @property
    def channel_rules(self) -> AsyncVirtualDesktopsChannelRulesWithRawResponse:
        """The channel rules API."""
        return AsyncVirtualDesktopsChannelRulesWithRawResponse(
            self._resource.channel_rules
        )


class VirtualDesktops(ApiBaseSync):
    """Virtual desktops API."""

    @property
    def with_raw_response(self) -> VirtualDesktopsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return VirtualDesktopsWithRawResponse(self)

    @functools.cached_property
    def channel_rules(self) -> VirtualDesktopsChannelRules:
        """The channel rules API."""
        return VirtualDesktopsChannelRules(self._cfg, self._httpx_client)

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

        The token lasts 60 seconds. It is bound to the key whose thumbprint the body names and is
        verified by the desktop's host; there is no username and no password. Never cached.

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

        Runs the same checks as the creation of the session. The new token keeps the session,
        its end and its host, and its rights can only narrow. A refusal answers its code, and
        the session ends when its lease runs out."""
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

    def update_organization_virtual_machine_desktop_channels(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        clipboard: bool | None = None,
        file_transfer: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachineDesktopResponse:
        """Turns channels off on an existing desktop, for good.

        `{"clipboard": false}`, `{"file_transfer": false}` (which also turns the
        shared folder off) or both. A desktop can only turn a channel off: nothing
        turns it back on, whatever the organization's channel rule says. The
        desktop does not restart; its next session gets the change, and a running
        session at its next renewal, within about two minutes. Turning off what is
        already off changes nothing and answers the same. Audited
        (`virtual_machine_change`, action `desktop_channels_opted_out`) before it is
        made.

        :param clipboard: `false`: no clipboard on this desktop, whatever the organization allows.
        :param file_transfer: `false`: no file transfer and no shared folder on this desktop, whatever the organization allows."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/virtual-machines/{instance_id}/desktop/channels",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    OptOutOfDesktopChannelsBody(
                        clipboard=clipboard,
                        file_transfer=file_transfer,
                    ),
                    OptOutOfDesktopChannelsBody,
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
        return decode_response(response, VirtualMachineDesktopResponse)


class VirtualDesktopsWithRawResponse:
    """The methods of :class:`VirtualDesktops`, returning an :class:`APIResponse`."""

    def __init__(self, resource: VirtualDesktops) -> None:
        self._resource = resource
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
        self.update_organization_virtual_machine_desktop_channels = (
            to_raw_response_wrapper(
                resource.update_organization_virtual_machine_desktop_channels
            )
        )

    @property
    def channel_rules(self) -> VirtualDesktopsChannelRulesWithRawResponse:
        """The channel rules API."""
        return VirtualDesktopsChannelRulesWithRawResponse(self._resource.channel_rules)
