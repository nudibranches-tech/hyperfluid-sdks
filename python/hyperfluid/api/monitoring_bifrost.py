# this file is @generated
"""Monitoring bifrost API."""

from __future__ import annotations

import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    BifrostEventDto,
    BifrostEventsResponse,
    BifrostEventStatus,
    BifrostEventStatusLiteral,
    BifrostOverviewResponse,
    BifrostProtocol,
    BifrostProtocolLiteral,
    BifrostTimeseriesResponse,
    BifrostTopResponse,
    MetricsRange,
    MetricsRangeLiteral,
    TimeseriesMetric,
    TimeseriesMetricLiteral,
    TopDimension,
    TopDimensionLiteral,
)
from ..serialization import UNSET, Unset
from ._pages import (
    AsyncMonitoringBifrostListEventsPage,
    MonitoringBifrostListEventsPage,
)
from ._pagination import (
    AsyncPaginator,
    CursorPaging,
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


class AsyncMonitoringBifrost(ApiBaseAsync):
    """Monitoring bifrost API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncMonitoringBifrostWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncMonitoringBifrostWithRawResponse(self)

    def list_events(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        search: str | None = None,
        protocol: BifrostProtocol | BifrostProtocolLiteral | None = None,
        status: BifrostEventStatus | BifrostEventStatusLiteral | None = None,
        cursor: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[BifrostEventDto, AsyncMonitoringBifrostListEventsPage]:
        """Get the Bifrost data-consumption audit event feed (paginated, newest
        first). Restricted to organization editors/admins — the per-event feed
        names who touched sensitive data (mirrors `get_monitoring_logs`'s gate).

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed.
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
                            "from": from_,
                            "to": to,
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
        return AsyncPaginator(
            lambda: AsyncMonitoringBifrostListEventsPage._first(fetch, cursor, paging)
        )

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
    ) -> BifrostOverviewResponse:
        """Get Bifrost data-consumption KPI aggregates for an organization.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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
        return decode_response(response, BifrostOverviewResponse)

    async def list_timeseries(
        self,
        organization_id: UUID,
        *,
        metric: TimeseriesMetric | TimeseriesMetricLiteral,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BifrostTimeseriesResponse:
        """Get Bifrost data-consumption volume over time, broken down by protocol.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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
                        "from": from_,
                        "to": to,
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

    async def retrieve_top(
        self,
        organization_id: UUID,
        *,
        dimension: TopDimension | TopDimensionLiteral,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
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
        table with no classification row as `"unclassified"` — never fabricated.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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
                        "from": from_,
                        "to": to,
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


class AsyncMonitoringBifrostWithRawResponse:
    """The methods of :class:`AsyncMonitoringBifrost`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncMonitoringBifrost) -> None:
        self.list_events = async_to_raw_response_wrapper(resource.list_events)
        self.retrieve_overview = async_to_raw_response_wrapper(
            resource.retrieve_overview
        )
        self.list_timeseries = async_to_raw_response_wrapper(resource.list_timeseries)
        self.retrieve_top = async_to_raw_response_wrapper(resource.retrieve_top)


class MonitoringBifrost(ApiBaseSync):
    """Monitoring bifrost API."""

    @property
    def with_raw_response(self) -> MonitoringBifrostWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return MonitoringBifrostWithRawResponse(self)

    def list_events(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        search: str | None = None,
        protocol: BifrostProtocol | BifrostProtocolLiteral | None = None,
        status: BifrostEventStatus | BifrostEventStatusLiteral | None = None,
        cursor: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> MonitoringBifrostListEventsPage:
        """Get the Bifrost data-consumption audit event feed (paginated, newest
        first). Restricted to organization editors/admins — the per-event feed
        names who touched sensitive data (mirrors `get_monitoring_logs`'s gate).

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed.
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
                            "from": from_,
                            "to": to,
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
        return MonitoringBifrostListEventsPage._first(fetch, cursor, paging)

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
    ) -> BifrostOverviewResponse:
        """Get Bifrost data-consumption KPI aggregates for an organization.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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
        return decode_response(response, BifrostOverviewResponse)

    def list_timeseries(
        self,
        organization_id: UUID,
        *,
        metric: TimeseriesMetric | TimeseriesMetricLiteral,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BifrostTimeseriesResponse:
        """Get Bifrost data-consumption volume over time, broken down by protocol.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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
                        "from": from_,
                        "to": to,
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

    def retrieve_top(
        self,
        organization_id: UUID,
        *,
        dimension: TopDimension | TopDimensionLiteral,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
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
        table with no classification row as `"unclassified"` — never fabricated.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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
                        "from": from_,
                        "to": to,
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


class MonitoringBifrostWithRawResponse:
    """The methods of :class:`MonitoringBifrost`, returning an :class:`APIResponse`."""

    def __init__(self, resource: MonitoringBifrost) -> None:
        self.list_events = to_raw_response_wrapper(resource.list_events)
        self.retrieve_overview = to_raw_response_wrapper(resource.retrieve_overview)
        self.list_timeseries = to_raw_response_wrapper(resource.list_timeseries)
        self.retrieve_top = to_raw_response_wrapper(resource.retrieve_top)
