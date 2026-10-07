# this file is @generated
"""Monitoring API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BifrostEventDto,
    BifrostEventsResponse,
    BifrostEventStatus,
    BifrostOverviewResponse,
    BifrostProtocol,
    BifrostTimeseriesResponse,
    BifrostTopResponse,
    ContainerAppVolumesResponse,
    CustomMetricNamesResponse,
    CustomMetricsQueryRequest,
    CustomMetricsQueryResponse,
    DevWorkstationSetupReportResponse,
    GithubRunnerPoolEgressFlowsResponse,
    LogLevel,
    LogStream,
    MetricsRange,
    MetricsRangeLiteral,
    NextflowPodRole,
    ResourceLogsResponse,
    ResourceMetricsResponse,
    SearchMode,
    TimeseriesMetric,
    TopDimension,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pagination import (
    AsyncPaginator,
    CursorPaging,
    SyncPage,
    async_first_page,
    first_page,
)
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


class AsyncMonitoring(ApiBaseAsync):
    """Monitoring API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncMonitoringWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncMonitoringWithRawResponse(self)

    async def list_ai_agent_metrics(
        self,
        organization_id: UUID,
        agent_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for an AI agent — the routing pod and every capability it dispatches to.

        One target covering several pods on purpose: an agent is a routing pod plus one per
        capability, and a dashboard showing only the router would describe the part that does
        the least. The series are named after the agent and its capabilities rather than after
        pods, so the legend reads like the Capabilities tab.

        There is deliberately no matching `/logs` route: an agent's log lines carry the tool
        names, dispatch decisions and preamble fragments that are our machinery rather than
        anything the person who owns the agent can act on."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/ai-agents/{agent_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "agent_id": encode_path_param(
                        "agent_id", agent_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    async def list_airflow_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for an Airflow environment's component pods
        (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are
        out of scope — see `MonitoringTarget::AirflowEnvironment`.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/airflows/{instance_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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

    def list_bifrost_events(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        protocol: BifrostProtocol | None = None,
        status: BifrostEventStatus | None = None,
        cursor: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[BifrostEventDto, BifrostEventsResponse]:
        """Get the Bifrost data-consumption audit event feed (paginated, newest
        first). Restricted to organization editors/admins — the per-event feed
        names who touched sensitive data (mirrors `get_monitoring_logs`'s gate).

        :param search: Free-text search, matched case-insensitively as a substring against the raw event line (fingerprint/table/principal — whichever field the term appears in).
        :param cursor: Opaque pagination cursor from a previous page's `next_cursor`. Absent for the first page.
        :param limit: Page size, clamped to 1..=500 (default 100)."""

        async def fetch(page_param: str | None) -> BifrostEventsResponse:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/monitoring/bifrost/events",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "range": range,
                            "search": search,
                            "protocol": protocol,
                            "status": status,
                            "cursor": page_param,
                            "limit": limit,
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
            return decode_response(response, BifrostEventsResponse)

        paging = CursorPaging[BifrostEventsResponse, BifrostEventDto](
            items=lambda body: body.events,
            next_cursor=lambda body: body.next_cursor,
        )
        return AsyncPaginator(lambda: async_first_page(fetch, cursor, paging))

    async def retrieve_bifrost_overview(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BifrostOverviewResponse:
        """Get Bifrost data-consumption KPI aggregates for an organization."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/bifrost/overview",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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
        return decode_response(response, BifrostOverviewResponse)

    async def list_bifrost_timeseries(
        self,
        organization_id: UUID,
        *,
        metric: TimeseriesMetric,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BifrostTimeseriesResponse:
        """Get Bifrost data-consumption volume over time, broken down by protocol."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/bifrost/timeseries",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "metric": metric,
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
        return decode_response(response, BifrostTimeseriesResponse)

    async def retrieve_bifrost_top(
        self,
        organization_id: UUID,
        *,
        dimension: TopDimension,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BifrostTopResponse:
        """Get Bifrost data-consumption top-N breakdown by table, principal,
        protocol, or sensitivity tier.

        `dimension=tier` is NOT a LogsQL grouping (Bifrost events carry no
        sensitivity tier — classification lives in Console/Vauban, not Bifrost):
        this handler runs the `table` grouping and joins each table's tier from
        `table_classifications_service` at read time (ADR-0022), bucketing any
        table with no classification row as `"unclassified"` — never fabricated."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/bifrost/top",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "dimension": dimension,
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
        return decode_response(response, BifrostTopResponse)

    async def list_compute_dock_logs(
        self,
        organization_id: UUID,
        compute_dock_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a Compute Dock (all its pods in the org namespace).

        Ownership check is copied verbatim from the metrics twin; scoping filters by
        the harbor's workload namespace and the
        `hyperfluid.nudibranches.tech/compute-dock` pod label.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/compute-docks/{compute_dock_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "compute_dock_id": encode_path_param(
                        "compute_dock_id", compute_dock_id, "simple", False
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

    async def list_compute_dock_metrics(
        self,
        organization_id: UUID,
        compute_dock_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get historical resource metrics for a Compute Dock.

        A dock spans many pods (login, REST API, slurmctld, worker `slurmd`), all
        stamped with the `hyperfluid.nudibranches.tech/compute-dock` pod label; the
        PromQL panels join series against that label in the org namespace."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/compute-docks/{compute_dock_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "compute_dock_id": encode_path_param(
                        "compute_dock_id", compute_dock_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    async def list_container_app_custom_metrics_names(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomMetricNamesResponse:
        """List the metric names a container app exposes.

        Names come from the app's own `spec.metrics` endpoint, as collected by the
        `tenant-apps` scrape job. Empty when the app declares no metrics endpoint or
        has not been scraped in the window."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/names",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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
        return decode_response(response, CustomMetricNamesResponse)

    async def custom_metrics_query_container_app(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        query: str,
        range: MetricsRange | MetricsRangeLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomMetricsQueryResponse:
        """Run a PromQL query over a container app's own custom metrics.

        This is the one place a caller-written PromQL expression reaches the metrics
        store (ADR-0051). It cannot read anything but this app's series: the store
        applies `{job="tenant-apps",namespace=…,container_app=…}` to every selector
        of the query. Malformed PromQL is a 400 carrying the store's message.

        :param query: A PromQL expression, at most 2000 characters. Every series selector in it is confined, server-side, to this app's own series."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/query",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                json_body=to_json_value(
                    CustomMetricsQueryRequest(
                        query=query,
                        range=t.cast("MetricsRange", range),
                    ),
                    CustomMetricsQueryRequest,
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
        return decode_response(response, CustomMetricsQueryResponse)

    async def list_container_app_logs(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a container app deployment.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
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

    async def list_container_app_metrics(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for a container app deployment."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    async def list_container_app_volumes(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContainerAppVolumesResponse:
        """Current fill of each persistent volume of a container app, from the
        kubelet's volume stats — the "how full is my disk" figure the Environment
        tab shows beside every `spec.persistence` entry.

        Claims are addressed by their exact name (`<app>-<volume>`, the operator's
        naming, shared through `hf_lib_domain_caas::persistence`) rather than by a
        label join, so an app whose slug is a prefix of another's never picks up
        the neighbour's volume. A volume without a recent sample — the kubelet only
        reports a claim while a pod has it mounted, so a stopped app goes quiet —
        comes back with `null` figures; a metrics-store failure is a 5xx, never a
        row of nulls."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/volumes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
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
        return decode_response(response, ContainerAppVolumesResponse)

    async def list_data_dock_logs(
        self,
        organization_id: UUID,
        data_dock_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a Trino data dock (its whole dedicated namespace).

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/data-docks/{data_dock_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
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

    async def list_data_dock_metrics(
        self,
        organization_id: UUID,
        data_dock_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for a Trino data dock."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/data-docks/{data_dock_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    async def list_dev_workstation_logs(
        self,
        organization_id: UUID,
        workstation_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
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
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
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

    async def list_dev_workstation_metrics(
        self,
        organization_id: UUID,
        workstation_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get historical resource metrics for a dev workstation.

        Distinct from the owner-only live `/api/dev/workstations/{id}/metrics`
        endpoint: this serves the same PromQL-backed panel set as every other
        monitoring resource, scoped to the workstation's single pod."""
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

    async def retrieve_dev_workstation_setup_report(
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

    async def list_harbor_github_runner_egress_flows(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        since_secs: int | None = None,
        verdict: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GithubRunnerPoolEgressFlowsResponse:
        """Get aggregated egress flows for one CI Farm runner pool.

        The `dropped` rows are the product point: a runner runs behind a
        default-deny egress policy, and a destination that is not allow-listed does
        not fail fast — DNS resolves, the TCP connect blackholes, and the workflow
        step burns its connect timeout (five minutes per attempt) before saying
        anything useful. This endpoint is how that becomes visible, and a `fqdn`
        row is directly actionable: adding it to the pool's `extra_egress_fqdns`
        (`PATCH` on the pool) re-renders the CiliumNetworkPolicy.

        A pool that has not run anything yet answers **200 with an empty list** —
        there is simply nothing in the relay's window for it.

        :param since_secs: Lookback window in seconds. Default 900 (15 min), clamped to [`MAX_SINCE_SECS`].
        :param verdict: `all` (default) | `forwarded` | `dropped`. Any other value is a 400."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/egress-flows",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
                },
                query_params=serialize_query_params(
                    {
                        "since_secs": since_secs,
                        "verdict": verdict,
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
        return decode_response(response, GithubRunnerPoolEgressFlowsResponse)

    async def list_harbor_github_runner_logs(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get logs for one CI Farm runner pool.

        Scoped to the pool, not to its namespace: the log filter matches the
        `hyperfluid.io/github-runner` pod label, so a sibling pool sharing the
        namespace contributes nothing.

        Same provisioning rule as the metrics sibling — a pool whose runners have
        not started yet answers **200 with an empty entry list** rather than 404, so
        the logs tab renders its empty state while the pool provisions.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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

    async def list_harbor_github_runner_metrics(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for one CI Farm runner pool.

        A pool that exists but is still provisioning answers **200 with every panel
        present and each `series` empty**, not 404 and not 500: the panel grid is
        rendered from the catalog, so an empty chart grid is the honest rendering
        of "no data yet" and it is the same grid that fills in once ARC's listener
        comes online. A pool that does not exist, or belongs to another harbor or
        another organization, is a 404."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    async def list_hf_key_value_cach_logs(
        self,
        organization_id: UUID,
        cache_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a Valkey cache (HfKeyValueCache).

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/hf-key-value-caches/{cache_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cache_id": encode_path_param(
                        "cache_id", cache_id, "simple", False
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

    async def list_hf_key_value_cach_metrics(
        self,
        organization_id: UUID,
        cache_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for a Valkey cache (HfKeyValueCache)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/hf-key-value-caches/{cache_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cache_id": encode_path_param(
                        "cache_id", cache_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    async def list_kafka_service_logs(
        self,
        organization_id: UUID,
        kafka_service_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a Kafka service.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/kafka-services/{kafka_service_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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

    async def list_kafka_service_metrics(
        self,
        organization_id: UUID,
        kafka_service_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for a Kafka service."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/kafka-services/{kafka_service_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    async def list_logs(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get org-level logs across all of the organization's namespaces.

        Restricted to organization editors/admins: viewers keep the per-resource
        logs tabs, but the org-wide view spans every namespace (including the CNPG
        pods) and is refused outright for non-editors instead of redacted.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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

    async def list_managed_postgresql_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a managed PostgreSQL instance.

        Sensitive-line parity with the live SSE path: non-editor members get the
        same `is_sensitive_postgres_log` redaction the streaming endpoint applies.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/managed-postgresqls/{instance_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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

    async def list_managed_postgresql_metrics(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for a managed PostgreSQL instance."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/managed-postgresqls/{instance_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    async def list_model_serving_logs(
        self,
        organization_id: UUID,
        name: str,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a model serving deployment.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/model-servings/{name}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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

    async def list_model_serving_metrics(
        self,
        organization_id: UUID,
        name: str,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for a model serving deployment."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/model-servings/{name}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    async def list_nextflow_run_logs(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        role: NextflowPodRole | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get the logs of one Nextflow run: its head, its task pods (including the
        ones Nextflow already deleted) and its cleanup Job.

        A run whose head has not been scheduled yet (no task namespace on its CR)
        answers **200 with an empty entry list**, so the Logs tab shows its empty
        state instead of an error while the run is queued.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param role: Only the pods of this role: `head` (the `nextflow run` console output), `task` or `cleanup`. Omitted: every pod of the run."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/nextflows/{nextflow_id}/runs/{run_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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
                        "role": role,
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

    async def retrieve_overview(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get org-level monitoring overview."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/overview",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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


class AsyncMonitoringWithRawResponse:
    """The methods of :class:`AsyncMonitoring`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncMonitoring) -> None:
        self.list_ai_agent_metrics = async_to_raw_response_wrapper(
            resource.list_ai_agent_metrics
        )
        self.list_airflow_logs = async_to_raw_response_wrapper(
            resource.list_airflow_logs
        )
        self.list_bifrost_events = async_to_raw_response_wrapper(
            resource.list_bifrost_events
        )
        self.retrieve_bifrost_overview = async_to_raw_response_wrapper(
            resource.retrieve_bifrost_overview
        )
        self.list_bifrost_timeseries = async_to_raw_response_wrapper(
            resource.list_bifrost_timeseries
        )
        self.retrieve_bifrost_top = async_to_raw_response_wrapper(
            resource.retrieve_bifrost_top
        )
        self.list_compute_dock_logs = async_to_raw_response_wrapper(
            resource.list_compute_dock_logs
        )
        self.list_compute_dock_metrics = async_to_raw_response_wrapper(
            resource.list_compute_dock_metrics
        )
        self.list_container_app_custom_metrics_names = async_to_raw_response_wrapper(
            resource.list_container_app_custom_metrics_names
        )
        self.custom_metrics_query_container_app = async_to_raw_response_wrapper(
            resource.custom_metrics_query_container_app
        )
        self.list_container_app_logs = async_to_raw_response_wrapper(
            resource.list_container_app_logs
        )
        self.list_container_app_metrics = async_to_raw_response_wrapper(
            resource.list_container_app_metrics
        )
        self.list_container_app_volumes = async_to_raw_response_wrapper(
            resource.list_container_app_volumes
        )
        self.list_data_dock_logs = async_to_raw_response_wrapper(
            resource.list_data_dock_logs
        )
        self.list_data_dock_metrics = async_to_raw_response_wrapper(
            resource.list_data_dock_metrics
        )
        self.list_dev_workstation_logs = async_to_raw_response_wrapper(
            resource.list_dev_workstation_logs
        )
        self.list_dev_workstation_metrics = async_to_raw_response_wrapper(
            resource.list_dev_workstation_metrics
        )
        self.retrieve_dev_workstation_setup_report = async_to_raw_response_wrapper(
            resource.retrieve_dev_workstation_setup_report
        )
        self.list_harbor_github_runner_egress_flows = async_to_raw_response_wrapper(
            resource.list_harbor_github_runner_egress_flows
        )
        self.list_harbor_github_runner_logs = async_to_raw_response_wrapper(
            resource.list_harbor_github_runner_logs
        )
        self.list_harbor_github_runner_metrics = async_to_raw_response_wrapper(
            resource.list_harbor_github_runner_metrics
        )
        self.list_hf_key_value_cach_logs = async_to_raw_response_wrapper(
            resource.list_hf_key_value_cach_logs
        )
        self.list_hf_key_value_cach_metrics = async_to_raw_response_wrapper(
            resource.list_hf_key_value_cach_metrics
        )
        self.list_kafka_service_logs = async_to_raw_response_wrapper(
            resource.list_kafka_service_logs
        )
        self.list_kafka_service_metrics = async_to_raw_response_wrapper(
            resource.list_kafka_service_metrics
        )
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)
        self.list_managed_postgresql_logs = async_to_raw_response_wrapper(
            resource.list_managed_postgresql_logs
        )
        self.list_managed_postgresql_metrics = async_to_raw_response_wrapper(
            resource.list_managed_postgresql_metrics
        )
        self.list_model_serving_logs = async_to_raw_response_wrapper(
            resource.list_model_serving_logs
        )
        self.list_model_serving_metrics = async_to_raw_response_wrapper(
            resource.list_model_serving_metrics
        )
        self.list_nextflow_run_logs = async_to_raw_response_wrapper(
            resource.list_nextflow_run_logs
        )
        self.retrieve_overview = async_to_raw_response_wrapper(
            resource.retrieve_overview
        )


class Monitoring(ApiBaseSync):
    """Monitoring API."""

    @property
    def with_raw_response(self) -> MonitoringWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return MonitoringWithRawResponse(self)

    def list_ai_agent_metrics(
        self,
        organization_id: UUID,
        agent_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for an AI agent — the routing pod and every capability it dispatches to.

        One target covering several pods on purpose: an agent is a routing pod plus one per
        capability, and a dashboard showing only the router would describe the part that does
        the least. The series are named after the agent and its capabilities rather than after
        pods, so the legend reads like the Capabilities tab.

        There is deliberately no matching `/logs` route: an agent's log lines carry the tool
        names, dispatch decisions and preamble fragments that are our machinery rather than
        anything the person who owns the agent can act on."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/ai-agents/{agent_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "agent_id": encode_path_param(
                        "agent_id", agent_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    def list_airflow_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for an Airflow environment's component pods
        (api-server/scheduler/dag-processor/triggerer/db-migrate). Task pods are
        out of scope — see `MonitoringTarget::AirflowEnvironment`.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/airflows/{instance_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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

    def list_bifrost_events(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        protocol: BifrostProtocol | None = None,
        status: BifrostEventStatus | None = None,
        cursor: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SyncPage[BifrostEventDto, BifrostEventsResponse]:
        """Get the Bifrost data-consumption audit event feed (paginated, newest
        first). Restricted to organization editors/admins — the per-event feed
        names who touched sensitive data (mirrors `get_monitoring_logs`'s gate).

        :param search: Free-text search, matched case-insensitively as a substring against the raw event line (fingerprint/table/principal — whichever field the term appears in).
        :param cursor: Opaque pagination cursor from a previous page's `next_cursor`. Absent for the first page.
        :param limit: Page size, clamped to 1..=500 (default 100)."""

        def fetch(page_param: str | None) -> BifrostEventsResponse:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/monitoring/bifrost/events",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "range": range,
                            "search": search,
                            "protocol": protocol,
                            "status": status,
                            "cursor": page_param,
                            "limit": limit,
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
            return decode_response(response, BifrostEventsResponse)

        paging = CursorPaging[BifrostEventsResponse, BifrostEventDto](
            items=lambda body: body.events,
            next_cursor=lambda body: body.next_cursor,
        )
        return first_page(fetch, cursor, paging)

    def retrieve_bifrost_overview(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BifrostOverviewResponse:
        """Get Bifrost data-consumption KPI aggregates for an organization."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/bifrost/overview",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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
        return decode_response(response, BifrostOverviewResponse)

    def list_bifrost_timeseries(
        self,
        organization_id: UUID,
        *,
        metric: TimeseriesMetric,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BifrostTimeseriesResponse:
        """Get Bifrost data-consumption volume over time, broken down by protocol."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/bifrost/timeseries",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "metric": metric,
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
        return decode_response(response, BifrostTimeseriesResponse)

    def retrieve_bifrost_top(
        self,
        organization_id: UUID,
        *,
        dimension: TopDimension,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BifrostTopResponse:
        """Get Bifrost data-consumption top-N breakdown by table, principal,
        protocol, or sensitivity tier.

        `dimension=tier` is NOT a LogsQL grouping (Bifrost events carry no
        sensitivity tier — classification lives in Console/Vauban, not Bifrost):
        this handler runs the `table` grouping and joins each table's tier from
        `table_classifications_service` at read time (ADR-0022), bucketing any
        table with no classification row as `"unclassified"` — never fabricated."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/bifrost/top",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "dimension": dimension,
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
        return decode_response(response, BifrostTopResponse)

    def list_compute_dock_logs(
        self,
        organization_id: UUID,
        compute_dock_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a Compute Dock (all its pods in the org namespace).

        Ownership check is copied verbatim from the metrics twin; scoping filters by
        the harbor's workload namespace and the
        `hyperfluid.nudibranches.tech/compute-dock` pod label.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/compute-docks/{compute_dock_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "compute_dock_id": encode_path_param(
                        "compute_dock_id", compute_dock_id, "simple", False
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

    def list_compute_dock_metrics(
        self,
        organization_id: UUID,
        compute_dock_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get historical resource metrics for a Compute Dock.

        A dock spans many pods (login, REST API, slurmctld, worker `slurmd`), all
        stamped with the `hyperfluid.nudibranches.tech/compute-dock` pod label; the
        PromQL panels join series against that label in the org namespace."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/compute-docks/{compute_dock_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "compute_dock_id": encode_path_param(
                        "compute_dock_id", compute_dock_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    def list_container_app_custom_metrics_names(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomMetricNamesResponse:
        """List the metric names a container app exposes.

        Names come from the app's own `spec.metrics` endpoint, as collected by the
        `tenant-apps` scrape job. Empty when the app declares no metrics endpoint or
        has not been scraped in the window."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/names",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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
        return decode_response(response, CustomMetricNamesResponse)

    def custom_metrics_query_container_app(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        query: str,
        range: MetricsRange | MetricsRangeLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomMetricsQueryResponse:
        """Run a PromQL query over a container app's own custom metrics.

        This is the one place a caller-written PromQL expression reaches the metrics
        store (ADR-0051). It cannot read anything but this app's series: the store
        applies `{job="tenant-apps",namespace=…,container_app=…}` to every selector
        of the query. Malformed PromQL is a 400 carrying the store's message.

        :param query: A PromQL expression, at most 2000 characters. Every series selector in it is confined, server-side, to this app's own series."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/custom-metrics/query",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                json_body=to_json_value(
                    CustomMetricsQueryRequest(
                        query=query,
                        range=t.cast("MetricsRange", range),
                    ),
                    CustomMetricsQueryRequest,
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
        return decode_response(response, CustomMetricsQueryResponse)

    def list_container_app_logs(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a container app deployment.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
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

    def list_container_app_metrics(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for a container app deployment."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    def list_container_app_volumes(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContainerAppVolumesResponse:
        """Current fill of each persistent volume of a container app, from the
        kubelet's volume stats — the "how full is my disk" figure the Environment
        tab shows beside every `spec.persistence` entry.

        Claims are addressed by their exact name (`<app>-<volume>`, the operator's
        naming, shared through `hf_lib_domain_caas::persistence`) rather than by a
        label join, so an app whose slug is a prefix of another's never picks up
        the neighbour's volume. A volume without a recent sample — the kubelet only
        reports a claim while a pod has it mounted, so a stopped app goes quiet —
        comes back with `null` figures; a metrics-store failure is a 5xx, never a
        row of nulls."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/container-apps/{app_id}/volumes",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "app_id": encode_path_param("app_id", app_id, "simple", False),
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
        return decode_response(response, ContainerAppVolumesResponse)

    def list_data_dock_logs(
        self,
        organization_id: UUID,
        data_dock_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a Trino data dock (its whole dedicated namespace).

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/data-docks/{data_dock_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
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

    def list_data_dock_metrics(
        self,
        organization_id: UUID,
        data_dock_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for a Trino data dock."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/data-docks/{data_dock_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    def list_dev_workstation_logs(
        self,
        organization_id: UUID,
        workstation_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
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
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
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

    def list_dev_workstation_metrics(
        self,
        organization_id: UUID,
        workstation_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get historical resource metrics for a dev workstation.

        Distinct from the owner-only live `/api/dev/workstations/{id}/metrics`
        endpoint: this serves the same PromQL-backed panel set as every other
        monitoring resource, scoped to the workstation's single pod."""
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

    def retrieve_dev_workstation_setup_report(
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

    def list_harbor_github_runner_egress_flows(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        since_secs: int | None = None,
        verdict: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GithubRunnerPoolEgressFlowsResponse:
        """Get aggregated egress flows for one CI Farm runner pool.

        The `dropped` rows are the product point: a runner runs behind a
        default-deny egress policy, and a destination that is not allow-listed does
        not fail fast — DNS resolves, the TCP connect blackholes, and the workflow
        step burns its connect timeout (five minutes per attempt) before saying
        anything useful. This endpoint is how that becomes visible, and a `fqdn`
        row is directly actionable: adding it to the pool's `extra_egress_fqdns`
        (`PATCH` on the pool) re-renders the CiliumNetworkPolicy.

        A pool that has not run anything yet answers **200 with an empty list** —
        there is simply nothing in the relay's window for it.

        :param since_secs: Lookback window in seconds. Default 900 (15 min), clamped to [`MAX_SINCE_SECS`].
        :param verdict: `all` (default) | `forwarded` | `dropped`. Any other value is a 400."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/egress-flows",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
                },
                query_params=serialize_query_params(
                    {
                        "since_secs": since_secs,
                        "verdict": verdict,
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
        return decode_response(response, GithubRunnerPoolEgressFlowsResponse)

    def list_harbor_github_runner_logs(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get logs for one CI Farm runner pool.

        Scoped to the pool, not to its namespace: the log filter matches the
        `hyperfluid.io/github-runner` pod label, so a sibling pool sharing the
        namespace contributes nothing.

        Same provisioning rule as the metrics sibling — a pool whose runners have
        not started yet answers **200 with an empty entry list** rather than 404, so
        the logs tab renders its empty state while the pool provisions.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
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

    def list_harbor_github_runner_metrics(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for one CI Farm runner pool.

        A pool that exists but is still provisioning answers **200 with every panel
        present and each `series` empty**, not 404 and not 500: the panel grid is
        rendered from the catalog, so an empty chart grid is the honest rendering
        of "no data yet" and it is the same grid that fills in once ARC's listener
        comes online. A pool that does not exist, or belongs to another harbor or
        another organization, is a 404."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/github-runners/{name}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    def list_hf_key_value_cach_logs(
        self,
        organization_id: UUID,
        cache_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a Valkey cache (HfKeyValueCache).

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/hf-key-value-caches/{cache_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cache_id": encode_path_param(
                        "cache_id", cache_id, "simple", False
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

    def list_hf_key_value_cach_metrics(
        self,
        organization_id: UUID,
        cache_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for a Valkey cache (HfKeyValueCache)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/hf-key-value-caches/{cache_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cache_id": encode_path_param(
                        "cache_id", cache_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    def list_kafka_service_logs(
        self,
        organization_id: UUID,
        kafka_service_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a Kafka service.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/kafka-services/{kafka_service_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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

    def list_kafka_service_metrics(
        self,
        organization_id: UUID,
        kafka_service_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for a Kafka service."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/kafka-services/{kafka_service_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    def list_logs(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get org-level logs across all of the organization's namespaces.

        Restricted to organization editors/admins: viewers keep the per-resource
        logs tabs, but the org-wide view spans every namespace (including the CNPG
        pods) and is refused outright for non-editors instead of redacted.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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

    def list_managed_postgresql_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a managed PostgreSQL instance.

        Sensitive-line parity with the live SSE path: non-editor members get the
        same `is_sensitive_postgres_log` redaction the streaming endpoint applies.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/managed-postgresqls/{instance_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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

    def list_managed_postgresql_metrics(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for a managed PostgreSQL instance."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/managed-postgresqls/{instance_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    def list_model_serving_logs(
        self,
        organization_id: UUID,
        name: str,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get historical logs for a model serving deployment.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/model-servings/{name}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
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

    def list_model_serving_metrics(
        self,
        organization_id: UUID,
        name: str,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get metrics for a model serving deployment."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/model-servings/{name}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "name": name,
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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

    def list_nextflow_run_logs(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
        *,
        range: MetricsRange | None = None,
        search: str | None = None,
        search_mode: SearchMode | None = None,
        pod: str | None = None,
        container: str | None = None,
        stream: LogStream | None = None,
        level: LogLevel | None = None,
        start: int | None = None,
        end: int | None = None,
        limit: int | None = None,
        role: NextflowPodRole | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get the logs of one Nextflow run: its head, its task pods (including the
        ones Nextflow already deleted) and its cleanup Job.

        A run whose head has not been scheduled yet (no task namespace on its CR)
        answers **200 with an empty entry list**, so the Logs tab shows its empty
        state instead of an error while the run is queued.

        :param search: Optional free-text search term, matched against the log message. Embedded as an escaped, case-insensitive LogsQL regex filter — never raw query syntax. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`). Maps to a static exact `stream:="…"` LogsQL filter.
        :param level: Optional severity filter. Maps to a static case-insensitive prefix-token LogsQL clause over the unstructured message text (heuristic — see ADR-0020; false positives accepted).
        :param start: Optional custom window start (unix epoch SECONDS). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. May be slightly in the future (client clock slack); it is clamped to "now".
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param role: Only the pods of this role: `head` (the `nextflow run` console output), `task` or `cleanup`. Omitted: every pod of the run."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/nextflows/{nextflow_id}/runs/{run_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "nextflow_id": encode_path_param(
                        "nextflow_id", nextflow_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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
                        "role": role,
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

    def retrieve_overview(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get org-level monitoring overview."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/overview",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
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


class MonitoringWithRawResponse:
    """The methods of :class:`Monitoring`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Monitoring) -> None:
        self.list_ai_agent_metrics = to_raw_response_wrapper(
            resource.list_ai_agent_metrics
        )
        self.list_airflow_logs = to_raw_response_wrapper(resource.list_airflow_logs)
        self.list_bifrost_events = to_raw_response_wrapper(resource.list_bifrost_events)
        self.retrieve_bifrost_overview = to_raw_response_wrapper(
            resource.retrieve_bifrost_overview
        )
        self.list_bifrost_timeseries = to_raw_response_wrapper(
            resource.list_bifrost_timeseries
        )
        self.retrieve_bifrost_top = to_raw_response_wrapper(
            resource.retrieve_bifrost_top
        )
        self.list_compute_dock_logs = to_raw_response_wrapper(
            resource.list_compute_dock_logs
        )
        self.list_compute_dock_metrics = to_raw_response_wrapper(
            resource.list_compute_dock_metrics
        )
        self.list_container_app_custom_metrics_names = to_raw_response_wrapper(
            resource.list_container_app_custom_metrics_names
        )
        self.custom_metrics_query_container_app = to_raw_response_wrapper(
            resource.custom_metrics_query_container_app
        )
        self.list_container_app_logs = to_raw_response_wrapper(
            resource.list_container_app_logs
        )
        self.list_container_app_metrics = to_raw_response_wrapper(
            resource.list_container_app_metrics
        )
        self.list_container_app_volumes = to_raw_response_wrapper(
            resource.list_container_app_volumes
        )
        self.list_data_dock_logs = to_raw_response_wrapper(resource.list_data_dock_logs)
        self.list_data_dock_metrics = to_raw_response_wrapper(
            resource.list_data_dock_metrics
        )
        self.list_dev_workstation_logs = to_raw_response_wrapper(
            resource.list_dev_workstation_logs
        )
        self.list_dev_workstation_metrics = to_raw_response_wrapper(
            resource.list_dev_workstation_metrics
        )
        self.retrieve_dev_workstation_setup_report = to_raw_response_wrapper(
            resource.retrieve_dev_workstation_setup_report
        )
        self.list_harbor_github_runner_egress_flows = to_raw_response_wrapper(
            resource.list_harbor_github_runner_egress_flows
        )
        self.list_harbor_github_runner_logs = to_raw_response_wrapper(
            resource.list_harbor_github_runner_logs
        )
        self.list_harbor_github_runner_metrics = to_raw_response_wrapper(
            resource.list_harbor_github_runner_metrics
        )
        self.list_hf_key_value_cach_logs = to_raw_response_wrapper(
            resource.list_hf_key_value_cach_logs
        )
        self.list_hf_key_value_cach_metrics = to_raw_response_wrapper(
            resource.list_hf_key_value_cach_metrics
        )
        self.list_kafka_service_logs = to_raw_response_wrapper(
            resource.list_kafka_service_logs
        )
        self.list_kafka_service_metrics = to_raw_response_wrapper(
            resource.list_kafka_service_metrics
        )
        self.list_logs = to_raw_response_wrapper(resource.list_logs)
        self.list_managed_postgresql_logs = to_raw_response_wrapper(
            resource.list_managed_postgresql_logs
        )
        self.list_managed_postgresql_metrics = to_raw_response_wrapper(
            resource.list_managed_postgresql_metrics
        )
        self.list_model_serving_logs = to_raw_response_wrapper(
            resource.list_model_serving_logs
        )
        self.list_model_serving_metrics = to_raw_response_wrapper(
            resource.list_model_serving_metrics
        )
        self.list_nextflow_run_logs = to_raw_response_wrapper(
            resource.list_nextflow_run_logs
        )
        self.retrieve_overview = to_raw_response_wrapper(resource.retrieve_overview)
