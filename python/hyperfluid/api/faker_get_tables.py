# this file is @generated
"""Faker get tables API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    GetFakerTablesResponse,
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
)


class AsyncFakerGetTables(ApiBaseAsync):
    """Faker get tables API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFakerGetTablesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFakerGetTablesWithRawResponse(self)

    async def list_data_container_faker_tables(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GetFakerTablesResponse:
        """`GET /api/v1/data-containers/faker/{data_container_id}/tables`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/faker/{data_container_id}/tables",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, GetFakerTablesResponse)


class AsyncFakerGetTablesWithRawResponse:
    """The methods of :class:`AsyncFakerGetTables`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFakerGetTables) -> None:
        self.list_data_container_faker_tables = async_to_raw_response_wrapper(
            resource.list_data_container_faker_tables
        )


class FakerGetTables(ApiBaseSync):
    """Faker get tables API."""

    @property
    def with_raw_response(self) -> FakerGetTablesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FakerGetTablesWithRawResponse(self)

    def list_data_container_faker_tables(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GetFakerTablesResponse:
        """`GET /api/v1/data-containers/faker/{data_container_id}/tables`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/faker/{data_container_id}/tables",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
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
        return decode_response(response, GetFakerTablesResponse)


class FakerGetTablesWithRawResponse:
    """The methods of :class:`FakerGetTables`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FakerGetTables) -> None:
        self.list_data_container_faker_tables = to_raw_response_wrapper(
            resource.list_data_container_faker_tables
        )
