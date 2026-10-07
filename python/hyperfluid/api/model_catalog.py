# this file is @generated
"""Model catalog API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ModelCatalogResponse,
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


class AsyncModelCatalog(ApiBaseAsync):
    """Model catalog API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncModelCatalogWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncModelCatalogWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        *,
        search: str | None = None,
        vendor: str | None = None,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ModelCatalogResponse:
        """The models this organization may add, cheapest first."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/model-catalog",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "search": search,
                        "vendor": vendor,
                        "limit": limit,
                        "offset": offset,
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
        return decode_response(response, ModelCatalogResponse)


class AsyncModelCatalogWithRawResponse:
    """The methods of :class:`AsyncModelCatalog`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncModelCatalog) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)


class ModelCatalog(ApiBaseSync):
    """Model catalog API."""

    @property
    def with_raw_response(self) -> ModelCatalogWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ModelCatalogWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        *,
        search: str | None = None,
        vendor: str | None = None,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ModelCatalogResponse:
        """The models this organization may add, cheapest first."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/model-catalog",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "search": search,
                        "vendor": vendor,
                        "limit": limit,
                        "offset": offset,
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
        return decode_response(response, ModelCatalogResponse)


class ModelCatalogWithRawResponse:
    """The methods of :class:`ModelCatalog`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ModelCatalog) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
