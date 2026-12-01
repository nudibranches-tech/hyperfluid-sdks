# this file is @generated
"""Monitoring harbors github runners API."""

from __future__ import annotations

import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    GithubRunnerPoolEgressFlowsResponse,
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


class AsyncMonitoringHarborsGithubRunners(ApiBaseAsync):
    """Monitoring harbors github runners API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncMonitoringHarborsGithubRunnersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncMonitoringHarborsGithubRunnersWithRawResponse(self)

    async def list_egress_flows(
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

    async def list_logs(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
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
        :param start: Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. The window is fitted: read up to now, to its newest 30 days, at least a minute.
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param include: Which parts of the answer to compute: `all` (default), `entries` (one query; `sources` and `histogram` are empty and `skipped`) or `facets` (the two facet queries; `entries` is empty and `skipped`). The answer's `parts` field says what each part holds (ADR-0064 §4.1)."""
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
        harbor_id: UUID,
        name: str,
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
        """Get metrics for one CI Farm runner pool.

        A pool that exists but is still provisioning answers **200 with every panel
        present and each `series` empty**, not 404 and not 500: the panel grid is
        rendered from the catalog, so an empty chart grid is the honest rendering
        of "no data yet" and it is the same grid that fills in once ARC's listener
        comes online. A pool that does not exist, or belongs to another harbor or
        another organization, is a 404.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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


class AsyncMonitoringHarborsGithubRunnersWithRawResponse:
    """The methods of :class:`AsyncMonitoringHarborsGithubRunners`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncMonitoringHarborsGithubRunners) -> None:
        self.list_egress_flows = async_to_raw_response_wrapper(
            resource.list_egress_flows
        )
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)
        self.list_metrics = async_to_raw_response_wrapper(resource.list_metrics)


class MonitoringHarborsGithubRunners(ApiBaseSync):
    """Monitoring harbors github runners API."""

    @property
    def with_raw_response(self) -> MonitoringHarborsGithubRunnersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return MonitoringHarborsGithubRunnersWithRawResponse(self)

    def list_egress_flows(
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

    def list_logs(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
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
        :param start: Optional custom window start (unix epoch SECONDS, 1970 to the year 3000). When BOTH `start` and `end` are provided they define the query window and `range` is ignored; otherwise `range` applies. The effective (possibly org-retention-clamped) window is echoed back in the response `start`/`end` fields.
        :param end: Optional custom window end (unix epoch SECONDS). See `start`. The window is fitted: read up to now, to its newest 30 days, at least a minute.
        :param limit: Maximum number of entries to return (clamped to 1..=1000, default 500).
        :param include: Which parts of the answer to compute: `all` (default), `entries` (one query; `sources` and `histogram` are empty and `skipped`) or `facets` (the two facet queries; `entries` is empty and `skipped`). The answer's `parts` field says what each part holds (ADR-0064 §4.1)."""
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
        harbor_id: UUID,
        name: str,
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
        """Get metrics for one CI Farm runner pool.

        A pool that exists but is still provisioning answers **200 with every panel
        present and each `series` empty**, not 404 and not 500: the panel grid is
        rendered from the catalog, so an empty chart grid is the honest rendering
        of "no data yet" and it is the same grid that fills in once ARC's listener
        comes online. A pool that does not exist, or belongs to another harbor or
        another organization, is a 404.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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


class MonitoringHarborsGithubRunnersWithRawResponse:
    """The methods of :class:`MonitoringHarborsGithubRunners`, returning an :class:`APIResponse`."""

    def __init__(self, resource: MonitoringHarborsGithubRunners) -> None:
        self.list_egress_flows = to_raw_response_wrapper(resource.list_egress_flows)
        self.list_logs = to_raw_response_wrapper(resource.list_logs)
        self.list_metrics = to_raw_response_wrapper(resource.list_metrics)
