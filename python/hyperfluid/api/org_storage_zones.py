# this file is @generated
"""Org storage zones API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    OrgStorageView,
    StorageZoneView,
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


class AsyncOrgStorageZones(ApiBaseAsync):
    """Org storage zones API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOrgStorageZonesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOrgStorageZonesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[StorageZoneView]:
        """`GET /api/v1/organizations/{organization_id}/storage/zones`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/storage/zones",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, list[StorageZoneView])

    async def enable(
        self,
        organization_id: UUID,
        zone_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgStorageView:
        """`POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/storage/zones/{zone_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "zone_id": zone_id,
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
        return decode_response(response, OrgStorageView)


class AsyncOrgStorageZonesWithRawResponse:
    """The methods of :class:`AsyncOrgStorageZones`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOrgStorageZones) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.enable = async_to_raw_response_wrapper(resource.enable)


class OrgStorageZones(ApiBaseSync):
    """Org storage zones API."""

    @property
    def with_raw_response(self) -> OrgStorageZonesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OrgStorageZonesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[StorageZoneView]:
        """`GET /api/v1/organizations/{organization_id}/storage/zones`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/storage/zones",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, list[StorageZoneView])

    def enable(
        self,
        organization_id: UUID,
        zone_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgStorageView:
        """`POST /api/v1/organizations/{organization_id}/storage/zones/{zone_id}`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/storage/zones/{zone_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "zone_id": zone_id,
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
        return decode_response(response, OrgStorageView)


class OrgStorageZonesWithRawResponse:
    """The methods of :class:`OrgStorageZones`, returning an :class:`APIResponse`."""

    def __init__(self, resource: OrgStorageZones) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.enable = to_raw_response_wrapper(resource.enable)
