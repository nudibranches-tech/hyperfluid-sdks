# this file is @generated
"""Model catalog API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CatalogModel,
    ModelCatalogResponse,
    ModelCatalogSort,
    ModelCatalogSortLiteral,
    SortDir,
    SortDirLiteral,
)
from ..serialization import UNSET, Unset
from ._pages import (
    AsyncModelCatalogRetrievePage,
    ModelCatalogRetrievePage,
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


class AsyncModelCatalog(ApiBaseAsync):
    """Model catalog API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncModelCatalogWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncModelCatalogWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        *,
        search: str | None = None,
        vendor: str | None = None,
        limit: int | None = None,
        offset: int | None = None,
        sort: ModelCatalogSort | ModelCatalogSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[CatalogModel, AsyncModelCatalogRetrievePage]:
        """The models this organization may add, cheapest first unless `sort` asks
        otherwise.

        :param sort: Column to order by. Absent keeps the default, cheapest prompt price first (`prompt_price` ascending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        async def fetch(page_param: int | None) -> ModelCatalogResponse:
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
            return decode_response(response, ModelCatalogResponse)

        paging = OffsetPaging[ModelCatalogResponse, CatalogModel](
            items=lambda body: body.models,
            total=lambda body: body.total,
        )
        return AsyncPaginator(
            lambda: AsyncModelCatalogRetrievePage._first(fetch, offset, paging)
        )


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
        sort: ModelCatalogSort | ModelCatalogSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ModelCatalogRetrievePage:
        """The models this organization may add, cheapest first unless `sort` asks
        otherwise.

        :param sort: Column to order by. Absent keeps the default, cheapest prompt price first (`prompt_price` ascending).
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        def fetch(page_param: int | None) -> ModelCatalogResponse:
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
            return decode_response(response, ModelCatalogResponse)

        paging = OffsetPaging[ModelCatalogResponse, CatalogModel](
            items=lambda body: body.models,
            total=lambda body: body.total,
        )
        return ModelCatalogRetrievePage._first(fetch, offset, paging)


class ModelCatalogWithRawResponse:
    """The methods of :class:`ModelCatalog`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ModelCatalog) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
