# this file is @generated
"""Token usage API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    MetricsRange,
    MetricsRangeLiteral,
    ModelUsage,
    PrincipalUsage,
    UsageSource,
    UsageSourceLiteral,
    UsageSummary,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncBinaryResponse,
    BinaryResponse,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)
from .token_usage_timeseries import (
    AsyncTokenUsageTimeseries,
    AsyncTokenUsageTimeseriesWithRawResponse,
    TokenUsageTimeseries,
    TokenUsageTimeseriesWithRawResponse,
)


class AsyncTokenUsage(ApiBaseAsync):
    """Token usage API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncTokenUsageWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncTokenUsageWithRawResponse(self)

    @functools.cached_property
    def timeseries(self) -> AsyncTokenUsageTimeseries:
        """The timeseries API."""
        return AsyncTokenUsageTimeseries(self._cfg, self._httpx_client)

    async def list_by_model(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        source: UsageSource | UsageSourceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ModelUsage]:
        """Token totals broken down by model."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/token-usage/by-model",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "source": source,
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
        return decode_response(response, list[ModelUsage])

    async def list_by_principal(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        source: UsageSource | UsageSourceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PrincipalUsage]:
        """Token totals broken down by principal (api key / service account / user)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/token-usage/by-principal",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "source": source,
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
        return decode_response(response, list[PrincipalUsage])

    async def retrieve_report(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncBinaryResponse:
        """Accounting report as a downloadable PDF (totals + by-model + by-principal
        tables) for the range."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/token-usage/report.pdf",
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
                binary=True,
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
        return AsyncBinaryResponse(response)

    async def retrieve_summary(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        source: UsageSource | UsageSourceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UsageSummary:
        """Org-wide token totals for the range."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/token-usage/summary",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "source": source,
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
        return decode_response(response, UsageSummary)


class AsyncTokenUsageWithRawResponse:
    """The methods of :class:`AsyncTokenUsage`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncTokenUsage) -> None:
        self._resource = resource
        self.list_by_model = async_to_raw_response_wrapper(resource.list_by_model)
        self.list_by_principal = async_to_raw_response_wrapper(
            resource.list_by_principal
        )
        self.retrieve_report = async_to_raw_response_wrapper(resource.retrieve_report)
        self.retrieve_summary = async_to_raw_response_wrapper(resource.retrieve_summary)

    @property
    def timeseries(self) -> AsyncTokenUsageTimeseriesWithRawResponse:
        """The timeseries API."""
        return AsyncTokenUsageTimeseriesWithRawResponse(self._resource.timeseries)


class TokenUsage(ApiBaseSync):
    """Token usage API."""

    @property
    def with_raw_response(self) -> TokenUsageWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return TokenUsageWithRawResponse(self)

    @functools.cached_property
    def timeseries(self) -> TokenUsageTimeseries:
        """The timeseries API."""
        return TokenUsageTimeseries(self._cfg, self._httpx_client)

    def list_by_model(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        source: UsageSource | UsageSourceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ModelUsage]:
        """Token totals broken down by model."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/token-usage/by-model",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "source": source,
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
        return decode_response(response, list[ModelUsage])

    def list_by_principal(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        source: UsageSource | UsageSourceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PrincipalUsage]:
        """Token totals broken down by principal (api key / service account / user)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/token-usage/by-principal",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "source": source,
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
        return decode_response(response, list[PrincipalUsage])

    def retrieve_report(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BinaryResponse:
        """Accounting report as a downloadable PDF (totals + by-model + by-principal
        tables) for the range."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/token-usage/report.pdf",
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
                binary=True,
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
        return BinaryResponse(response)

    def retrieve_summary(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        source: UsageSource | UsageSourceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UsageSummary:
        """Org-wide token totals for the range."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/token-usage/summary",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "range": range,
                        "source": source,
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
        return decode_response(response, UsageSummary)


class TokenUsageWithRawResponse:
    """The methods of :class:`TokenUsage`, returning an :class:`APIResponse`."""

    def __init__(self, resource: TokenUsage) -> None:
        self._resource = resource
        self.list_by_model = to_raw_response_wrapper(resource.list_by_model)
        self.list_by_principal = to_raw_response_wrapper(resource.list_by_principal)
        self.retrieve_report = to_raw_response_wrapper(resource.retrieve_report)
        self.retrieve_summary = to_raw_response_wrapper(resource.retrieve_summary)

    @property
    def timeseries(self) -> TokenUsageTimeseriesWithRawResponse:
        """The timeseries API."""
        return TokenUsageTimeseriesWithRawResponse(self._resource.timeseries)
