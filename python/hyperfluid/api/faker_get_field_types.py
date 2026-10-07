# this file is @generated
"""Faker get field types API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    GetFakerFieldTypesResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
)


class AsyncFakerGetFieldTypes(ApiBaseAsync):
    """Faker get field types API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFakerGetFieldTypesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFakerGetFieldTypesWithRawResponse(self)

    async def list_data_containers_faker_field_types(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GetFakerFieldTypesResponse:
        """`GET /api/v1/data-containers/faker/field-types`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/faker/field-types",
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
        return decode_response(response, GetFakerFieldTypesResponse)


class AsyncFakerGetFieldTypesWithRawResponse:
    """The methods of :class:`AsyncFakerGetFieldTypes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFakerGetFieldTypes) -> None:
        self.list_data_containers_faker_field_types = async_to_raw_response_wrapper(
            resource.list_data_containers_faker_field_types
        )


class FakerGetFieldTypes(ApiBaseSync):
    """Faker get field types API."""

    @property
    def with_raw_response(self) -> FakerGetFieldTypesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FakerGetFieldTypesWithRawResponse(self)

    def list_data_containers_faker_field_types(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GetFakerFieldTypesResponse:
        """`GET /api/v1/data-containers/faker/field-types`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/faker/field-types",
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
        return decode_response(response, GetFakerFieldTypesResponse)


class FakerGetFieldTypesWithRawResponse:
    """The methods of :class:`FakerGetFieldTypes`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FakerGetFieldTypes) -> None:
        self.list_data_containers_faker_field_types = to_raw_response_wrapper(
            resource.list_data_containers_faker_field_types
        )
