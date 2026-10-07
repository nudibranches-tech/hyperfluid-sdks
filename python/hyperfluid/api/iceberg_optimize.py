# this file is @generated
"""Iceberg optimize API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    IcebergOptimizeConfig,
    IcebergOptimizeRun,
    IcebergOptimizeSummary,
    LogLevel,
    LogStream,
    MetricsRange,
    OptimizeRunMetrics,
    OptimizeStatusAck,
    OptimizeTableResult,
    RegisterOptimizeRunRequest,
    RegisterOptimizeRunResponse,
    ResourceLogsResponse,
    SearchMode,
    UpdateOptimizeRunStatusRequest,
    UpsertOptimizeConfigRequest,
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


class AsyncIcebergOptimize(ApiBaseAsync):
    """Iceberg optimize API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncIcebergOptimizeWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIcebergOptimizeWithRawResponse(self)

    async def create_run(
        self,
        optimize_name: str,
        *,
        job_name: str | None | Unset = UNSET,
        namespace: str | None | Unset = UNSET,
        pod_name: str | None | Unset = UNSET,
        run_id: UUID | None | Unset = UNSET,
        trigger_source: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegisterOptimizeRunResponse:
        """The runner announcing itself before it touches a table.

        This is what makes a SCHEDULED run visible: nothing else creates a row for
        it. It also hands the runner back the snapshot each table was left at by the
        last successful run, which is what `skip_unchanged` compares against."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/internal/iceberg-optimize/{optimize_name}/runs",
                path_params={
                    "optimize_name": optimize_name,
                },
                json_body=to_json_value(
                    RegisterOptimizeRunRequest(
                        job_name=job_name,
                        namespace=namespace,
                        pod_name=pod_name,
                        run_id=run_id,
                        trigger_source=trigger_source,
                    ),
                    RegisterOptimizeRunRequest,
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
        return decode_response(response, RegisterOptimizeRunResponse)

    async def update_run_status(
        self,
        optimize_name: str,
        run_id: UUID,
        *,
        status: str,
        duration_ms: int | None | Unset = UNSET,
        errors: list[t.Any] | None | Unset = UNSET,
        logs: list[str] | None | Unset = UNSET,
        metrics: OptimizeRunMetrics | None | Unset = UNSET,
        table_results: list[OptimizeTableResult] | None | Unset = UNSET,
        tables_failed: int | None | Unset = UNSET,
        tables_processed: int | None | Unset = UNSET,
        tables_succeeded: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OptimizeStatusAck:
        """A runner report for ONE run.

        Writes are ignored once the row is terminal, so a pod that comes back after
        the reaper settled its run cannot rewrite the outcome. That case answers 200
        with `updated: false` rather than an error: the runner has nothing to retry."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/internal/iceberg-optimize/{optimize_name}/runs/{run_id}/status",
                path_params={
                    "optimize_name": optimize_name,
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                json_body=to_json_value(
                    UpdateOptimizeRunStatusRequest(
                        duration_ms=duration_ms,
                        errors=errors,
                        logs=logs,
                        metrics=metrics,
                        status=status,
                        table_results=table_results,
                        tables_failed=tables_failed,
                        tables_processed=tables_processed,
                        tables_succeeded=tables_succeeded,
                    ),
                    UpdateOptimizeRunStatusRequest,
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
        return decode_response(response, OptimizeStatusAck)

    async def update_status(
        self,
        optimize_name: str,
        *,
        status: str,
        duration_ms: int | None | Unset = UNSET,
        errors: list[t.Any] | None | Unset = UNSET,
        logs: list[str] | None | Unset = UNSET,
        metrics: OptimizeRunMetrics | None | Unset = UNSET,
        table_results: list[OptimizeTableResult] | None | Unset = UNSET,
        tables_failed: int | None | Unset = UNSET,
        tables_processed: int | None | Unset = UNSET,
        tables_succeeded: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OptimizeStatusAck:
        """DEPRECATED — the run-less callback a pre-registration runner sends.

        Kept only so a Job already in flight across an upgrade can still report
        instead of being reaped. It resolves to the newest run of this config that
        is still `running`, and does nothing when there is none — which is the
        honest answer: without a run id there is no row such a report belongs to.
        Delete once no cluster runs an optimizer image older than the registration
        endpoint."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/internal/iceberg-optimize/{optimize_name}/status",
                path_params={
                    "optimize_name": optimize_name,
                },
                json_body=to_json_value(
                    UpdateOptimizeRunStatusRequest(
                        duration_ms=duration_ms,
                        errors=errors,
                        logs=logs,
                        metrics=metrics,
                        status=status,
                        table_results=table_results,
                        tables_failed=tables_failed,
                        tables_processed=tables_processed,
                        tables_succeeded=tables_succeeded,
                    ),
                    UpdateOptimizeRunStatusRequest,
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
        return decode_response(response, OptimizeStatusAck)

    async def retrieve_data_container_optimize(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeConfig:
        """`GET /api/v1/data-containers/{data_container_id}/optimize`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/optimize",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, IcebergOptimizeConfig)

    async def update_data_container_optimize(
        self,
        data_container_id: UUID,
        *,
        analyze_statistics_enabled: bool | None = None,
        compact_files_enabled: bool | None = None,
        compact_files_size_threshold: str | None | Unset = UNSET,
        exclude_patterns: list[str] | None = None,
        expire_snapshots_enabled: bool | None = None,
        expire_snapshots_retention: str | None | Unset = UNSET,
        include_patterns: list[str] | None = None,
        max_duration_minutes: int | None | Unset = UNSET,
        max_parallel_tables: int | None = None,
        remove_orphan_files_enabled: bool | None = None,
        remove_orphan_files_retention: str | None | Unset = UNSET,
        schedule: str | None = None,
        skip_unchanged: bool | None = None,
        suspend: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeConfig:
        """`PUT /api/v1/data-containers/{data_container_id}/optimize`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-containers/{data_container_id}/optimize",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpsertOptimizeConfigRequest(
                        analyze_statistics_enabled=analyze_statistics_enabled,
                        compact_files_enabled=compact_files_enabled,
                        compact_files_size_threshold=compact_files_size_threshold,
                        exclude_patterns=exclude_patterns,
                        expire_snapshots_enabled=expire_snapshots_enabled,
                        expire_snapshots_retention=expire_snapshots_retention,
                        include_patterns=include_patterns,
                        max_duration_minutes=max_duration_minutes,
                        max_parallel_tables=max_parallel_tables,
                        remove_orphan_files_enabled=remove_orphan_files_enabled,
                        remove_orphan_files_retention=remove_orphan_files_retention,
                        schedule=schedule,
                        skip_unchanged=skip_unchanged,
                        suspend=suspend,
                    ),
                    UpsertOptimizeConfigRequest,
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
        return decode_response(response, IcebergOptimizeConfig)

    async def delete_data_container_optimize(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-containers/{data_container_id}/optimize`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-containers/{data_container_id}/optimize",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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

    async def list_data_container_optimize_history(
        self,
        data_container_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[IcebergOptimizeRun]:
        """`GET /api/v1/data-containers/{data_container_id}/optimize/history`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/optimize/history",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "limit": limit,
                        "offset": offset,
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
        return decode_response(response, list[IcebergOptimizeRun])

    async def retrieve_data_container_optimize_run(
        self,
        data_container_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeRun:
        """`GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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
        return decode_response(response, IcebergOptimizeRun)

    async def list_data_container_optimize_run_logs(
        self,
        data_container_id: UUID,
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
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """The logs of one maintenance run, read from the collected pod stream
        (ADR-0020), newest first.

        A run is exactly one pod, whose name it recorded when it registered, so this
        route resolves `run → pod` and hands off to `MonitoringService::resource_logs`
        like every other `/logs` route. The `pod` query parameter is accepted (the
        shared logs parameter set) but ignored — the run already pins one pod.

        The query window defaults to the run's own span, so no `range` or
        `start`/`end` is needed to read an old run; supplying both overrides it.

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
                path="/api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}/logs",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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

    async def retrieve_data_container_optimize_summary(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeSummary:
        """Rolling outcome of this catalog's maintenance.

        Read from the runs the console recorded, not from the metrics store: the
        runner is a batch pod that is gone by the time anyone looks, so what it did
        is reported to us and kept rather than scraped."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/optimize/summary",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, IcebergOptimizeSummary)

    async def optimize_trigger_data_container(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeRun:
        """`POST /api/v1/data-containers/{data_container_id}/optimize/trigger`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/{data_container_id}/optimize/trigger",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, IcebergOptimizeRun)


class AsyncIcebergOptimizeWithRawResponse:
    """The methods of :class:`AsyncIcebergOptimize`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIcebergOptimize) -> None:
        self.create_run = async_to_raw_response_wrapper(resource.create_run)
        self.update_run_status = async_to_raw_response_wrapper(
            resource.update_run_status
        )
        self.update_status = async_to_raw_response_wrapper(resource.update_status)
        self.retrieve_data_container_optimize = async_to_raw_response_wrapper(
            resource.retrieve_data_container_optimize
        )
        self.update_data_container_optimize = async_to_raw_response_wrapper(
            resource.update_data_container_optimize
        )
        self.delete_data_container_optimize = async_to_raw_response_wrapper(
            resource.delete_data_container_optimize
        )
        self.list_data_container_optimize_history = async_to_raw_response_wrapper(
            resource.list_data_container_optimize_history
        )
        self.retrieve_data_container_optimize_run = async_to_raw_response_wrapper(
            resource.retrieve_data_container_optimize_run
        )
        self.list_data_container_optimize_run_logs = async_to_raw_response_wrapper(
            resource.list_data_container_optimize_run_logs
        )
        self.retrieve_data_container_optimize_summary = async_to_raw_response_wrapper(
            resource.retrieve_data_container_optimize_summary
        )
        self.optimize_trigger_data_container = async_to_raw_response_wrapper(
            resource.optimize_trigger_data_container
        )


class IcebergOptimize(ApiBaseSync):
    """Iceberg optimize API."""

    @property
    def with_raw_response(self) -> IcebergOptimizeWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IcebergOptimizeWithRawResponse(self)

    def create_run(
        self,
        optimize_name: str,
        *,
        job_name: str | None | Unset = UNSET,
        namespace: str | None | Unset = UNSET,
        pod_name: str | None | Unset = UNSET,
        run_id: UUID | None | Unset = UNSET,
        trigger_source: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegisterOptimizeRunResponse:
        """The runner announcing itself before it touches a table.

        This is what makes a SCHEDULED run visible: nothing else creates a row for
        it. It also hands the runner back the snapshot each table was left at by the
        last successful run, which is what `skip_unchanged` compares against."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/internal/iceberg-optimize/{optimize_name}/runs",
                path_params={
                    "optimize_name": optimize_name,
                },
                json_body=to_json_value(
                    RegisterOptimizeRunRequest(
                        job_name=job_name,
                        namespace=namespace,
                        pod_name=pod_name,
                        run_id=run_id,
                        trigger_source=trigger_source,
                    ),
                    RegisterOptimizeRunRequest,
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
        return decode_response(response, RegisterOptimizeRunResponse)

    def update_run_status(
        self,
        optimize_name: str,
        run_id: UUID,
        *,
        status: str,
        duration_ms: int | None | Unset = UNSET,
        errors: list[t.Any] | None | Unset = UNSET,
        logs: list[str] | None | Unset = UNSET,
        metrics: OptimizeRunMetrics | None | Unset = UNSET,
        table_results: list[OptimizeTableResult] | None | Unset = UNSET,
        tables_failed: int | None | Unset = UNSET,
        tables_processed: int | None | Unset = UNSET,
        tables_succeeded: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OptimizeStatusAck:
        """A runner report for ONE run.

        Writes are ignored once the row is terminal, so a pod that comes back after
        the reaper settled its run cannot rewrite the outcome. That case answers 200
        with `updated: false` rather than an error: the runner has nothing to retry."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/internal/iceberg-optimize/{optimize_name}/runs/{run_id}/status",
                path_params={
                    "optimize_name": optimize_name,
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                },
                json_body=to_json_value(
                    UpdateOptimizeRunStatusRequest(
                        duration_ms=duration_ms,
                        errors=errors,
                        logs=logs,
                        metrics=metrics,
                        status=status,
                        table_results=table_results,
                        tables_failed=tables_failed,
                        tables_processed=tables_processed,
                        tables_succeeded=tables_succeeded,
                    ),
                    UpdateOptimizeRunStatusRequest,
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
        return decode_response(response, OptimizeStatusAck)

    def update_status(
        self,
        optimize_name: str,
        *,
        status: str,
        duration_ms: int | None | Unset = UNSET,
        errors: list[t.Any] | None | Unset = UNSET,
        logs: list[str] | None | Unset = UNSET,
        metrics: OptimizeRunMetrics | None | Unset = UNSET,
        table_results: list[OptimizeTableResult] | None | Unset = UNSET,
        tables_failed: int | None | Unset = UNSET,
        tables_processed: int | None | Unset = UNSET,
        tables_succeeded: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OptimizeStatusAck:
        """DEPRECATED — the run-less callback a pre-registration runner sends.

        Kept only so a Job already in flight across an upgrade can still report
        instead of being reaped. It resolves to the newest run of this config that
        is still `running`, and does nothing when there is none — which is the
        honest answer: without a run id there is no row such a report belongs to.
        Delete once no cluster runs an optimizer image older than the registration
        endpoint."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/internal/iceberg-optimize/{optimize_name}/status",
                path_params={
                    "optimize_name": optimize_name,
                },
                json_body=to_json_value(
                    UpdateOptimizeRunStatusRequest(
                        duration_ms=duration_ms,
                        errors=errors,
                        logs=logs,
                        metrics=metrics,
                        status=status,
                        table_results=table_results,
                        tables_failed=tables_failed,
                        tables_processed=tables_processed,
                        tables_succeeded=tables_succeeded,
                    ),
                    UpdateOptimizeRunStatusRequest,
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
        return decode_response(response, OptimizeStatusAck)

    def retrieve_data_container_optimize(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeConfig:
        """`GET /api/v1/data-containers/{data_container_id}/optimize`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/optimize",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, IcebergOptimizeConfig)

    def update_data_container_optimize(
        self,
        data_container_id: UUID,
        *,
        analyze_statistics_enabled: bool | None = None,
        compact_files_enabled: bool | None = None,
        compact_files_size_threshold: str | None | Unset = UNSET,
        exclude_patterns: list[str] | None = None,
        expire_snapshots_enabled: bool | None = None,
        expire_snapshots_retention: str | None | Unset = UNSET,
        include_patterns: list[str] | None = None,
        max_duration_minutes: int | None | Unset = UNSET,
        max_parallel_tables: int | None = None,
        remove_orphan_files_enabled: bool | None = None,
        remove_orphan_files_retention: str | None | Unset = UNSET,
        schedule: str | None = None,
        skip_unchanged: bool | None = None,
        suspend: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeConfig:
        """`PUT /api/v1/data-containers/{data_container_id}/optimize`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/data-containers/{data_container_id}/optimize",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpsertOptimizeConfigRequest(
                        analyze_statistics_enabled=analyze_statistics_enabled,
                        compact_files_enabled=compact_files_enabled,
                        compact_files_size_threshold=compact_files_size_threshold,
                        exclude_patterns=exclude_patterns,
                        expire_snapshots_enabled=expire_snapshots_enabled,
                        expire_snapshots_retention=expire_snapshots_retention,
                        include_patterns=include_patterns,
                        max_duration_minutes=max_duration_minutes,
                        max_parallel_tables=max_parallel_tables,
                        remove_orphan_files_enabled=remove_orphan_files_enabled,
                        remove_orphan_files_retention=remove_orphan_files_retention,
                        schedule=schedule,
                        skip_unchanged=skip_unchanged,
                        suspend=suspend,
                    ),
                    UpsertOptimizeConfigRequest,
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
        return decode_response(response, IcebergOptimizeConfig)

    def delete_data_container_optimize(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-containers/{data_container_id}/optimize`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-containers/{data_container_id}/optimize",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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

    def list_data_container_optimize_history(
        self,
        data_container_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[IcebergOptimizeRun]:
        """`GET /api/v1/data-containers/{data_container_id}/optimize/history`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/optimize/history",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "limit": limit,
                        "offset": offset,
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
        return decode_response(response, list[IcebergOptimizeRun])

    def retrieve_data_container_optimize_run(
        self,
        data_container_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeRun:
        """`GET /api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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
        return decode_response(response, IcebergOptimizeRun)

    def list_data_container_optimize_run_logs(
        self,
        data_container_id: UUID,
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
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """The logs of one maintenance run, read from the collected pod stream
        (ADR-0020), newest first.

        A run is exactly one pod, whose name it recorded when it registered, so this
        route resolves `run → pod` and hands off to `MonitoringService::resource_logs`
        like every other `/logs` route. The `pod` query parameter is accepted (the
        shared logs parameter set) but ignored — the run already pins one pod.

        The query window defaults to the run's own span, so no `range` or
        `start`/`end` is needed to read an old run; supplying both overrides it.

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
                path="/api/v1/data-containers/{data_container_id}/optimize/runs/{run_id}/logs",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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

    def retrieve_data_container_optimize_summary(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeSummary:
        """Rolling outcome of this catalog's maintenance.

        Read from the runs the console recorded, not from the metrics store: the
        runner is a batch pod that is gone by the time anyone looks, so what it did
        is reported to us and kept rather than scraped."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}/optimize/summary",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, IcebergOptimizeSummary)

    def optimize_trigger_data_container(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergOptimizeRun:
        """`POST /api/v1/data-containers/{data_container_id}/optimize/trigger`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/{data_container_id}/optimize/trigger",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, IcebergOptimizeRun)


class IcebergOptimizeWithRawResponse:
    """The methods of :class:`IcebergOptimize`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IcebergOptimize) -> None:
        self.create_run = to_raw_response_wrapper(resource.create_run)
        self.update_run_status = to_raw_response_wrapper(resource.update_run_status)
        self.update_status = to_raw_response_wrapper(resource.update_status)
        self.retrieve_data_container_optimize = to_raw_response_wrapper(
            resource.retrieve_data_container_optimize
        )
        self.update_data_container_optimize = to_raw_response_wrapper(
            resource.update_data_container_optimize
        )
        self.delete_data_container_optimize = to_raw_response_wrapper(
            resource.delete_data_container_optimize
        )
        self.list_data_container_optimize_history = to_raw_response_wrapper(
            resource.list_data_container_optimize_history
        )
        self.retrieve_data_container_optimize_run = to_raw_response_wrapper(
            resource.retrieve_data_container_optimize_run
        )
        self.list_data_container_optimize_run_logs = to_raw_response_wrapper(
            resource.list_data_container_optimize_run_logs
        )
        self.retrieve_data_container_optimize_summary = to_raw_response_wrapper(
            resource.retrieve_data_container_optimize_summary
        )
        self.optimize_trigger_data_container = to_raw_response_wrapper(
            resource.optimize_trigger_data_container
        )
