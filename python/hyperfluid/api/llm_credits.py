# this file is @generated
"""Llm credits API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreditBalance,
    CreditBudgetsResponse,
    CreditLedgerLine,
    CreditLedgerResponse,
    CreditSpendByModelResponse,
    SetKeyBudgetBody,
    SpendBudget,
    SpendWindow,
    SpendWindowLiteral,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pagination import (
    AsyncPaginator,
    OffsetPaging,
    SyncPage,
    async_first_page,
    first_page,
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


class AsyncLlmCredits(ApiBaseAsync):
    """Llm credits API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncLlmCreditsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncLlmCreditsWithRawResponse(self)

    async def list_organization_sapience_credits(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreditBalance:
        """What the organization holds.

        An organization that has never been granted anything gets a zero balance
        rather than a 404: holding nothing is a state, not an absence."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/credits",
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
        return decode_response(response, CreditBalance)

    async def list_organization_sapience_credits_budgets(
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

    async def update_organization_sapience_credits_budgets(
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
        ceiling a suggestion.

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
                        window=t.cast("SpendWindow", window),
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

    async def delete_organization_sapience_credit_budget(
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

    async def retrieve_organization_sapience_credits_by_model(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreditSpendByModelResponse:
        """Where the credits went, by model."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/credits/by-model",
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
        return decode_response(response, CreditSpendByModelResponse)

    def retrieve_organization_sapience_credits_ledger(
        self,
        organization_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[CreditLedgerLine, CreditLedgerResponse]:
        """The statement, newest first."""

        async def fetch(page_param: int | None) -> CreditLedgerResponse:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/sapience/credits/ledger",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "limit": limit,
                            "offset": page_param,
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
            return decode_response(response, CreditLedgerResponse)

        paging = OffsetPaging[CreditLedgerResponse, CreditLedgerLine](
            items=lambda body: body.lines,
            total=lambda body: body.total,
        )
        return AsyncPaginator(lambda: async_first_page(fetch, offset, paging))


class AsyncLlmCreditsWithRawResponse:
    """The methods of :class:`AsyncLlmCredits`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncLlmCredits) -> None:
        self.list_organization_sapience_credits = async_to_raw_response_wrapper(
            resource.list_organization_sapience_credits
        )
        self.list_organization_sapience_credits_budgets = async_to_raw_response_wrapper(
            resource.list_organization_sapience_credits_budgets
        )
        self.update_organization_sapience_credits_budgets = (
            async_to_raw_response_wrapper(
                resource.update_organization_sapience_credits_budgets
            )
        )
        self.delete_organization_sapience_credit_budget = async_to_raw_response_wrapper(
            resource.delete_organization_sapience_credit_budget
        )
        self.retrieve_organization_sapience_credits_by_model = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_sapience_credits_by_model
            )
        )
        self.retrieve_organization_sapience_credits_ledger = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_sapience_credits_ledger
            )
        )


class LlmCredits(ApiBaseSync):
    """Llm credits API."""

    @property
    def with_raw_response(self) -> LlmCreditsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return LlmCreditsWithRawResponse(self)

    def list_organization_sapience_credits(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreditBalance:
        """What the organization holds.

        An organization that has never been granted anything gets a zero balance
        rather than a 404: holding nothing is a state, not an absence."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/credits",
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
        return decode_response(response, CreditBalance)

    def list_organization_sapience_credits_budgets(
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

    def update_organization_sapience_credits_budgets(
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
        ceiling a suggestion.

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
                        window=t.cast("SpendWindow", window),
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

    def delete_organization_sapience_credit_budget(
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

    def retrieve_organization_sapience_credits_by_model(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreditSpendByModelResponse:
        """Where the credits went, by model."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/credits/by-model",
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
        return decode_response(response, CreditSpendByModelResponse)

    def retrieve_organization_sapience_credits_ledger(
        self,
        organization_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SyncPage[CreditLedgerLine, CreditLedgerResponse]:
        """The statement, newest first."""

        def fetch(page_param: int | None) -> CreditLedgerResponse:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/sapience/credits/ledger",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "limit": limit,
                            "offset": page_param,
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
            return decode_response(response, CreditLedgerResponse)

        paging = OffsetPaging[CreditLedgerResponse, CreditLedgerLine](
            items=lambda body: body.lines,
            total=lambda body: body.total,
        )
        return first_page(fetch, offset, paging)


class LlmCreditsWithRawResponse:
    """The methods of :class:`LlmCredits`, returning an :class:`APIResponse`."""

    def __init__(self, resource: LlmCredits) -> None:
        self.list_organization_sapience_credits = to_raw_response_wrapper(
            resource.list_organization_sapience_credits
        )
        self.list_organization_sapience_credits_budgets = to_raw_response_wrapper(
            resource.list_organization_sapience_credits_budgets
        )
        self.update_organization_sapience_credits_budgets = to_raw_response_wrapper(
            resource.update_organization_sapience_credits_budgets
        )
        self.delete_organization_sapience_credit_budget = to_raw_response_wrapper(
            resource.delete_organization_sapience_credit_budget
        )
        self.retrieve_organization_sapience_credits_by_model = to_raw_response_wrapper(
            resource.retrieve_organization_sapience_credits_by_model
        )
        self.retrieve_organization_sapience_credits_ledger = to_raw_response_wrapper(
            resource.retrieve_organization_sapience_credits_ledger
        )
