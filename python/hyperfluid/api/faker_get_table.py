# this file is @generated
"""Faker get table API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    GetFakerTableResponse,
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


class AsyncFakerGetTable(ApiBaseAsync):
    """Faker get table API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFakerGetTableWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFakerGetTableWithRawResponse(self)

    async def retrieve_data_container_faker_table(
        self,
        data_container_id: UUID,
        table_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GetFakerTableResponse:
        """`GET /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/faker/{data_container_id}/tables/{table_id}",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "table_id": encode_path_param(
                        "table_id", table_id, "simple", False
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
        return decode_response(response, GetFakerTableResponse)


class AsyncFakerGetTableWithRawResponse:
    """The methods of :class:`AsyncFakerGetTable`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFakerGetTable) -> None:
        self.retrieve_data_container_faker_table = async_to_raw_response_wrapper(
            resource.retrieve_data_container_faker_table
        )


class FakerGetTable(ApiBaseSync):
    """Faker get table API."""

    @property
    def with_raw_response(self) -> FakerGetTableWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FakerGetTableWithRawResponse(self)

    def retrieve_data_container_faker_table(
        self,
        data_container_id: UUID,
        table_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GetFakerTableResponse:
        """`GET /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/faker/{data_container_id}/tables/{table_id}",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "table_id": encode_path_param(
                        "table_id", table_id, "simple", False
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
        return decode_response(response, GetFakerTableResponse)


class FakerGetTableWithRawResponse:
    """The methods of :class:`FakerGetTable`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FakerGetTable) -> None:
        self.retrieve_data_container_faker_table = to_raw_response_wrapper(
            resource.retrieve_data_container_faker_table
        )
