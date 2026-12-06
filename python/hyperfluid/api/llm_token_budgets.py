# this file is @generated
"""Llm token budgets API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    Availability,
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
from .llm_token_budgets_budgets import (
    AsyncLlmTokenBudgetsBudgets,
    AsyncLlmTokenBudgetsBudgetsWithRawResponse,
    LlmTokenBudgetsBudgets,
    LlmTokenBudgetsBudgetsWithRawResponse,
)


class AsyncLlmTokenBudgets(ApiBaseAsync):
    """Llm token budgets API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncLlmTokenBudgetsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncLlmTokenBudgetsWithRawResponse(self)

    @functools.cached_property
    def budgets(self) -> AsyncLlmTokenBudgetsBudgets:
        """The budgets API."""
        return AsyncLlmTokenBudgetsBudgets(self._cfg, self._httpx_client)

    async def retrieve_organization_sapience_availability(
        self,
        organization_id: UUID,
        *,
        model: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Availability:
        """Typical load of a model per hour of the week, off-peak windows, own use.

        The load is in-flight over capacity of the gateway, over 28 days, with no
        trace of any organization. A model with no bounded capacity answers
        `state: no_capacity_data` and no chart. A model that is not a shared model
        or one of the organization's own servings is a 404.

        :param model: A shared model, or one of the organization's own servings."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/availability",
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
        return decode_response(response, Availability)


class AsyncLlmTokenBudgetsWithRawResponse:
    """The methods of :class:`AsyncLlmTokenBudgets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncLlmTokenBudgets) -> None:
        self._resource = resource
        self.retrieve_organization_sapience_availability = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_sapience_availability
            )
        )

    @property
    def budgets(self) -> AsyncLlmTokenBudgetsBudgetsWithRawResponse:
        """The budgets API."""
        return AsyncLlmTokenBudgetsBudgetsWithRawResponse(self._resource.budgets)


class LlmTokenBudgets(ApiBaseSync):
    """Llm token budgets API."""

    @property
    def with_raw_response(self) -> LlmTokenBudgetsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return LlmTokenBudgetsWithRawResponse(self)

    @functools.cached_property
    def budgets(self) -> LlmTokenBudgetsBudgets:
        """The budgets API."""
        return LlmTokenBudgetsBudgets(self._cfg, self._httpx_client)

    def retrieve_organization_sapience_availability(
        self,
        organization_id: UUID,
        *,
        model: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Availability:
        """Typical load of a model per hour of the week, off-peak windows, own use.

        The load is in-flight over capacity of the gateway, over 28 days, with no
        trace of any organization. A model with no bounded capacity answers
        `state: no_capacity_data` and no chart. A model that is not a shared model
        or one of the organization's own servings is a 404.

        :param model: A shared model, or one of the organization's own servings."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/availability",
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
        return decode_response(response, Availability)


class LlmTokenBudgetsWithRawResponse:
    """The methods of :class:`LlmTokenBudgets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: LlmTokenBudgets) -> None:
        self._resource = resource
        self.retrieve_organization_sapience_availability = to_raw_response_wrapper(
            resource.retrieve_organization_sapience_availability
        )

    @property
    def budgets(self) -> LlmTokenBudgetsBudgetsWithRawResponse:
        """The budgets API."""
        return LlmTokenBudgetsBudgetsWithRawResponse(self._resource.budgets)
