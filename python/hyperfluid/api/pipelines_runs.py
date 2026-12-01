# this file is @generated
"""Pipelines runs API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    GetRunResponse,
    ListRunsResponse,
    LogLevel,
    LogLevelLiteral,
    LogsInclude,
    LogsIncludeLiteral,
    LogStream,
    LogStreamLiteral,
    MetricsRange,
    MetricsRangeLiteral,
    ResourceLogsResponse,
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


class AsyncPipelinesRuns(ApiBaseAsync):
    """Pipelines runs API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncPipelinesRunsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncPipelinesRunsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListRunsResponse:
        """`GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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
        return decode_response(response, ListRunsResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GetRunResponse:
        """`GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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
        return decode_response(response, GetRunResponse)

    async def list_logs(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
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
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """List the logs of one pipeline run, newest first.

        Scoped to the pod that executed the run, so the `pod` query parameter is
        accepted (the shared logs parameter set) but **ignored** — the run already
        pins exactly one pod. `search`, `level`, `container`, `stream` and `limit`
        all apply. The query window defaults to the run's own span, so no `range`
        or `start`/`end` is needed to read an old run; supplying both `start` and
        `end` overrides it.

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
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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


class AsyncPipelinesRunsWithRawResponse:
    """The methods of :class:`AsyncPipelinesRuns`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncPipelinesRuns) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)


class PipelinesRuns(ApiBaseSync):
    """Pipelines runs API."""

    @property
    def with_raw_response(self) -> PipelinesRunsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return PipelinesRunsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListRunsResponse:
        """`GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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
        return decode_response(response, ListRunsResponse)

    def retrieve(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GetRunResponse:
        """`GET /api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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
        return decode_response(response, GetRunResponse)

    def list_logs(
        self,
        organization_id: UUID,
        pipeline_id: UUID,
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
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResourceLogsResponse:
        """List the logs of one pipeline run, newest first.

        Scoped to the pod that executed the run, so the `pod` query parameter is
        accepted (the shared logs parameter set) but **ignored** — the run already
        pins exactly one pod. `search`, `level`, `container`, `stream` and `limit`
        all apply. The query window defaults to the run's own span, so no `range`
        or `start`/`end` is needed to read an old run; supplying both `start` and
        `end` overrides it.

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
                path="/api/v1/organizations/{organization_id}/pipelines/{pipeline_id}/runs/{run_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "pipeline_id": encode_path_param(
                        "pipeline_id", pipeline_id, "simple", False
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


class PipelinesRunsWithRawResponse:
    """The methods of :class:`PipelinesRuns`, returning an :class:`APIResponse`."""

    def __init__(self, resource: PipelinesRuns) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.list_logs = to_raw_response_wrapper(resource.list_logs)
