# this file is @generated
"""Quotas API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ListQuotaProfilesResponse,
    OrganizationQuotaResponse,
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


class AsyncQuotas(ApiBaseAsync):
    """Quotas API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncQuotasWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncQuotasWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationQuotaResponse:
        """Get quota overview for an organization (profile + current usage)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/quotas",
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
        return decode_response(response, OrganizationQuotaResponse)

    async def list_quota_profiles(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListQuotaProfilesResponse:
        """List all available quota profiles (plans)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/quota-profiles",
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
        return decode_response(response, ListQuotaProfilesResponse)


class AsyncQuotasWithRawResponse:
    """The methods of :class:`AsyncQuotas`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncQuotas) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.list_quota_profiles = async_to_raw_response_wrapper(
            resource.list_quota_profiles
        )


class Quotas(ApiBaseSync):
    """Quotas API."""

    @property
    def with_raw_response(self) -> QuotasWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return QuotasWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationQuotaResponse:
        """Get quota overview for an organization (profile + current usage)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/quotas",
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
        return decode_response(response, OrganizationQuotaResponse)

    def list_quota_profiles(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListQuotaProfilesResponse:
        """List all available quota profiles (plans)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/quota-profiles",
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
        return decode_response(response, ListQuotaProfilesResponse)


class QuotasWithRawResponse:
    """The methods of :class:`Quotas`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Quotas) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.list_quota_profiles = to_raw_response_wrapper(resource.list_quota_profiles)
