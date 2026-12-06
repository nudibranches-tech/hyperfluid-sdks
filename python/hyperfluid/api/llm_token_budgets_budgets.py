# this file is @generated
"""Llm token budgets budgets API."""

from __future__ import annotations

import functools
import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    BudgetsOverview,
    SlotHistory,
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
from .llm_token_budgets_budgets_limits import (
    AsyncLlmTokenBudgetsBudgetsLimits,
    AsyncLlmTokenBudgetsBudgetsLimitsWithRawResponse,
    LlmTokenBudgetsBudgetsLimits,
    LlmTokenBudgetsBudgetsLimitsWithRawResponse,
)


class AsyncLlmTokenBudgetsBudgets(ApiBaseAsync):
    """Llm token budgets budgets API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncLlmTokenBudgetsBudgetsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncLlmTokenBudgetsBudgetsWithRawResponse(self)

    @functools.cached_property
    def limits(self) -> AsyncLlmTokenBudgetsBudgetsLimits:
        """The limits API."""
        return AsyncLlmTokenBudgetsBudgetsLimits(self._cfg, self._httpx_client)

    async def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BudgetsOverview:
        """Limits, live counters, class per model and off-peak state.

        One entry per budget that carries a limit (the plan's contract numbers, the
        platform's caps, the organization's own), plus the organization's headline
        slot and month. `limit_source` says who set the effective limit."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/budgets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, BudgetsOverview)

    async def list_slots(
        self,
        organization_id: UUID,
        *,
        from_: datetime,
        to: datetime,
        scope: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SlotHistory:
        """Counted and consumed tokens per 2h slot, for the heatmap.

        Oldest first, at most 31 days per read and 20 000 rows (`truncated` says
        when the answer was cut; narrow it with `scope`).

        :param from_: Start of the window, RFC 3339 (inclusive).
        :param to: End of the window, RFC 3339 (exclusive), after `from` and at most 31 days later.
        :param scope: Only this scope (`api_key`, `environment_model`, `environment`, `model`, `organization`)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/budgets/slots",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
                        "scope": scope,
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
        return decode_response(response, SlotHistory)


class AsyncLlmTokenBudgetsBudgetsWithRawResponse:
    """The methods of :class:`AsyncLlmTokenBudgetsBudgets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncLlmTokenBudgetsBudgets) -> None:
        self._resource = resource
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.list_slots = async_to_raw_response_wrapper(resource.list_slots)

    @property
    def limits(self) -> AsyncLlmTokenBudgetsBudgetsLimitsWithRawResponse:
        """The limits API."""
        return AsyncLlmTokenBudgetsBudgetsLimitsWithRawResponse(self._resource.limits)


class LlmTokenBudgetsBudgets(ApiBaseSync):
    """Llm token budgets budgets API."""

    @property
    def with_raw_response(self) -> LlmTokenBudgetsBudgetsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return LlmTokenBudgetsBudgetsWithRawResponse(self)

    @functools.cached_property
    def limits(self) -> LlmTokenBudgetsBudgetsLimits:
        """The limits API."""
        return LlmTokenBudgetsBudgetsLimits(self._cfg, self._httpx_client)

    def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BudgetsOverview:
        """Limits, live counters, class per model and off-peak state.

        One entry per budget that carries a limit (the plan's contract numbers, the
        platform's caps, the organization's own), plus the organization's headline
        slot and month. `limit_source` says who set the effective limit."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/budgets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, BudgetsOverview)

    def list_slots(
        self,
        organization_id: UUID,
        *,
        from_: datetime,
        to: datetime,
        scope: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SlotHistory:
        """Counted and consumed tokens per 2h slot, for the heatmap.

        Oldest first, at most 31 days per read and 20 000 rows (`truncated` says
        when the answer was cut; narrow it with `scope`).

        :param from_: Start of the window, RFC 3339 (inclusive).
        :param to: End of the window, RFC 3339 (exclusive), after `from` and at most 31 days later.
        :param scope: Only this scope (`api_key`, `environment_model`, `environment`, `model`, `organization`)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/budgets/slots",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "from": from_,
                        "to": to,
                        "scope": scope,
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
        return decode_response(response, SlotHistory)


class LlmTokenBudgetsBudgetsWithRawResponse:
    """The methods of :class:`LlmTokenBudgetsBudgets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: LlmTokenBudgetsBudgets) -> None:
        self._resource = resource
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.list_slots = to_raw_response_wrapper(resource.list_slots)

    @property
    def limits(self) -> LlmTokenBudgetsBudgetsLimitsWithRawResponse:
        """The limits API."""
        return LlmTokenBudgetsBudgetsLimitsWithRawResponse(self._resource.limits)
