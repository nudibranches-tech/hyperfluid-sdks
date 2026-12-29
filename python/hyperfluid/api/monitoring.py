# this file is @generated
"""Monitoring API."""

from __future__ import annotations

import functools
import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    FlinkComponent,
    FlinkComponentLiteral,
    LogLevel,
    LogLevelLiteral,
    LogsInclude,
    LogsIncludeLiteral,
    LogStream,
    LogStreamLiteral,
    MetricsRange,
    MetricsRangeLiteral,
    NextflowPodRole,
    NextflowPodRoleLiteral,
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
from .monitoring_bifrost import (
    AsyncMonitoringBifrost,
    AsyncMonitoringBifrostWithRawResponse,
    MonitoringBifrost,
    MonitoringBifrostWithRawResponse,
)
from .monitoring_compute_docks import (
    AsyncMonitoringComputeDocks,
    AsyncMonitoringComputeDocksWithRawResponse,
    MonitoringComputeDocks,
    MonitoringComputeDocksWithRawResponse,
)
from .monitoring_container_apps import (
    AsyncMonitoringContainerApps,
    AsyncMonitoringContainerAppsWithRawResponse,
    MonitoringContainerApps,
    MonitoringContainerAppsWithRawResponse,
)
from .monitoring_data_docks import (
    AsyncMonitoringDataDocks,
    AsyncMonitoringDataDocksWithRawResponse,
    MonitoringDataDocks,
    MonitoringDataDocksWithRawResponse,
)
from .monitoring_dev_workstations import (
    AsyncMonitoringDevWorkstations,
    AsyncMonitoringDevWorkstationsWithRawResponse,
    MonitoringDevWorkstations,
    MonitoringDevWorkstationsWithRawResponse,
)
from .monitoring_harbors import (
    AsyncMonitoringHarbors,
    AsyncMonitoringHarborsWithRawResponse,
    MonitoringHarbors,
    MonitoringHarborsWithRawResponse,
)
from .monitoring_hf_key_value_caches import (
    AsyncMonitoringHfKeyValueCaches,
    AsyncMonitoringHfKeyValueCachesWithRawResponse,
    MonitoringHfKeyValueCaches,
    MonitoringHfKeyValueCachesWithRawResponse,
)
from .monitoring_hf_rabbitmqs import (
    AsyncMonitoringHfRabbitmqs,
    AsyncMonitoringHfRabbitmqsWithRawResponse,
    MonitoringHfRabbitmqs,
    MonitoringHfRabbitmqsWithRawResponse,
)
from .monitoring_kafka_services import (
    AsyncMonitoringKafkaServices,
    AsyncMonitoringKafkaServicesWithRawResponse,
    MonitoringKafkaServices,
    MonitoringKafkaServicesWithRawResponse,
)
from .monitoring_managed_postgresqls import (
    AsyncMonitoringManagedPostgresqls,
    AsyncMonitoringManagedPostgresqlsWithRawResponse,
    MonitoringManagedPostgresqls,
    MonitoringManagedPostgresqlsWithRawResponse,
)
from .monitoring_model_servings import (
    AsyncMonitoringModelServings,
    AsyncMonitoringModelServingsWithRawResponse,
    MonitoringModelServings,
    MonitoringModelServingsWithRawResponse,
)


class AsyncMonitoring(ApiBaseAsync):
    """Monitoring API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncMonitoringWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncMonitoringWithRawResponse(self)

    @functools.cached_property
    def bifrost(self) -> AsyncMonitoringBifrost:
        """The bifrost API."""
        return AsyncMonitoringBifrost(self._cfg, self._httpx_client)

    @functools.cached_property
    def compute_docks(self) -> AsyncMonitoringComputeDocks:
        """The compute docks API."""
        return AsyncMonitoringComputeDocks(self._cfg, self._httpx_client)

    @functools.cached_property
    def container_apps(self) -> AsyncMonitoringContainerApps:
        """The container apps API."""
        return AsyncMonitoringContainerApps(self._cfg, self._httpx_client)

    @functools.cached_property
    def data_docks(self) -> AsyncMonitoringDataDocks:
        """The data docks API."""
        return AsyncMonitoringDataDocks(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations(self) -> AsyncMonitoringDevWorkstations:
        """The dev workstations API."""
        return AsyncMonitoringDevWorkstations(self._cfg, self._httpx_client)

    @functools.cached_property
    def harbors(self) -> AsyncMonitoringHarbors:
        """The harbors API."""
        return AsyncMonitoringHarbors(self._cfg, self._httpx_client)

    @functools.cached_property
    def hf_key_value_caches(self) -> AsyncMonitoringHfKeyValueCaches:
        """The hf key value caches API."""
        return AsyncMonitoringHfKeyValueCaches(self._cfg, self._httpx_client)

    @functools.cached_property
    def hf_rabbitmqs(self) -> AsyncMonitoringHfRabbitmqs:
        """The hf rabbitmqs API."""
        return AsyncMonitoringHfRabbitmqs(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_services(self) -> AsyncMonitoringKafkaServices:
        """The kafka services API."""
        return AsyncMonitoringKafkaServices(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgresqls(self) -> AsyncMonitoringManagedPostgresqls:
        """The managed postgresqls API."""
        return AsyncMonitoringManagedPostgresqls(self._cfg, self._httpx_client)

    @functools.cached_property
    def model_servings(self) -> AsyncMonitoringModelServings:
        """The model servings API."""
        return AsyncMonitoringModelServings(self._cfg, self._httpx_client)

    async def list_flink_deployment_logs(
        self,
        deployment_id: UUID,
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
        component: FlinkComponent | FlinkComponentLiteral | None = None,
        tail: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get the historical logs of one Flink deployment, newest first.

        :param search: Optional free-text search term, matched against the log message. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`).
        :param level: Optional severity filter.
        :param start: Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. The window is fitted: read up to now, to its newest 30 days, at least a minute.
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param include: Which parts of the answer to compute: `all` (default), `entries` (one query; `sources` and `histogram` are empty and `skipped`) or `facets` (the two facet queries; `entries` is empty and `skipped`). The answer's `parts` field says what each part holds.
        :param component: Only the pods of this component: `jobmanager` or `taskmanager`. Omitted: every pod of the deployment.
        :param tail: The number of newest lines to return (clamped to 1..=1000). Takes the place of the shared `limit` when both are given and is the smaller of the two."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/logs",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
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
                        "component": component,
                        "tail": tail,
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

    async def list_flink_deployment_metrics(
        self,
        deployment_id: UUID,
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
        """Get the metrics of one Flink deployment.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/metrics",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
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

    async def list_kafka_replication_metrics(
        self,
        replication_id: UUID,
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
        """Get the metrics of one Kafka replication.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-replications/{replication_id}/metrics",
                path_params={
                    "replication_id": encode_path_param(
                        "replication_id", replication_id, "simple", False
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

    async def list_ai_agent_metrics(
        self,
        organization_id: UUID,
        agent_id: UUID,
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
        """Get metrics for an AI agent — the routing pod and every capability it dispatches to.

        Covers the agent and each of its capabilities; every series is named after one of
        them.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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

    async def list_airflow_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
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
        """Get historical logs for an Airflow environment's component pods
        (api-server/scheduler/dag-processor/triggerer/db-migrate).

        :param search: Optional free-text search term, matched against the log message. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`).
        :param level: Optional severity filter.
        :param start: Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. The window is fitted: read up to now, to its newest 30 days, at least a minute.
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param include: Which parts of the answer to compute: `all` (default), `entries` (one query; `sources` and `histogram` are empty and `skipped`) or `facets` (the two facet queries; `entries` is empty and `skipped`). The answer's `parts` field says what each part holds."""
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

    async def list_logs(
        self,
        organization_id: UUID,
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
        """Get org-level logs across all of the organization's namespaces.

        For organization editors and admins only. Viewers read the logs of each resource
        instead.

        :param search: Optional free-text search term, matched against the log message. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`).
        :param level: Optional severity filter.
        :param start: Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. The window is fitted: read up to now, to its newest 30 days, at least a minute.
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param include: Which parts of the answer to compute: `all` (default), `entries` (one query; `sources` and `histogram` are empty and `skipped`) or `facets` (the two facet queries; `entries` is empty and `skipped`). The answer's `parts` field says what each part holds."""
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

    async def list_nextflow_run_logs(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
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
        role: NextflowPodRole | NextflowPodRoleLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get the logs of one Nextflow run: its head, its task pods (including the
        ones Nextflow already deleted) and its cleanup Job.

        A run that has not started yet answers **200 with an empty entry list**.

        :param search: Optional free-text search term, matched against the log message. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`).
        :param level: Optional severity filter.
        :param start: Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. The window is fitted: read up to now, to its newest 30 days, at least a minute.
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param include: Which parts of the answer to compute: `all` (default), `entries` (one query; `sources` and `histogram` are empty and `skipped`) or `facets` (the two facet queries; `entries` is empty and `skipped`). The answer's `parts` field says what each part holds.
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
                        "include": include,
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
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get org-level monitoring overview.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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

    async def list_scheduled_query_metrics(
        self,
        organization_id: UUID,
        query_id: UUID,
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
        """Get metrics for a scheduled query.

        One panel: the query's consecutive failed scheduled runs. A query without a live
        schedule answers 200 with an empty series.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/scheduled-queries/{query_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "query_id": encode_path_param(
                        "query_id", query_id, "simple", False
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


class AsyncMonitoringWithRawResponse:
    """The methods of :class:`AsyncMonitoring`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncMonitoring) -> None:
        self._resource = resource
        self.list_flink_deployment_logs = async_to_raw_response_wrapper(
            resource.list_flink_deployment_logs
        )
        self.list_flink_deployment_metrics = async_to_raw_response_wrapper(
            resource.list_flink_deployment_metrics
        )
        self.list_kafka_replication_metrics = async_to_raw_response_wrapper(
            resource.list_kafka_replication_metrics
        )
        self.list_ai_agent_metrics = async_to_raw_response_wrapper(
            resource.list_ai_agent_metrics
        )
        self.list_airflow_logs = async_to_raw_response_wrapper(
            resource.list_airflow_logs
        )
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)
        self.list_nextflow_run_logs = async_to_raw_response_wrapper(
            resource.list_nextflow_run_logs
        )
        self.retrieve_overview = async_to_raw_response_wrapper(
            resource.retrieve_overview
        )
        self.list_scheduled_query_metrics = async_to_raw_response_wrapper(
            resource.list_scheduled_query_metrics
        )

    @property
    def bifrost(self) -> AsyncMonitoringBifrostWithRawResponse:
        """The bifrost API."""
        return AsyncMonitoringBifrostWithRawResponse(self._resource.bifrost)

    @property
    def compute_docks(self) -> AsyncMonitoringComputeDocksWithRawResponse:
        """The compute docks API."""
        return AsyncMonitoringComputeDocksWithRawResponse(self._resource.compute_docks)

    @property
    def container_apps(self) -> AsyncMonitoringContainerAppsWithRawResponse:
        """The container apps API."""
        return AsyncMonitoringContainerAppsWithRawResponse(
            self._resource.container_apps
        )

    @property
    def data_docks(self) -> AsyncMonitoringDataDocksWithRawResponse:
        """The data docks API."""
        return AsyncMonitoringDataDocksWithRawResponse(self._resource.data_docks)

    @property
    def dev_workstations(self) -> AsyncMonitoringDevWorkstationsWithRawResponse:
        """The dev workstations API."""
        return AsyncMonitoringDevWorkstationsWithRawResponse(
            self._resource.dev_workstations
        )

    @property
    def harbors(self) -> AsyncMonitoringHarborsWithRawResponse:
        """The harbors API."""
        return AsyncMonitoringHarborsWithRawResponse(self._resource.harbors)

    @property
    def hf_key_value_caches(self) -> AsyncMonitoringHfKeyValueCachesWithRawResponse:
        """The hf key value caches API."""
        return AsyncMonitoringHfKeyValueCachesWithRawResponse(
            self._resource.hf_key_value_caches
        )

    @property
    def hf_rabbitmqs(self) -> AsyncMonitoringHfRabbitmqsWithRawResponse:
        """The hf rabbitmqs API."""
        return AsyncMonitoringHfRabbitmqsWithRawResponse(self._resource.hf_rabbitmqs)

    @property
    def kafka_services(self) -> AsyncMonitoringKafkaServicesWithRawResponse:
        """The kafka services API."""
        return AsyncMonitoringKafkaServicesWithRawResponse(
            self._resource.kafka_services
        )

    @property
    def managed_postgresqls(self) -> AsyncMonitoringManagedPostgresqlsWithRawResponse:
        """The managed postgresqls API."""
        return AsyncMonitoringManagedPostgresqlsWithRawResponse(
            self._resource.managed_postgresqls
        )

    @property
    def model_servings(self) -> AsyncMonitoringModelServingsWithRawResponse:
        """The model servings API."""
        return AsyncMonitoringModelServingsWithRawResponse(
            self._resource.model_servings
        )


class Monitoring(ApiBaseSync):
    """Monitoring API."""

    @property
    def with_raw_response(self) -> MonitoringWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return MonitoringWithRawResponse(self)

    @functools.cached_property
    def bifrost(self) -> MonitoringBifrost:
        """The bifrost API."""
        return MonitoringBifrost(self._cfg, self._httpx_client)

    @functools.cached_property
    def compute_docks(self) -> MonitoringComputeDocks:
        """The compute docks API."""
        return MonitoringComputeDocks(self._cfg, self._httpx_client)

    @functools.cached_property
    def container_apps(self) -> MonitoringContainerApps:
        """The container apps API."""
        return MonitoringContainerApps(self._cfg, self._httpx_client)

    @functools.cached_property
    def data_docks(self) -> MonitoringDataDocks:
        """The data docks API."""
        return MonitoringDataDocks(self._cfg, self._httpx_client)

    @functools.cached_property
    def dev_workstations(self) -> MonitoringDevWorkstations:
        """The dev workstations API."""
        return MonitoringDevWorkstations(self._cfg, self._httpx_client)

    @functools.cached_property
    def harbors(self) -> MonitoringHarbors:
        """The harbors API."""
        return MonitoringHarbors(self._cfg, self._httpx_client)

    @functools.cached_property
    def hf_key_value_caches(self) -> MonitoringHfKeyValueCaches:
        """The hf key value caches API."""
        return MonitoringHfKeyValueCaches(self._cfg, self._httpx_client)

    @functools.cached_property
    def hf_rabbitmqs(self) -> MonitoringHfRabbitmqs:
        """The hf rabbitmqs API."""
        return MonitoringHfRabbitmqs(self._cfg, self._httpx_client)

    @functools.cached_property
    def kafka_services(self) -> MonitoringKafkaServices:
        """The kafka services API."""
        return MonitoringKafkaServices(self._cfg, self._httpx_client)

    @functools.cached_property
    def managed_postgresqls(self) -> MonitoringManagedPostgresqls:
        """The managed postgresqls API."""
        return MonitoringManagedPostgresqls(self._cfg, self._httpx_client)

    @functools.cached_property
    def model_servings(self) -> MonitoringModelServings:
        """The model servings API."""
        return MonitoringModelServings(self._cfg, self._httpx_client)

    def list_flink_deployment_logs(
        self,
        deployment_id: UUID,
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
        component: FlinkComponent | FlinkComponentLiteral | None = None,
        tail: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get the historical logs of one Flink deployment, newest first.

        :param search: Optional free-text search term, matched against the log message. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`).
        :param level: Optional severity filter.
        :param start: Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. The window is fitted: read up to now, to its newest 30 days, at least a minute.
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param include: Which parts of the answer to compute: `all` (default), `entries` (one query; `sources` and `histogram` are empty and `skipped`) or `facets` (the two facet queries; `entries` is empty and `skipped`). The answer's `parts` field says what each part holds.
        :param component: Only the pods of this component: `jobmanager` or `taskmanager`. Omitted: every pod of the deployment.
        :param tail: The number of newest lines to return (clamped to 1..=1000). Takes the place of the shared `limit` when both are given and is the smaller of the two."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/logs",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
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
                        "component": component,
                        "tail": tail,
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

    def list_flink_deployment_metrics(
        self,
        deployment_id: UUID,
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
        """Get the metrics of one Flink deployment.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/flink-deployments/{deployment_id}/metrics",
                path_params={
                    "deployment_id": encode_path_param(
                        "deployment_id", deployment_id, "simple", False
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

    def list_kafka_replication_metrics(
        self,
        replication_id: UUID,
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
        """Get the metrics of one Kafka replication.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-replications/{replication_id}/metrics",
                path_params={
                    "replication_id": encode_path_param(
                        "replication_id", replication_id, "simple", False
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

    def list_ai_agent_metrics(
        self,
        organization_id: UUID,
        agent_id: UUID,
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
        """Get metrics for an AI agent — the routing pod and every capability it dispatches to.

        Covers the agent and each of its capabilities; every series is named after one of
        them.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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

    def list_airflow_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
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
        """Get historical logs for an Airflow environment's component pods
        (api-server/scheduler/dag-processor/triggerer/db-migrate).

        :param search: Optional free-text search term, matched against the log message. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`).
        :param level: Optional severity filter.
        :param start: Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. The window is fitted: read up to now, to its newest 30 days, at least a minute.
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param include: Which parts of the answer to compute: `all` (default), `entries` (one query; `sources` and `histogram` are empty and `skipped`) or `facets` (the two facet queries; `entries` is empty and `skipped`). The answer's `parts` field says what each part holds."""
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

    def list_logs(
        self,
        organization_id: UUID,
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
        """Get org-level logs across all of the organization's namespaces.

        For organization editors and admins only. Viewers read the logs of each resource
        instead.

        :param search: Optional free-text search term, matched against the log message. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`).
        :param level: Optional severity filter.
        :param start: Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. The window is fitted: read up to now, to its newest 30 days, at least a minute.
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param include: Which parts of the answer to compute: `all` (default), `entries` (one query; `sources` and `histogram` are empty and `skipped`) or `facets` (the two facet queries; `entries` is empty and `skipped`). The answer's `parts` field says what each part holds."""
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

    def list_nextflow_run_logs(
        self,
        organization_id: UUID,
        nextflow_id: UUID,
        run_id: UUID,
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
        role: NextflowPodRole | NextflowPodRoleLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """Get the logs of one Nextflow run: its head, its task pods (including the
        ones Nextflow already deleted) and its cleanup Job.

        A run that has not started yet answers **200 with an empty entry list**.

        :param search: Optional free-text search term, matched against the log message. Interpreted according to `search_mode`.
        :param search_mode: How to interpret `search`: `text` (default, case-insensitive substring) or `regex` (a validated RE2 pattern). Ignored when `search` is empty.
        :param pod: Optional exact `kubernetes.pod_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param container: Optional exact `kubernetes.container_name` source filter (one entry from the `sources` facet). Validated as a plausible k8s name and embedded as an exact `:=` filter.
        :param stream: Optional CRI stream filter (`stdout` | `stderr`).
        :param level: Optional severity filter.
        :param start: Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. The window is fitted: read up to now, to its newest 30 days, at least a minute.
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param include: Which parts of the answer to compute: `all` (default), `entries` (one query; `sources` and `histogram` are empty and `skipped`) or `facets` (the two facet queries; `entries` is empty and `skipped`). The answer's `parts` field says what each part holds.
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
                        "include": include,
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
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceMetricsResponse:
        """Get org-level monitoring overview.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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

    def list_scheduled_query_metrics(
        self,
        organization_id: UUID,
        query_id: UUID,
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
        """Get metrics for a scheduled query.

        One panel: the query's consecutive failed scheduled runs. A query without a live
        schedule answers 200 with an empty series.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/scheduled-queries/{query_id}/metrics",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "query_id": encode_path_param(
                        "query_id", query_id, "simple", False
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


class MonitoringWithRawResponse:
    """The methods of :class:`Monitoring`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Monitoring) -> None:
        self._resource = resource
        self.list_flink_deployment_logs = to_raw_response_wrapper(
            resource.list_flink_deployment_logs
        )
        self.list_flink_deployment_metrics = to_raw_response_wrapper(
            resource.list_flink_deployment_metrics
        )
        self.list_kafka_replication_metrics = to_raw_response_wrapper(
            resource.list_kafka_replication_metrics
        )
        self.list_ai_agent_metrics = to_raw_response_wrapper(
            resource.list_ai_agent_metrics
        )
        self.list_airflow_logs = to_raw_response_wrapper(resource.list_airflow_logs)
        self.list_logs = to_raw_response_wrapper(resource.list_logs)
        self.list_nextflow_run_logs = to_raw_response_wrapper(
            resource.list_nextflow_run_logs
        )
        self.retrieve_overview = to_raw_response_wrapper(resource.retrieve_overview)
        self.list_scheduled_query_metrics = to_raw_response_wrapper(
            resource.list_scheduled_query_metrics
        )

    @property
    def bifrost(self) -> MonitoringBifrostWithRawResponse:
        """The bifrost API."""
        return MonitoringBifrostWithRawResponse(self._resource.bifrost)

    @property
    def compute_docks(self) -> MonitoringComputeDocksWithRawResponse:
        """The compute docks API."""
        return MonitoringComputeDocksWithRawResponse(self._resource.compute_docks)

    @property
    def container_apps(self) -> MonitoringContainerAppsWithRawResponse:
        """The container apps API."""
        return MonitoringContainerAppsWithRawResponse(self._resource.container_apps)

    @property
    def data_docks(self) -> MonitoringDataDocksWithRawResponse:
        """The data docks API."""
        return MonitoringDataDocksWithRawResponse(self._resource.data_docks)

    @property
    def dev_workstations(self) -> MonitoringDevWorkstationsWithRawResponse:
        """The dev workstations API."""
        return MonitoringDevWorkstationsWithRawResponse(self._resource.dev_workstations)

    @property
    def harbors(self) -> MonitoringHarborsWithRawResponse:
        """The harbors API."""
        return MonitoringHarborsWithRawResponse(self._resource.harbors)

    @property
    def hf_key_value_caches(self) -> MonitoringHfKeyValueCachesWithRawResponse:
        """The hf key value caches API."""
        return MonitoringHfKeyValueCachesWithRawResponse(
            self._resource.hf_key_value_caches
        )

    @property
    def hf_rabbitmqs(self) -> MonitoringHfRabbitmqsWithRawResponse:
        """The hf rabbitmqs API."""
        return MonitoringHfRabbitmqsWithRawResponse(self._resource.hf_rabbitmqs)

    @property
    def kafka_services(self) -> MonitoringKafkaServicesWithRawResponse:
        """The kafka services API."""
        return MonitoringKafkaServicesWithRawResponse(self._resource.kafka_services)

    @property
    def managed_postgresqls(self) -> MonitoringManagedPostgresqlsWithRawResponse:
        """The managed postgresqls API."""
        return MonitoringManagedPostgresqlsWithRawResponse(
            self._resource.managed_postgresqls
        )

    @property
    def model_servings(self) -> MonitoringModelServingsWithRawResponse:
        """The model servings API."""
        return MonitoringModelServingsWithRawResponse(self._resource.model_servings)
