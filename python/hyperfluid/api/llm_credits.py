# this file is @generated
"""Llm credits API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreditBalance,
    CreditLedgerLine,
    CreditLedgerResponse,
    CreditLedgerSort,
    CreditLedgerSortLiteral,
    CreditSpendByModelResponse,
    SortDir,
    SortDirLiteral,
)
from ..serialization import UNSET, Unset
from ._pages import (
    AsyncLlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage,
    LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage,
)
from ._pagination import (
    AsyncPaginator,
    OffsetPaging,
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
from .llm_credits_budgets import (
    AsyncLlmCreditsBudgets,
    AsyncLlmCreditsBudgetsWithRawResponse,
    LlmCreditsBudgets,
    LlmCreditsBudgetsWithRawResponse,
)


class AsyncLlmCredits(ApiBaseAsync):
    """Llm credits API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncLlmCreditsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncLlmCreditsWithRawResponse(self)

    @functools.cached_property
    def budgets(self) -> AsyncLlmCreditsBudgets:
        """The budgets API."""
        return AsyncLlmCreditsBudgets(self._cfg, self._httpx_client)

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
        sort: CreditLedgerSort | CreditLedgerSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        CreditLedgerLine, AsyncLlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage
    ]:
        """The statement, newest first unless `sort` asks otherwise.

        :param sort: Column to order by. Absent keeps the default, newest line first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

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
                            "sort": sort,
                            "dir": dir,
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
        return AsyncPaginator(
            lambda: AsyncLlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage._first(
                fetch, offset, paging
            )
        )


class AsyncLlmCreditsWithRawResponse:
    """The methods of :class:`AsyncLlmCredits`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncLlmCredits) -> None:
        self._resource = resource
        self.list_organization_sapience_credits = async_to_raw_response_wrapper(
            resource.list_organization_sapience_credits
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

    @property
    def budgets(self) -> AsyncLlmCreditsBudgetsWithRawResponse:
        """The budgets API."""
        return AsyncLlmCreditsBudgetsWithRawResponse(self._resource.budgets)


class LlmCredits(ApiBaseSync):
    """Llm credits API."""

    @property
    def with_raw_response(self) -> LlmCreditsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return LlmCreditsWithRawResponse(self)

    @functools.cached_property
    def budgets(self) -> LlmCreditsBudgets:
        """The budgets API."""
        return LlmCreditsBudgets(self._cfg, self._httpx_client)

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
        sort: CreditLedgerSort | CreditLedgerSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage:
        """The statement, newest first unless `sort` asks otherwise.

        :param sort: Column to order by. Absent keeps the default, newest line first (`created_at` descending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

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
                            "sort": sort,
                            "dir": dir,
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
        return LlmCreditsRetrieveOrganizationSapienceCreditsLedgerPage._first(
            fetch, offset, paging
        )


class LlmCreditsWithRawResponse:
    """The methods of :class:`LlmCredits`, returning an :class:`APIResponse`."""

    def __init__(self, resource: LlmCredits) -> None:
        self._resource = resource
        self.list_organization_sapience_credits = to_raw_response_wrapper(
            resource.list_organization_sapience_credits
        )
        self.retrieve_organization_sapience_credits_by_model = to_raw_response_wrapper(
            resource.retrieve_organization_sapience_credits_by_model
        )
        self.retrieve_organization_sapience_credits_ledger = to_raw_response_wrapper(
            resource.retrieve_organization_sapience_credits_ledger
        )

    @property
    def budgets(self) -> LlmCreditsBudgetsWithRawResponse:
        """The budgets API."""
        return LlmCreditsBudgetsWithRawResponse(self._resource.budgets)
