# this file is @generated
"""Workload security settings API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    OrgWorkloadScanSettingsResponse,
    SetOrgSettingsBody,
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


class AsyncWorkloadSecuritySettings(ApiBaseAsync):
    """Workload security settings API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncWorkloadSecuritySettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncWorkloadSecuritySettingsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgWorkloadScanSettingsResponse:
        """`GET /api/v1/organizations/{organization_id}/workload-security/settings`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/settings",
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
        return decode_response(response, OrgWorkloadScanSettingsResponse)

    async def update(
        self,
        organization_id: UUID,
        *,
        scan_interval_hours: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgWorkloadScanSettingsResponse:
        """`PUT /api/v1/organizations/{organization_id}/workload-security/settings`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/workload-security/settings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetOrgSettingsBody(
                        scan_interval_hours=scan_interval_hours,
                    ),
                    SetOrgSettingsBody,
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
        return decode_response(response, OrgWorkloadScanSettingsResponse)


class AsyncWorkloadSecuritySettingsWithRawResponse:
    """The methods of :class:`AsyncWorkloadSecuritySettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncWorkloadSecuritySettings) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.update = async_to_raw_response_wrapper(resource.update)


class WorkloadSecuritySettings(ApiBaseSync):
    """Workload security settings API."""

    @property
    def with_raw_response(self) -> WorkloadSecuritySettingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return WorkloadSecuritySettingsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgWorkloadScanSettingsResponse:
        """`GET /api/v1/organizations/{organization_id}/workload-security/settings`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/settings",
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
        return decode_response(response, OrgWorkloadScanSettingsResponse)

    def update(
        self,
        organization_id: UUID,
        *,
        scan_interval_hours: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgWorkloadScanSettingsResponse:
        """`PUT /api/v1/organizations/{organization_id}/workload-security/settings`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/workload-security/settings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetOrgSettingsBody(
                        scan_interval_hours=scan_interval_hours,
                    ),
                    SetOrgSettingsBody,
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
        return decode_response(response, OrgWorkloadScanSettingsResponse)


class WorkloadSecuritySettingsWithRawResponse:
    """The methods of :class:`WorkloadSecuritySettings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: WorkloadSecuritySettings) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.update = to_raw_response_wrapper(resource.update)
