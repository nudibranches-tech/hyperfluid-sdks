# this file is @generated
"""Organizations API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CheckOrganizationNameAvailabilityResponseData,
    CreateOrganizationRequestBody,
    Org,
    OrganizationOverviewResponse,
    SetOrganizationLogsRetentionRequestBody,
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
    serialize_query_params,
)


class AsyncOrganizations(ApiBaseAsync):
    """Organizations API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncOrganizationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncOrganizationsWithRawResponse(self)

    async def list(
        self,
        *,
        name: str | None = None,
        slug: str | None = None,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[Org]:
        """`GET /api/v1/organizations`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations",
                query_params=serialize_query_params(
                    {
                        "name": name,
                        "slug": slug,
                        "limit": limit,
                        "offset": offset,
                    },
                ),
                security=[["shared_secret"]],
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
        return decode_response(response, list[Org])

    async def create_crd(
        self,
        *,
        name: str,
        slug: str,
        quota_profile_slug: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/crd`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/crd",
                json_body=to_json_value(
                    CreateOrganizationRequestBody(
                        name=name,
                        quota_profile_slug=quota_profile_slug,
                        slug=slug,
                    ),
                    CreateOrganizationRequestBody,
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

    async def check_name_availability(
        self,
        *,
        slug: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CheckOrganizationNameAvailabilityResponseData:
        """`GET /api/v1/organizations/name-availability`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/name-availability",
                query_params=serialize_query_params(
                    {
                        "slug": slug,
                    },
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
        return decode_response(response, CheckOrganizationNameAvailabilityResponseData)

    async def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Org:
        """`GET /api/v1/organizations/{organization_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                security=[["shared_secret"]],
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
        return decode_response(response, Org)

    async def delete_crd(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/crd",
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

    async def update_logs_retention(
        self,
        organization_id: UUID,
        *,
        logs_retention_days: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Org:
        """Set (or clear) the org's per-org logs retention (ADR-0020).

        This is a query-time visibility clamp: the console never surfaces logs older
        than `logs_retention_days` to the org's members. Disk retention stays global
        (30d) — VictoriaLogs OSS has no per-tenant disk retention. `null` clears the
        clamp; a value must be within `1..=30`.

        Gated by `Permission::OrganizationUpdate` ("Change organization settings") —
        the same permission any org-settings mutation requires — plus the org
        member guard, mirroring the org detail route's scope."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/logs-retention",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                security=[["shared_secret"]],
                json_body=to_json_value(
                    SetOrganizationLogsRetentionRequestBody(
                        logs_retention_days=logs_retention_days,
                    ),
                    SetOrganizationLogsRetentionRequestBody,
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
        return decode_response(response, Org)

    async def retrieve_overview(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationOverviewResponse:
        """`GET /api/v1/organizations/{organization_id}/overview`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/overview",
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
        return decode_response(response, OrganizationOverviewResponse)


class AsyncOrganizationsWithRawResponse:
    """The methods of :class:`AsyncOrganizations`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncOrganizations) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.check_name_availability = async_to_raw_response_wrapper(
            resource.check_name_availability
        )
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.update_logs_retention = async_to_raw_response_wrapper(
            resource.update_logs_retention
        )
        self.retrieve_overview = async_to_raw_response_wrapper(
            resource.retrieve_overview
        )


class Organizations(ApiBaseSync):
    """Organizations API."""

    @property
    def with_raw_response(self) -> OrganizationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return OrganizationsWithRawResponse(self)

    def list(
        self,
        *,
        name: str | None = None,
        slug: str | None = None,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[Org]:
        """`GET /api/v1/organizations`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations",
                query_params=serialize_query_params(
                    {
                        "name": name,
                        "slug": slug,
                        "limit": limit,
                        "offset": offset,
                    },
                ),
                security=[["shared_secret"]],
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
        return decode_response(response, list[Org])

    def create_crd(
        self,
        *,
        name: str,
        slug: str,
        quota_profile_slug: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/crd`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/crd",
                json_body=to_json_value(
                    CreateOrganizationRequestBody(
                        name=name,
                        quota_profile_slug=quota_profile_slug,
                        slug=slug,
                    ),
                    CreateOrganizationRequestBody,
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

    def check_name_availability(
        self,
        *,
        slug: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CheckOrganizationNameAvailabilityResponseData:
        """`GET /api/v1/organizations/name-availability`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/name-availability",
                query_params=serialize_query_params(
                    {
                        "slug": slug,
                    },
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
        return decode_response(response, CheckOrganizationNameAvailabilityResponseData)

    def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Org:
        """`GET /api/v1/organizations/{organization_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                security=[["shared_secret"]],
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
        return decode_response(response, Org)

    def delete_crd(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/crd",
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

    def update_logs_retention(
        self,
        organization_id: UUID,
        *,
        logs_retention_days: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Org:
        """Set (or clear) the org's per-org logs retention (ADR-0020).

        This is a query-time visibility clamp: the console never surfaces logs older
        than `logs_retention_days` to the org's members. Disk retention stays global
        (30d) — VictoriaLogs OSS has no per-tenant disk retention. `null` clears the
        clamp; a value must be within `1..=30`.

        Gated by `Permission::OrganizationUpdate` ("Change organization settings") —
        the same permission any org-settings mutation requires — plus the org
        member guard, mirroring the org detail route's scope."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/logs-retention",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                security=[["shared_secret"]],
                json_body=to_json_value(
                    SetOrganizationLogsRetentionRequestBody(
                        logs_retention_days=logs_retention_days,
                    ),
                    SetOrganizationLogsRetentionRequestBody,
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
        return decode_response(response, Org)

    def retrieve_overview(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationOverviewResponse:
        """`GET /api/v1/organizations/{organization_id}/overview`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/overview",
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
        return decode_response(response, OrganizationOverviewResponse)


class OrganizationsWithRawResponse:
    """The methods of :class:`Organizations`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Organizations) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.check_name_availability = to_raw_response_wrapper(
            resource.check_name_availability
        )
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.update_logs_retention = to_raw_response_wrapper(
            resource.update_logs_retention
        )
        self.retrieve_overview = to_raw_response_wrapper(resource.retrieve_overview)
