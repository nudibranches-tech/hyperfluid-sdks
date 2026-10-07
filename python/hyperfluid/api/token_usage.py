# this file is @generated
"""Token usage API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    MetricsRange,
    ModelUsage,
    ModelUsageTimePoint,
    PrincipalUsage,
    PrincipalUsageTimePoint,
    UsageSource,
    UsageSummary,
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


class AsyncTokenUsage(ApiBaseAsync):
    """Token usage API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncTokenUsageWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncTokenUsageWithRawResponse(self)

    async def list_by_model(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        source: UsageSource | None = None,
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
        range: MetricsRange | None = None,
        source: UsageSource | None = None,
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
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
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
        return response.content

    async def retrieve_summary(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        source: UsageSource | None = None,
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

    async def list_timeseries_by_model(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        source: UsageSource | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ModelUsageTimePoint]:
        """Token consumption over the range, one point per (bucket, model) — the trend
        chart draws a series per model."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-model",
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
        return decode_response(response, list[ModelUsageTimePoint])

    async def list_timeseries_by_principal(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        source: UsageSource | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PrincipalUsageTimePoint]:
        """Token consumption over the range, one point per (bucket, principal) — the
        trend chart draws a series per api key / service account / user."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-principal",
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
        return decode_response(response, list[PrincipalUsageTimePoint])


class AsyncTokenUsageWithRawResponse:
    """The methods of :class:`AsyncTokenUsage`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncTokenUsage) -> None:
        self.list_by_model = async_to_raw_response_wrapper(resource.list_by_model)
        self.list_by_principal = async_to_raw_response_wrapper(
            resource.list_by_principal
        )
        self.retrieve_report = async_to_raw_response_wrapper(resource.retrieve_report)
        self.retrieve_summary = async_to_raw_response_wrapper(resource.retrieve_summary)
        self.list_timeseries_by_model = async_to_raw_response_wrapper(
            resource.list_timeseries_by_model
        )
        self.list_timeseries_by_principal = async_to_raw_response_wrapper(
            resource.list_timeseries_by_principal
        )


class TokenUsage(ApiBaseSync):
    """Token usage API."""

    @property
    def with_raw_response(self) -> TokenUsageWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return TokenUsageWithRawResponse(self)

    def list_by_model(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        source: UsageSource | None = None,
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
        range: MetricsRange | None = None,
        source: UsageSource | None = None,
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
        range: MetricsRange | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> bytes:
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
        return response.content

    def retrieve_summary(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        source: UsageSource | None = None,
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

    def list_timeseries_by_model(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        source: UsageSource | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ModelUsageTimePoint]:
        """Token consumption over the range, one point per (bucket, model) — the trend
        chart draws a series per model."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-model",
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
        return decode_response(response, list[ModelUsageTimePoint])

    def list_timeseries_by_principal(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | None = None,
        source: UsageSource | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PrincipalUsageTimePoint]:
        """Token consumption over the range, one point per (bucket, principal) — the
        trend chart draws a series per api key / service account / user."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/token-usage/timeseries/by-principal",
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
        return decode_response(response, list[PrincipalUsageTimePoint])


class TokenUsageWithRawResponse:
    """The methods of :class:`TokenUsage`, returning an :class:`APIResponse`."""

    def __init__(self, resource: TokenUsage) -> None:
        self.list_by_model = to_raw_response_wrapper(resource.list_by_model)
        self.list_by_principal = to_raw_response_wrapper(resource.list_by_principal)
        self.retrieve_report = to_raw_response_wrapper(resource.retrieve_report)
        self.retrieve_summary = to_raw_response_wrapper(resource.retrieve_summary)
        self.list_timeseries_by_model = to_raw_response_wrapper(
            resource.list_timeseries_by_model
        )
        self.list_timeseries_by_principal = to_raw_response_wrapper(
            resource.list_timeseries_by_principal
        )
