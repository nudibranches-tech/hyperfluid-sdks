# this file is @generated
"""Org storage harbors zones API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    HarborStorageBindingView,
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


class AsyncOrgStorageHarborsZones(ApiBaseAsync):
    """Org storage harbors zones API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOrgStorageHarborsZonesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOrgStorageHarborsZonesWithRawResponse(self)

    async def enable_storage(
        self,
        organization_id: UUID,
        harbor_slug: str,
        zone_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborStorageBindingView:
        """`POST /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_slug": harbor_slug,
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
        return decode_response(response, HarborStorageBindingView)

    async def disable_storage(
        self,
        organization_id: UUID,
        harbor_slug: str,
        zone_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_slug": harbor_slug,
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


class AsyncOrgStorageHarborsZonesWithRawResponse:
    """The methods of :class:`AsyncOrgStorageHarborsZones`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOrgStorageHarborsZones) -> None:
        self.enable_storage = async_to_raw_response_wrapper(resource.enable_storage)
        self.disable_storage = async_to_raw_response_wrapper(resource.disable_storage)


class OrgStorageHarborsZones(ApiBaseSync):
    """Org storage harbors zones API."""

    @property
    def with_raw_response(self) -> OrgStorageHarborsZonesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OrgStorageHarborsZonesWithRawResponse(self)

    def enable_storage(
        self,
        organization_id: UUID,
        harbor_slug: str,
        zone_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborStorageBindingView:
        """`POST /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_slug": harbor_slug,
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
        return decode_response(response, HarborStorageBindingView)

    def disable_storage(
        self,
        organization_id: UUID,
        harbor_slug: str,
        zone_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}/zones/{zone_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_slug": harbor_slug,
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


class OrgStorageHarborsZonesWithRawResponse:
    """The methods of :class:`OrgStorageHarborsZones`, returning an :class:`APIResponse`."""

    def __init__(self, resource: OrgStorageHarborsZones) -> None:
        self.enable_storage = to_raw_response_wrapper(resource.enable_storage)
        self.disable_storage = to_raw_response_wrapper(resource.disable_storage)
