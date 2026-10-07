# this file is @generated
"""Org storage API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    HarborStorageBindingView,
    OrgStorageView,
    PatchHarborStorageBindingRequest,
    PatchOrgStorageRequest,
    StorageZoneView,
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


class AsyncOrgStorage(ApiBaseAsync):
    """Org storage API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOrgStorageWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOrgStorageWithRawResponse(self)

    async def retrieve_organization_storage(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgStorageView:
        """`GET /api/v1/organizations/{organization_id}/storage`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/storage",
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
        return decode_response(response, OrgStorageView)

    async def update_organization_storage(
        self,
        organization_id: UUID,
        *,
        default_per_bucket_quota_gb: int | None | Unset = UNSET,
        freeze_writes: bool | None | Unset = UNSET,
        rgw_instances: int | None | Unset = UNSET,
        storage_quota_gb: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgStorageView:
        """`PATCH /api/v1/organizations/{organization_id}/storage`.

        :param default_per_bucket_quota_gb: New default per-bucket quota in GB. Applied to *new* buckets.
        :param freeze_writes: Org-wide kill switch. `true` denies all mutating S3 ops across the org until flipped back. Reads stay unaffected.
        :param rgw_instances: RGW gateway replicas.
        :param storage_quota_gb: Org-wide soft cap in GB. Advisory; sum-of-tenant quotas should fit."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/storage",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchOrgStorageRequest(
                        default_per_bucket_quota_gb=default_per_bucket_quota_gb,
                        freeze_writes=freeze_writes,
                        rgw_instances=rgw_instances,
                        storage_quota_gb=storage_quota_gb,
                    ),
                    PatchOrgStorageRequest,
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
        return decode_response(response, OrgStorageView)

    async def list_organization_storage_harbors(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[HarborStorageBindingView]:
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

    async def update_organization_storage_harbor(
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

    async def list_organization_storage_zones(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[StorageZoneView]:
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

    async def enable_zone(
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


class AsyncOrgStorageWithRawResponse:
    """The methods of :class:`AsyncOrgStorage`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOrgStorage) -> None:
        self.retrieve_organization_storage = async_to_raw_response_wrapper(
            resource.retrieve_organization_storage
        )
        self.update_organization_storage = async_to_raw_response_wrapper(
            resource.update_organization_storage
        )
        self.list_organization_storage_harbors = async_to_raw_response_wrapper(
            resource.list_organization_storage_harbors
        )
        self.update_organization_storage_harbor = async_to_raw_response_wrapper(
            resource.update_organization_storage_harbor
        )
        self.list_organization_storage_zones = async_to_raw_response_wrapper(
            resource.list_organization_storage_zones
        )
        self.enable_zone = async_to_raw_response_wrapper(resource.enable_zone)


class OrgStorage(ApiBaseSync):
    """Org storage API."""

    @property
    def with_raw_response(self) -> OrgStorageWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OrgStorageWithRawResponse(self)

    def retrieve_organization_storage(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgStorageView:
        """`GET /api/v1/organizations/{organization_id}/storage`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/storage",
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
        return decode_response(response, OrgStorageView)

    def update_organization_storage(
        self,
        organization_id: UUID,
        *,
        default_per_bucket_quota_gb: int | None | Unset = UNSET,
        freeze_writes: bool | None | Unset = UNSET,
        rgw_instances: int | None | Unset = UNSET,
        storage_quota_gb: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgStorageView:
        """`PATCH /api/v1/organizations/{organization_id}/storage`.

        :param default_per_bucket_quota_gb: New default per-bucket quota in GB. Applied to *new* buckets.
        :param freeze_writes: Org-wide kill switch. `true` denies all mutating S3 ops across the org until flipped back. Reads stay unaffected.
        :param rgw_instances: RGW gateway replicas.
        :param storage_quota_gb: Org-wide soft cap in GB. Advisory; sum-of-tenant quotas should fit."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/storage",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchOrgStorageRequest(
                        default_per_bucket_quota_gb=default_per_bucket_quota_gb,
                        freeze_writes=freeze_writes,
                        rgw_instances=rgw_instances,
                        storage_quota_gb=storage_quota_gb,
                    ),
                    PatchOrgStorageRequest,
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
        return decode_response(response, OrgStorageView)

    def list_organization_storage_harbors(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[HarborStorageBindingView]:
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

    def update_organization_storage_harbor(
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

    def list_organization_storage_zones(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[StorageZoneView]:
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

    def enable_zone(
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


class OrgStorageWithRawResponse:
    """The methods of :class:`OrgStorage`, returning an :class:`APIResponse`."""

    def __init__(self, resource: OrgStorage) -> None:
        self.retrieve_organization_storage = to_raw_response_wrapper(
            resource.retrieve_organization_storage
        )
        self.update_organization_storage = to_raw_response_wrapper(
            resource.update_organization_storage
        )
        self.list_organization_storage_harbors = to_raw_response_wrapper(
            resource.list_organization_storage_harbors
        )
        self.update_organization_storage_harbor = to_raw_response_wrapper(
            resource.update_organization_storage_harbor
        )
        self.list_organization_storage_zones = to_raw_response_wrapper(
            resource.list_organization_storage_zones
        )
        self.enable_zone = to_raw_response_wrapper(resource.enable_zone)
