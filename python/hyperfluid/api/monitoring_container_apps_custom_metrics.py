# this file is @generated
"""Monitoring container apps custom metrics API."""

from __future__ import annotations

import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    CustomMetricNamesResponse,
    CustomMetricsQueryRequest,
    CustomMetricsQueryResponse,
    MetricsRange,
    MetricsRangeLiteral,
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
    pass


class AsyncMonitoringContainerAppsCustomMetrics(ApiBaseAsync):
    """Monitoring container apps custom metrics API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncMonitoringContainerAppsCustomMetricsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncMonitoringContainerAppsCustomMetricsWithRawResponse(self)

    async def list_names(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomMetricNamesResponse:
        """List the metric names a container app exposes.

        Names come from the app's own `spec.metrics` endpoint, as collected by the
        `tenant-apps` scrape job. Empty when the app declares no metrics endpoint or
        has not been scraped in the window.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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
        return decode_response(response, CustomMetricNamesResponse)

    async def query(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        query: str,
        from_: datetime | None | Unset = UNSET,
        range: MetricsRange | MetricsRangeLiteral | None | Unset = UNSET,
        to: datetime | None | Unset = UNSET,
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

        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param query: A PromQL expression, at most 2000 characters. Every series selector in it is confined, server-side, to this app's own series.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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
                        from_=from_,
                        query=query,
                        range=range,
                        to=to,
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


class AsyncMonitoringContainerAppsCustomMetricsWithRawResponse:
    """The methods of :class:`AsyncMonitoringContainerAppsCustomMetrics`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncMonitoringContainerAppsCustomMetrics) -> None:
        self.list_names = async_to_raw_response_wrapper(resource.list_names)
        self.query = async_to_raw_response_wrapper(resource.query)


class MonitoringContainerAppsCustomMetrics(ApiBaseSync):
    """Monitoring container apps custom metrics API."""

    @property
    def with_raw_response(self) -> MonitoringContainerAppsCustomMetricsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return MonitoringContainerAppsCustomMetricsWithRawResponse(self)

    def list_names(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CustomMetricNamesResponse:
        """List the metric names a container app exposes.

        Names come from the app's own `spec.metrics` endpoint, as collected by the
        `tenant-apps` scrape job. Empty when the app declares no metrics endpoint or
        has not been scraped in the window.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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
        return decode_response(response, CustomMetricNamesResponse)

    def query(
        self,
        organization_id: UUID,
        app_id: UUID,
        *,
        query: str,
        from_: datetime | None | Unset = UNSET,
        range: MetricsRange | MetricsRangeLiteral | None | Unset = UNSET,
        to: datetime | None | Unset = UNSET,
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

        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param query: A PromQL expression, at most 2000 characters. Every series selector in it is confined, server-side, to this app's own series.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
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
                        from_=from_,
                        query=query,
                        range=range,
                        to=to,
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


class MonitoringContainerAppsCustomMetricsWithRawResponse:
    """The methods of :class:`MonitoringContainerAppsCustomMetrics`, returning an :class:`APIResponse`."""

    def __init__(self, resource: MonitoringContainerAppsCustomMetrics) -> None:
        self.list_names = to_raw_response_wrapper(resource.list_names)
        self.query = to_raw_response_wrapper(resource.query)
