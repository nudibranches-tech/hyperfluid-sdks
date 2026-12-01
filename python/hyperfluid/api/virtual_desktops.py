# this file is @generated
"""Virtual desktops API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ListMyVirtualDesktopsResponse,
    OpenVirtualDesktopSessionResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)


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


class AsyncVirtualDesktopsWithRawResponse:
    """The methods of :class:`AsyncVirtualDesktops`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncVirtualDesktops) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_organization_virtual_machine_desktop_session = (
            async_to_raw_response_wrapper(
                resource.create_organization_virtual_machine_desktop_session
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


class VirtualDesktopsWithRawResponse:
    """The methods of :class:`VirtualDesktops`, returning an :class:`APIResponse`."""

    def __init__(self, resource: VirtualDesktops) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create_organization_virtual_machine_desktop_session = (
            to_raw_response_wrapper(
                resource.create_organization_virtual_machine_desktop_session
            )
        )
