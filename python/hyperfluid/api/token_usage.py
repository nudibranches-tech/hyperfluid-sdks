# this file is @generated
"""Token usage API."""

from __future__ import annotations

import functools
import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    AiUsageBreakdownResponse,
    AiUsagePrincipalType,
    AiUsagePrincipalTypeLiteral,
    AiUsageSummaryResponse,
    AiUsageTimeseriesResponse,
    MetricsRange,
    MetricsRangeLiteral,
    ModelSitesResponse,
    ModelUsage,
    OrgAiUsageGroupBy,
    OrgAiUsageGroupByLiteral,
    PrincipalUsage,
    UsageBySiteResponse,
    UsageSource,
    UsageSourceLiteral,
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

    async def list_organization_inference_sites(
        self,
        organization_id: UUID,
        *,
        model: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ModelSitesResponse:
        """The sites serving a shared model, with their certifications and whether
        they are the organization's own.

        The implicit local site is listed when the model runs in the cluster and a
        local site name is configured. Each site says whether its engines keep the
        organization's prompt cache apart from other organizations'
        (`cache_isolated`, read from the gateway; `null` when it cannot tell).

        :param model: The shared model's name."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/inference/sites",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "model": model,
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
        return decode_response(response, ModelSitesResponse)

    async def retrieve_organization_inference_usage_by_site(
        self,
        organization_id: UUID,
        *,
        from_: datetime,
        to: datetime,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UsageBySiteResponse:
        """Tokens and requests of the organization per serving site and route reason.

        Read from the hourly rollup, so it lags by up to an hour and covers up to
        the last 400 days. Usage the gateway did not attribute to a site comes back
        as a row with neither `site` nor `route_reason`.

        :param from_: Start of the window, RFC 3339.
        :param to: End of the window (exclusive), RFC 3339, after `from`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/inference/usage-by-site",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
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
        return decode_response(response, UsageBySiteResponse)

    async def retrieve_organization_sapience_ai_usage_breakdown(
        self,
        organization_id: UUID,
        *,
        from_: datetime,
        to: datetime,
        group_by: OrgAiUsageGroupBy | OrgAiUsageGroupByLiteral,
        models: str | None = None,
        principal_type: AiUsagePrincipalType
        | AiUsagePrincipalTypeLiteral
        | None = None,
        principal_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiUsageBreakdownResponse:
        """The organization's AI usage over a window, one row per model or principal.

        Sorted by total tokens, at most 500 rows.

        :param from_: Start of the window, RFC 3339.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param models: Comma-separated model names, matched exactly.
        :param principal_type: With `principal_id`: restrict to one principal."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/ai-usage/breakdown",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
                        "models": models,
                        "principal_type": principal_type,
                        "principal_id": principal_id,
                        "group_by": group_by,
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
        return decode_response(response, AiUsageBreakdownResponse)

    async def retrieve_organization_sapience_ai_usage_summary(
        self,
        organization_id: UUID,
        *,
        from_: datetime,
        to: datetime,
        models: str | None = None,
        principal_type: AiUsagePrincipalType
        | AiUsagePrincipalTypeLiteral
        | None = None,
        principal_id: str | None = None,
        compare: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiUsageSummaryResponse:
        """Totals of the organization's AI usage over a window.

        Answered from the live metrics store when it holds the whole window, from the
        hourly rollup otherwise (`source`). On the rollup the error count and the
        latency figures are `null`. With `compare=true`, `previous` holds the same
        totals for the window of equal length that ends at `from`.

        :param from_: Start of the window, RFC 3339.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param models: Comma-separated model names, matched exactly.
        :param principal_type: With `principal_id`: restrict to one principal.
        :param compare: Also answer for the window of the same length ending at `from`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/ai-usage/summary",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
                        "models": models,
                        "principal_type": principal_type,
                        "principal_id": principal_id,
                        "compare": compare,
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
        return decode_response(response, AiUsageSummaryResponse)

    async def list_organization_sapience_ai_usage_timeseries(
        self,
        organization_id: UUID,
        *,
        from_: datetime,
        to: datetime,
        group_by: OrgAiUsageGroupBy | OrgAiUsageGroupByLiteral,
        models: str | None = None,
        principal_type: AiUsagePrincipalType
        | AiUsagePrincipalTypeLiteral
        | None = None,
        principal_id: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiUsageTimeseriesResponse:
        """The organization's AI usage over time, one series per model or principal.

        The `limit` largest series by total tokens are returned, the rest summed into
        one `__other__` series. Every series has a point for every step, ascending,
        zero-filled. A point's `ts` is the start of its step.

        :param from_: Start of the window, RFC 3339.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param models: Comma-separated model names, matched exactly.
        :param principal_type: With `principal_id`: restrict to one principal.
        :param limit: Series kept before the rest is summed into `__other__`: 1 to 20, default 8."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/ai-usage/timeseries",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
                        "models": models,
                        "principal_type": principal_type,
                        "principal_id": principal_id,
                        "group_by": group_by,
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
        return decode_response(response, AiUsageTimeseriesResponse)

    async def list_by_model(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        source: UsageSource | UsageSourceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ModelUsage]:
        """Token totals broken down by model.

        :param range: Trailing window ending now. Not combined with `from`/`to`.
        :param from_: Start of the window, RFC 3339. Given with `to`.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param source: Force a store. Without it, the live one answers when it still holds the whole window, the hourly rollup otherwise."""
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
                        "from": from_,
                        "to": to,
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
        from_: datetime | None = None,
        to: datetime | None = None,
        source: UsageSource | UsageSourceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PrincipalUsage]:
        """Token totals broken down by principal (api key / service account / user).

        :param range: Trailing window ending now. Not combined with `from`/`to`.
        :param from_: Start of the window, RFC 3339. Given with `to`.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param source: Force a store. Without it, the live one answers when it still holds the whole window, the hourly rollup otherwise."""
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
                        "from": from_,
                        "to": to,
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

    async def retrieve_summary(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        source: UsageSource | UsageSourceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UsageSummary:
        """Org-wide token totals for the window.

        :param range: Trailing window ending now. Not combined with `from`/`to`.
        :param from_: Start of the window, RFC 3339. Given with `to`.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param source: Force a store. Without it, the live one answers when it still holds the whole window, the hourly rollup otherwise."""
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
                        "from": from_,
                        "to": to,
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
        self.list_organization_inference_sites = async_to_raw_response_wrapper(
            resource.list_organization_inference_sites
        )
        self.retrieve_organization_inference_usage_by_site = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_inference_usage_by_site
            )
        )
        self.retrieve_organization_sapience_ai_usage_breakdown = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_sapience_ai_usage_breakdown
            )
        )
        self.retrieve_organization_sapience_ai_usage_summary = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_sapience_ai_usage_summary
            )
        )
        self.list_organization_sapience_ai_usage_timeseries = (
            async_to_raw_response_wrapper(
                resource.list_organization_sapience_ai_usage_timeseries
            )
        )
        self.list_by_model = async_to_raw_response_wrapper(resource.list_by_model)
        self.list_by_principal = async_to_raw_response_wrapper(
            resource.list_by_principal
        )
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

    def list_organization_inference_sites(
        self,
        organization_id: UUID,
        *,
        model: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ModelSitesResponse:
        """The sites serving a shared model, with their certifications and whether
        they are the organization's own.

        The implicit local site is listed when the model runs in the cluster and a
        local site name is configured. Each site says whether its engines keep the
        organization's prompt cache apart from other organizations'
        (`cache_isolated`, read from the gateway; `null` when it cannot tell).

        :param model: The shared model's name."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/inference/sites",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "model": model,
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
        return decode_response(response, ModelSitesResponse)

    def retrieve_organization_inference_usage_by_site(
        self,
        organization_id: UUID,
        *,
        from_: datetime,
        to: datetime,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UsageBySiteResponse:
        """Tokens and requests of the organization per serving site and route reason.

        Read from the hourly rollup, so it lags by up to an hour and covers up to
        the last 400 days. Usage the gateway did not attribute to a site comes back
        as a row with neither `site` nor `route_reason`.

        :param from_: Start of the window, RFC 3339.
        :param to: End of the window (exclusive), RFC 3339, after `from`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/inference/usage-by-site",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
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
        return decode_response(response, UsageBySiteResponse)

    def retrieve_organization_sapience_ai_usage_breakdown(
        self,
        organization_id: UUID,
        *,
        from_: datetime,
        to: datetime,
        group_by: OrgAiUsageGroupBy | OrgAiUsageGroupByLiteral,
        models: str | None = None,
        principal_type: AiUsagePrincipalType
        | AiUsagePrincipalTypeLiteral
        | None = None,
        principal_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiUsageBreakdownResponse:
        """The organization's AI usage over a window, one row per model or principal.

        Sorted by total tokens, at most 500 rows.

        :param from_: Start of the window, RFC 3339.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param models: Comma-separated model names, matched exactly.
        :param principal_type: With `principal_id`: restrict to one principal."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/ai-usage/breakdown",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
                        "models": models,
                        "principal_type": principal_type,
                        "principal_id": principal_id,
                        "group_by": group_by,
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
        return decode_response(response, AiUsageBreakdownResponse)

    def retrieve_organization_sapience_ai_usage_summary(
        self,
        organization_id: UUID,
        *,
        from_: datetime,
        to: datetime,
        models: str | None = None,
        principal_type: AiUsagePrincipalType
        | AiUsagePrincipalTypeLiteral
        | None = None,
        principal_id: str | None = None,
        compare: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiUsageSummaryResponse:
        """Totals of the organization's AI usage over a window.

        Answered from the live metrics store when it holds the whole window, from the
        hourly rollup otherwise (`source`). On the rollup the error count and the
        latency figures are `null`. With `compare=true`, `previous` holds the same
        totals for the window of equal length that ends at `from`.

        :param from_: Start of the window, RFC 3339.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param models: Comma-separated model names, matched exactly.
        :param principal_type: With `principal_id`: restrict to one principal.
        :param compare: Also answer for the window of the same length ending at `from`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/ai-usage/summary",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
                        "models": models,
                        "principal_type": principal_type,
                        "principal_id": principal_id,
                        "compare": compare,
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
        return decode_response(response, AiUsageSummaryResponse)

    def list_organization_sapience_ai_usage_timeseries(
        self,
        organization_id: UUID,
        *,
        from_: datetime,
        to: datetime,
        group_by: OrgAiUsageGroupBy | OrgAiUsageGroupByLiteral,
        models: str | None = None,
        principal_type: AiUsagePrincipalType
        | AiUsagePrincipalTypeLiteral
        | None = None,
        principal_id: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiUsageTimeseriesResponse:
        """The organization's AI usage over time, one series per model or principal.

        The `limit` largest series by total tokens are returned, the rest summed into
        one `__other__` series. Every series has a point for every step, ascending,
        zero-filled. A point's `ts` is the start of its step.

        :param from_: Start of the window, RFC 3339.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param models: Comma-separated model names, matched exactly.
        :param principal_type: With `principal_id`: restrict to one principal.
        :param limit: Series kept before the rest is summed into `__other__`: 1 to 20, default 8."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/ai-usage/timeseries",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
                        "models": models,
                        "principal_type": principal_type,
                        "principal_id": principal_id,
                        "group_by": group_by,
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
        return decode_response(response, AiUsageTimeseriesResponse)

    def list_by_model(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        source: UsageSource | UsageSourceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ModelUsage]:
        """Token totals broken down by model.

        :param range: Trailing window ending now. Not combined with `from`/`to`.
        :param from_: Start of the window, RFC 3339. Given with `to`.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param source: Force a store. Without it, the live one answers when it still holds the whole window, the hourly rollup otherwise."""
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
                        "from": from_,
                        "to": to,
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
        from_: datetime | None = None,
        to: datetime | None = None,
        source: UsageSource | UsageSourceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PrincipalUsage]:
        """Token totals broken down by principal (api key / service account / user).

        :param range: Trailing window ending now. Not combined with `from`/`to`.
        :param from_: Start of the window, RFC 3339. Given with `to`.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param source: Force a store. Without it, the live one answers when it still holds the whole window, the hourly rollup otherwise."""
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
                        "from": from_,
                        "to": to,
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

    def retrieve_summary(
        self,
        organization_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        source: UsageSource | UsageSourceLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UsageSummary:
        """Org-wide token totals for the window.

        :param range: Trailing window ending now. Not combined with `from`/`to`.
        :param from_: Start of the window, RFC 3339. Given with `to`.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param source: Force a store. Without it, the live one answers when it still holds the whole window, the hourly rollup otherwise."""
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
                        "from": from_,
                        "to": to,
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
        self.list_organization_inference_sites = to_raw_response_wrapper(
            resource.list_organization_inference_sites
        )
        self.retrieve_organization_inference_usage_by_site = to_raw_response_wrapper(
            resource.retrieve_organization_inference_usage_by_site
        )
        self.retrieve_organization_sapience_ai_usage_breakdown = (
            to_raw_response_wrapper(
                resource.retrieve_organization_sapience_ai_usage_breakdown
            )
        )
        self.retrieve_organization_sapience_ai_usage_summary = to_raw_response_wrapper(
            resource.retrieve_organization_sapience_ai_usage_summary
        )
        self.list_organization_sapience_ai_usage_timeseries = to_raw_response_wrapper(
            resource.list_organization_sapience_ai_usage_timeseries
        )
        self.list_by_model = to_raw_response_wrapper(resource.list_by_model)
        self.list_by_principal = to_raw_response_wrapper(resource.list_by_principal)
        self.retrieve_summary = to_raw_response_wrapper(resource.retrieve_summary)

    @property
    def timeseries(self) -> TokenUsageTimeseriesWithRawResponse:
        """The timeseries API."""
        return TokenUsageTimeseriesWithRawResponse(self._resource.timeseries)
