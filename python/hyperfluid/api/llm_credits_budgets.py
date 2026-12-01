# this file is @generated
"""Llm credits budgets API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreditBudgetsResponse,
    SetKeyBudgetBody,
    SpendBudget,
    SpendWindow,
    SpendWindowLiteral,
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
    pass


class AsyncLlmCreditsBudgets(ApiBaseAsync):
    """Llm credits budgets API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncLlmCreditsBudgetsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncLlmCreditsBudgetsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreditBudgetsResponse:
        """Every ceiling in force for this organization: its own, and its keys'."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/credits/budgets",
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
        return decode_response(response, CreditBudgetsResponse)

    async def update(
        self,
        organization_id: UUID,
        *,
        api_key_id: UUID,
        credits: int,
        window: SpendWindow | SpendWindowLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SpendBudget:
        """Set a ceiling on one API key.

        Refused when it exceeds the organization's own ceiling for the same window:
        a key that could out-spend its organization would make the platform's
        ceiling a suggestion. A ceiling the platform set on the key is not the
        organization's to change: a higher one goes through an access request.

        :param credits: Whole credits, as a human types them."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/sapience/credits/budgets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetKeyBudgetBody(
                        api_key_id=api_key_id,
                        credits=credits,
                        window=window,
                    ),
                    SetKeyBudgetBody,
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
        return decode_response(response, SpendBudget)

    async def delete(
        self,
        organization_id: UUID,
        budget_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Remove a ceiling.

        Only the organization's own rows: a platform-set ceiling bounds our
        exposure and is not the tenant's to delete."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/sapience/credits/budgets/{budget_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "budget_id": encode_path_param(
                        "budget_id", budget_id, "simple", False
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


class AsyncLlmCreditsBudgetsWithRawResponse:
    """The methods of :class:`AsyncLlmCreditsBudgets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncLlmCreditsBudgets) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class LlmCreditsBudgets(ApiBaseSync):
    """Llm credits budgets API."""

    @property
    def with_raw_response(self) -> LlmCreditsBudgetsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return LlmCreditsBudgetsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreditBudgetsResponse:
        """Every ceiling in force for this organization: its own, and its keys'."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/credits/budgets",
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
        return decode_response(response, CreditBudgetsResponse)

    def update(
        self,
        organization_id: UUID,
        *,
        api_key_id: UUID,
        credits: int,
        window: SpendWindow | SpendWindowLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SpendBudget:
        """Set a ceiling on one API key.

        Refused when it exceeds the organization's own ceiling for the same window:
        a key that could out-spend its organization would make the platform's
        ceiling a suggestion. A ceiling the platform set on the key is not the
        organization's to change: a higher one goes through an access request.

        :param credits: Whole credits, as a human types them."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/sapience/credits/budgets",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetKeyBudgetBody(
                        api_key_id=api_key_id,
                        credits=credits,
                        window=window,
                    ),
                    SetKeyBudgetBody,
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
        return decode_response(response, SpendBudget)

    def delete(
        self,
        organization_id: UUID,
        budget_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Remove a ceiling.

        Only the organization's own rows: a platform-set ceiling bounds our
        exposure and is not the tenant's to delete."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/sapience/credits/budgets/{budget_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "budget_id": encode_path_param(
                        "budget_id", budget_id, "simple", False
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


class LlmCreditsBudgetsWithRawResponse:
    """The methods of :class:`LlmCreditsBudgets`, returning an :class:`APIResponse`."""

    def __init__(self, resource: LlmCreditsBudgets) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
