# this file is @generated
"""Faker delete table API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    encode_path_param,
)


class AsyncFakerDeleteTable(ApiBaseAsync):
    """Faker delete table API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFakerDeleteTableWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFakerDeleteTableWithRawResponse(self)

    async def delete_data_container_faker_table(
        self,
        data_container_id: UUID,
        table_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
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


class AsyncFakerDeleteTableWithRawResponse:
    """The methods of :class:`AsyncFakerDeleteTable`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFakerDeleteTable) -> None:
        self.delete_data_container_faker_table = async_to_raw_response_wrapper(
            resource.delete_data_container_faker_table
        )


class FakerDeleteTable(ApiBaseSync):
    """Faker delete table API."""

    @property
    def with_raw_response(self) -> FakerDeleteTableWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FakerDeleteTableWithRawResponse(self)

    def delete_data_container_faker_table(
        self,
        data_container_id: UUID,
        table_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-containers/faker/{data_container_id}/tables/{table_id}`."""
        self._request(
            ApiRequest(
                method="delete",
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


class FakerDeleteTableWithRawResponse:
    """The methods of :class:`FakerDeleteTable`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FakerDeleteTable) -> None:
        self.delete_data_container_faker_table = to_raw_response_wrapper(
            resource.delete_data_container_faker_table
        )
