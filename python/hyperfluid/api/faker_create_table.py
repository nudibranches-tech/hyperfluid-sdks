# this file is @generated
"""Faker create table API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateFakerTableRequest,
    FakerTableOverview,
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


class AsyncFakerCreateTable(ApiBaseAsync):
    """Faker create table API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFakerCreateTableWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFakerCreateTableWithRawResponse(self)

    async def create_data_container_faker_schema_table(
        self,
        data_container_id: UUID,
        schema_id: UUID,
        *,
        name: str,
        sql_request: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FakerTableOverview:
        """`POST /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "schema_id": encode_path_param(
                        "schema_id", schema_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateFakerTableRequest(
                        name=name,
                        sql_request=sql_request,
                    ),
                    CreateFakerTableRequest,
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
        return decode_response(response, FakerTableOverview)


class AsyncFakerCreateTableWithRawResponse:
    """The methods of :class:`AsyncFakerCreateTable`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFakerCreateTable) -> None:
        self.create_data_container_faker_schema_table = async_to_raw_response_wrapper(
            resource.create_data_container_faker_schema_table
        )


class FakerCreateTable(ApiBaseSync):
    """Faker create table API."""

    @property
    def with_raw_response(self) -> FakerCreateTableWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FakerCreateTableWithRawResponse(self)

    def create_data_container_faker_schema_table(
        self,
        data_container_id: UUID,
        schema_id: UUID,
        *,
        name: str,
        sql_request: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FakerTableOverview:
        """`POST /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "schema_id": encode_path_param(
                        "schema_id", schema_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateFakerTableRequest(
                        name=name,
                        sql_request=sql_request,
                    ),
                    CreateFakerTableRequest,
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
        return decode_response(response, FakerTableOverview)


class FakerCreateTableWithRawResponse:
    """The methods of :class:`FakerCreateTable`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FakerCreateTable) -> None:
        self.create_data_container_faker_schema_table = to_raw_response_wrapper(
            resource.create_data_container_faker_schema_table
        )
