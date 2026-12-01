# this file is @generated
"""Token usage timeseries API."""

from __future__ import annotations

import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    MetricsRange,
    MetricsRangeLiteral,
    ModelUsageTimePoint,
    PrincipalUsageTimePoint,
    UsageSource,
    UsageSourceLiteral,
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


class AsyncTokenUsageTimeseries(ApiBaseAsync):
    """Token usage timeseries API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncTokenUsageTimeseriesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncTokenUsageTimeseriesWithRawResponse(self)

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
    ) -> list[ModelUsageTimePoint]:
        """Token consumption over the window, one point per (bucket, model) — the
        trend chart draws a series per model.

        :param range: Trailing window ending now. Not combined with `from`/`to`.
        :param from_: Start of the window, RFC 3339. Given with `to`.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param source: Force a store. Without it, the live one answers when it still holds the whole window, the hourly rollup otherwise."""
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
        return decode_response(response, list[ModelUsageTimePoint])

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
    ) -> list[PrincipalUsageTimePoint]:
        """Token consumption over the window, one point per (bucket, principal) — the
        trend chart draws a series per api key / service account / user.

        :param range: Trailing window ending now. Not combined with `from`/`to`.
        :param from_: Start of the window, RFC 3339. Given with `to`.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param source: Force a store. Without it, the live one answers when it still holds the whole window, the hourly rollup otherwise."""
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
        return decode_response(response, list[PrincipalUsageTimePoint])


class AsyncTokenUsageTimeseriesWithRawResponse:
    """The methods of :class:`AsyncTokenUsageTimeseries`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncTokenUsageTimeseries) -> None:
        self.list_by_model = async_to_raw_response_wrapper(resource.list_by_model)
        self.list_by_principal = async_to_raw_response_wrapper(
            resource.list_by_principal
        )


class TokenUsageTimeseries(ApiBaseSync):
    """Token usage timeseries API."""

    @property
    def with_raw_response(self) -> TokenUsageTimeseriesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return TokenUsageTimeseriesWithRawResponse(self)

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
    ) -> list[ModelUsageTimePoint]:
        """Token consumption over the window, one point per (bucket, model) — the
        trend chart draws a series per model.

        :param range: Trailing window ending now. Not combined with `from`/`to`.
        :param from_: Start of the window, RFC 3339. Given with `to`.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param source: Force a store. Without it, the live one answers when it still holds the whole window, the hourly rollup otherwise."""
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
        return decode_response(response, list[ModelUsageTimePoint])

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
    ) -> list[PrincipalUsageTimePoint]:
        """Token consumption over the window, one point per (bucket, principal) — the
        trend chart draws a series per api key / service account / user.

        :param range: Trailing window ending now. Not combined with `from`/`to`.
        :param from_: Start of the window, RFC 3339. Given with `to`.
        :param to: End of the window (exclusive), RFC 3339, after `from`. The window is fitted (read up to now, its newest 400 days) and echoed by the answer.
        :param source: Force a store. Without it, the live one answers when it still holds the whole window, the hourly rollup otherwise."""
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
        return decode_response(response, list[PrincipalUsageTimePoint])


class TokenUsageTimeseriesWithRawResponse:
    """The methods of :class:`TokenUsageTimeseries`, returning an :class:`APIResponse`."""

    def __init__(self, resource: TokenUsageTimeseries) -> None:
        self.list_by_model = to_raw_response_wrapper(resource.list_by_model)
        self.list_by_principal = to_raw_response_wrapper(resource.list_by_principal)
