# this file is @generated
"""Org storage harbors API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    HarborStorageBindingView,
    PatchHarborStorageBindingRequest,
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
from .org_storage_harbors_zones import (
    AsyncOrgStorageHarborsZones,
    AsyncOrgStorageHarborsZonesWithRawResponse,
    OrgStorageHarborsZones,
    OrgStorageHarborsZonesWithRawResponse,
)

if t.TYPE_CHECKING:
    pass


class AsyncOrgStorageHarbors(ApiBaseAsync):
    """Org storage harbors API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOrgStorageHarborsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOrgStorageHarborsWithRawResponse(self)

    @functools.cached_property
    def zones(self) -> AsyncOrgStorageHarborsZones:
        """The zones API."""
        return AsyncOrgStorageHarborsZones(self._cfg, self._httpx_client)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[HarborStorageBindingView]:
        """`GET /api/v1/organizations/{organization_id}/storage/harbors`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/storage/harbors",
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
        return decode_response(response, list[HarborStorageBindingView])

    async def update(
        self,
        organization_id: UUID,
        harbor_slug: str,
        *,
        quota_gb: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborStorageBindingView:
        """`PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}`.

        :param quota_gb: New per-tenant storage quota in GB. Enforced by RGW on the tenant owner. Omit to leave the quota unchanged."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_slug": harbor_slug,
                },
                json_body=to_json_value(
                    PatchHarborStorageBindingRequest(
                        quota_gb=quota_gb,
                    ),
                    PatchHarborStorageBindingRequest,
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
        return decode_response(response, HarborStorageBindingView)


class AsyncOrgStorageHarborsWithRawResponse:
    """The methods of :class:`AsyncOrgStorageHarbors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOrgStorageHarbors) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.update = async_to_raw_response_wrapper(resource.update)

    @property
    def zones(self) -> AsyncOrgStorageHarborsZonesWithRawResponse:
        """The zones API."""
        return AsyncOrgStorageHarborsZonesWithRawResponse(self._resource.zones)


class OrgStorageHarbors(ApiBaseSync):
    """Org storage harbors API."""

    @property
    def with_raw_response(self) -> OrgStorageHarborsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OrgStorageHarborsWithRawResponse(self)

    @functools.cached_property
    def zones(self) -> OrgStorageHarborsZones:
        """The zones API."""
        return OrgStorageHarborsZones(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[HarborStorageBindingView]:
        """`GET /api/v1/organizations/{organization_id}/storage/harbors`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/storage/harbors",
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
        return decode_response(response, list[HarborStorageBindingView])

    def update(
        self,
        organization_id: UUID,
        harbor_slug: str,
        *,
        quota_gb: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborStorageBindingView:
        """`PATCH /api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}`.

        :param quota_gb: New per-tenant storage quota in GB. Enforced by RGW on the tenant owner. Omit to leave the quota unchanged."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/storage/harbors/{harbor_slug}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_slug": harbor_slug,
                },
                json_body=to_json_value(
                    PatchHarborStorageBindingRequest(
                        quota_gb=quota_gb,
                    ),
                    PatchHarborStorageBindingRequest,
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
        return decode_response(response, HarborStorageBindingView)


class OrgStorageHarborsWithRawResponse:
    """The methods of :class:`OrgStorageHarbors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: OrgStorageHarbors) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.update = to_raw_response_wrapper(resource.update)

    @property
    def zones(self) -> OrgStorageHarborsZonesWithRawResponse:
        """The zones API."""
        return OrgStorageHarborsZonesWithRawResponse(self._resource.zones)
