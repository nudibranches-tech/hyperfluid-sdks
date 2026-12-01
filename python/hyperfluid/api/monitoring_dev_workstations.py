# this file is @generated
"""Monitoring dev workstations API."""

from __future__ import annotations

import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    DevWorkstationSetupReportResponse,
    LogLevel,
    LogLevelLiteral,
    LogsInclude,
    LogsIncludeLiteral,
    LogStream,
    LogStreamLiteral,
    MetricsRange,
    MetricsRangeLiteral,
    ResourceLogsResponse,
    ResourceMetricsResponse,
    SearchMode,
    SearchModeLiteral,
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
    serialize_query_params,
)


class AsyncMonitoringDevWorkstations(ApiBaseAsync):
    """Monitoring dev workstations API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncMonitoringDevWorkstationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncMonitoringDevWorkstationsWithRawResponse(self)

    async def list_logs(
        self,
        organization_id: UUID,
        workstation_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        search: str | None = None,
        search_mode: SearchMode | SearchModeLiteral | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | LogStreamLiteral | None = None,
        level: LogLevel | LogLevelLiteral | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        include: LogsInclude | LogsIncludeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a dev workstation.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. The window is fitted: read up to now, to its newest 30 days, at least a minute.
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param include: Which parts of the answer to compute: `all` (default), `entries` (one query; `sources` and `histogram` are empty and `skipped`) or `facets` (the two facet queries; `entries` is empty and `skipped`). The answer's `parts` field says what each part holds (ADR-0064 §4.1)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "workstation_id": encode_path_param(
                        "workstation_id", workstation_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "search": search,
                        "search_mode": search_mode,
                        "pod": pod,
                        "container": container,
                        "stream": stream,
                        "level": level,
                        "start": start,
                        "end": end,
                        "limit": limit,
                        "include": include,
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
        return decode_response(response, ResourceLogsResponse)

    async def list_metrics(
        self,
        organization_id: UUID,
        workstation_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get historical resource metrics for a dev workstation.

        Distinct from the owner-only live `/api/dev/workstations/{id}/metrics`
        endpoint: this serves the same PromQL-backed panel set as every other
        monitoring resource, scoped to the workstation's single pod.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "workstation_id": encode_path_param(
                        "workstation_id", workstation_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "from": from_,
                        "to": to,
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
        return decode_response(response, ResourceMetricsResponse)

    async def retrieve_setup_report(
        self,
        organization_id: UUID,
        workstation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DevWorkstationSetupReportResponse:
        """Report on the latest template-setup-script run of a dev workstation."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/setup-report",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "workstation_id": encode_path_param(
                        "workstation_id", workstation_id, "simple", False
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
        return decode_response(response, DevWorkstationSetupReportResponse)


class AsyncMonitoringDevWorkstationsWithRawResponse:
    """The methods of :class:`AsyncMonitoringDevWorkstations`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncMonitoringDevWorkstations) -> None:
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)
        self.list_metrics = async_to_raw_response_wrapper(resource.list_metrics)
        self.retrieve_setup_report = async_to_raw_response_wrapper(
            resource.retrieve_setup_report
        )


class MonitoringDevWorkstations(ApiBaseSync):
    """Monitoring dev workstations API."""

    @property
    def with_raw_response(self) -> MonitoringDevWorkstationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return MonitoringDevWorkstationsWithRawResponse(self)

    def list_logs(
        self,
        organization_id: UUID,
        workstation_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        search: str | None = None,
        search_mode: SearchMode | SearchModeLiteral | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | LogStreamLiteral | None = None,
        level: LogLevel | LogLevelLiteral | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        include: LogsInclude | LogsIncludeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a dev workstation.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. The window is fitted: read up to now, to its newest 30 days, at least a minute.
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param include: Which parts of the answer to compute: `all` (default), `entries` (one query; `sources` and `histogram` are empty and `skipped`) or `facets` (the two facet queries; `entries` is empty and `skipped`). The answer's `parts` field says what each part holds (ADR-0064 §4.1)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "workstation_id": encode_path_param(
                        "workstation_id", workstation_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "search": search,
                        "search_mode": search_mode,
                        "pod": pod,
                        "container": container,
                        "stream": stream,
                        "level": level,
                        "start": start,
                        "end": end,
                        "limit": limit,
                        "include": include,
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
        return decode_response(response, ResourceLogsResponse)

    def list_metrics(
        self,
        organization_id: UUID,
        workstation_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get historical resource metrics for a dev workstation.

        Distinct from the owner-only live `/api/dev/workstations/{id}/metrics`
        endpoint: this serves the same PromQL-backed panel set as every other
        monitoring resource, scoped to the workstation's single pod.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "workstation_id": encode_path_param(
                        "workstation_id", workstation_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "from": from_,
                        "to": to,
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
        return decode_response(response, ResourceMetricsResponse)

    def retrieve_setup_report(
        self,
        organization_id: UUID,
        workstation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DevWorkstationSetupReportResponse:
        """Report on the latest template-setup-script run of a dev workstation."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/dev-workstations/{workstation_id}/setup-report",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "workstation_id": encode_path_param(
                        "workstation_id", workstation_id, "simple", False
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
        return decode_response(response, DevWorkstationSetupReportResponse)


class MonitoringDevWorkstationsWithRawResponse:
    """The methods of :class:`MonitoringDevWorkstations`, returning an :class:`APIResponse`."""

    def __init__(self, resource: MonitoringDevWorkstations) -> None:
        self.list_logs = to_raw_response_wrapper(resource.list_logs)
        self.list_metrics = to_raw_response_wrapper(resource.list_metrics)
        self.retrieve_setup_report = to_raw_response_wrapper(
            resource.retrieve_setup_report
        )
