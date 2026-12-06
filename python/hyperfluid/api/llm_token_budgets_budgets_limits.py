# this file is @generated
"""Llm token budgets budgets limits API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    SelfLimitInput,
    SelfLimits,
    SetSelfLimitsRequest,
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
)

if t.TYPE_CHECKING:
    from ..models import (
        SelfLimitInputParam,
    )


class AsyncLlmTokenBudgetsBudgetsLimits(ApiBaseAsync):
    """Llm token budgets budgets limits API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncLlmTokenBudgetsBudgetsLimitsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncLlmTokenBudgetsBudgetsLimitsWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SelfLimits:
        """The limits the organization set on itself."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/budgets/limits",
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
        return decode_response(response, SelfLimits)

    async def update(
        self,
        organization_id: UUID,
        *,
        limits: t.Sequence[SelfLimitInput | SelfLimitInputParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SelfLimits:
        """Replace the limits the organization set on itself.

        The body is the WHOLE list: a row absent from it is lifted, and sending the
        same list twice changes nothing. A limit can only tighten what the contract
        gives: above the contract's value for the same target, or zero, it is
        refused with 422. The platform's own rows are never touched. Requires
        `organization:update`. `api_key` rows are refused with 422 and never
        deleted by this write: a key's budget is set on
        `PUT .../api-keys/{key_id}/rate-limits`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/sapience/budgets/limits",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetSelfLimitsRequest(
                        limits=limits,
                    ),
                    SetSelfLimitsRequest,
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
        return decode_response(response, SelfLimits)


class AsyncLlmTokenBudgetsBudgetsLimitsWithRawResponse:
    """The methods of :class:`AsyncLlmTokenBudgetsBudgetsLimits`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncLlmTokenBudgetsBudgetsLimits) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)


class LlmTokenBudgetsBudgetsLimits(ApiBaseSync):
    """Llm token budgets budgets limits API."""

    @property
    def with_raw_response(self) -> LlmTokenBudgetsBudgetsLimitsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return LlmTokenBudgetsBudgetsLimitsWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SelfLimits:
        """The limits the organization set on itself."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/budgets/limits",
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
        return decode_response(response, SelfLimits)

    def update(
        self,
        organization_id: UUID,
        *,
        limits: t.Sequence[SelfLimitInput | SelfLimitInputParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SelfLimits:
        """Replace the limits the organization set on itself.

        The body is the WHOLE list: a row absent from it is lifted, and sending the
        same list twice changes nothing. A limit can only tighten what the contract
        gives: above the contract's value for the same target, or zero, it is
        refused with 422. The platform's own rows are never touched. Requires
        `organization:update`. `api_key` rows are refused with 422 and never
        deleted by this write: a key's budget is set on
        `PUT .../api-keys/{key_id}/rate-limits`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/sapience/budgets/limits",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetSelfLimitsRequest(
                        limits=limits,
                    ),
                    SetSelfLimitsRequest,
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
        return decode_response(response, SelfLimits)


class LlmTokenBudgetsBudgetsLimitsWithRawResponse:
    """The methods of :class:`LlmTokenBudgetsBudgetsLimits`, returning an :class:`APIResponse`."""

    def __init__(self, resource: LlmTokenBudgetsBudgetsLimits) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
