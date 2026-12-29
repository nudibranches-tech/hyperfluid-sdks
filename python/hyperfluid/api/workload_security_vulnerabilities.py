# this file is @generated
"""Workload security vulnerabilities API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    VulnerabilityExport,
    VulnerabilityExportFormat,
    VulnerabilityExportFormatLiteral,
    VulnerabilityExportRequest,
    WorkloadSelector,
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

if t.TYPE_CHECKING:
    from ..models import (
        WorkloadSelectorParam,
    )


class AsyncWorkloadSecurityVulnerabilities(ApiBaseAsync):
    """Workload security vulnerabilities API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncWorkloadSecurityVulnerabilitiesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncWorkloadSecurityVulnerabilitiesWithRawResponse(self)

    async def export_harbor_vulnerabilities(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        format: VulnerabilityExportFormat
        | VulnerabilityExportFormatLiteral
        | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VulnerabilityExport:
        """Every vulnerability found in one environment's workloads.

        :param format: `json` (default), `csv` or `markdown`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/vulnerabilities/export",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "format": format,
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
        return decode_response(response, VulnerabilityExport)

    async def export_selected_vulnerabilities(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        workloads: t.Sequence[WorkloadSelector | WorkloadSelectorParam],
        format: VulnerabilityExportFormat
        | VulnerabilityExportFormatLiteral
        | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VulnerabilityExport:
        """The vulnerabilities of the named workloads of one environment.

        :param workloads: At least one."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/vulnerabilities/export",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    VulnerabilityExportRequest(
                        format=format,
                        workloads=workloads,
                    ),
                    VulnerabilityExportRequest,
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
        return decode_response(response, VulnerabilityExport)

    async def export_org_vulnerabilities(
        self,
        organization_id: UUID,
        *,
        format: VulnerabilityExportFormat
        | VulnerabilityExportFormatLiteral
        | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VulnerabilityExport:
        """Every vulnerability found in the organization's workloads, one entry per
        CVE, package and installed version, with the workloads it affects. Images
        without a usable scan are named in the file.

        :param format: `json` (default), `csv` or `markdown`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/vulnerabilities/export",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "format": format,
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
        return decode_response(response, VulnerabilityExport)


class AsyncWorkloadSecurityVulnerabilitiesWithRawResponse:
    """The methods of :class:`AsyncWorkloadSecurityVulnerabilities`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncWorkloadSecurityVulnerabilities) -> None:
        self.export_harbor_vulnerabilities = async_to_raw_response_wrapper(
            resource.export_harbor_vulnerabilities
        )
        self.export_selected_vulnerabilities = async_to_raw_response_wrapper(
            resource.export_selected_vulnerabilities
        )
        self.export_org_vulnerabilities = async_to_raw_response_wrapper(
            resource.export_org_vulnerabilities
        )


class WorkloadSecurityVulnerabilities(ApiBaseSync):
    """Workload security vulnerabilities API."""

    @property
    def with_raw_response(self) -> WorkloadSecurityVulnerabilitiesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return WorkloadSecurityVulnerabilitiesWithRawResponse(self)

    def export_harbor_vulnerabilities(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        format: VulnerabilityExportFormat
        | VulnerabilityExportFormatLiteral
        | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VulnerabilityExport:
        """Every vulnerability found in one environment's workloads.

        :param format: `json` (default), `csv` or `markdown`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/vulnerabilities/export",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "format": format,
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
        return decode_response(response, VulnerabilityExport)

    def export_selected_vulnerabilities(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        workloads: t.Sequence[WorkloadSelector | WorkloadSelectorParam],
        format: VulnerabilityExportFormat
        | VulnerabilityExportFormatLiteral
        | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VulnerabilityExport:
        """The vulnerabilities of the named workloads of one environment.

        :param workloads: At least one."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/vulnerabilities/export",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    VulnerabilityExportRequest(
                        format=format,
                        workloads=workloads,
                    ),
                    VulnerabilityExportRequest,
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
        return decode_response(response, VulnerabilityExport)

    def export_org_vulnerabilities(
        self,
        organization_id: UUID,
        *,
        format: VulnerabilityExportFormat
        | VulnerabilityExportFormatLiteral
        | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VulnerabilityExport:
        """Every vulnerability found in the organization's workloads, one entry per
        CVE, package and installed version, with the workloads it affects. Images
        without a usable scan are named in the file.

        :param format: `json` (default), `csv` or `markdown`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/vulnerabilities/export",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "format": format,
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
        return decode_response(response, VulnerabilityExport)


class WorkloadSecurityVulnerabilitiesWithRawResponse:
    """The methods of :class:`WorkloadSecurityVulnerabilities`, returning an :class:`APIResponse`."""

    def __init__(self, resource: WorkloadSecurityVulnerabilities) -> None:
        self.export_harbor_vulnerabilities = to_raw_response_wrapper(
            resource.export_harbor_vulnerabilities
        )
        self.export_selected_vulnerabilities = to_raw_response_wrapper(
            resource.export_selected_vulnerabilities
        )
        self.export_org_vulnerabilities = to_raw_response_wrapper(
            resource.export_org_vulnerabilities
        )
