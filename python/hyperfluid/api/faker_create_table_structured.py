# this file is @generated
"""Faker create table structured API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateFakerTableStructuredRequest,
    FakerTableFields,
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
    from ..models import (
        FakerTableFieldsParam,
    )


class AsyncFakerCreateTableStructured(ApiBaseAsync):
    """Faker create table structured API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFakerCreateTableStructuredWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFakerCreateTableStructuredWithRawResponse(self)

    async def create_faker_table_structured(
        self,
        data_container_id: UUID,
        schema_id: UUID,
        *,
        fields: t.Sequence[FakerTableFields | FakerTableFieldsParam],
        table_name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FakerTableOverview:
        """`POST /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "schema_id": encode_path_param(
                        "schema_id", schema_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateFakerTableStructuredRequest(
                        fields=fields,
                        table_name=table_name,
                    ),
                    CreateFakerTableStructuredRequest,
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


class AsyncFakerCreateTableStructuredWithRawResponse:
    """The methods of :class:`AsyncFakerCreateTableStructured`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFakerCreateTableStructured) -> None:
        self.create_faker_table_structured = async_to_raw_response_wrapper(
            resource.create_faker_table_structured
        )


class FakerCreateTableStructured(ApiBaseSync):
    """Faker create table structured API."""

    @property
    def with_raw_response(self) -> FakerCreateTableStructuredWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FakerCreateTableStructuredWithRawResponse(self)

    def create_faker_table_structured(
        self,
        data_container_id: UUID,
        schema_id: UUID,
        *,
        fields: t.Sequence[FakerTableFields | FakerTableFieldsParam],
        table_name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FakerTableOverview:
        """`POST /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}/tables/structured",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "schema_id": encode_path_param(
                        "schema_id", schema_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateFakerTableStructuredRequest(
                        fields=fields,
                        table_name=table_name,
                    ),
                    CreateFakerTableStructuredRequest,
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


class FakerCreateTableStructuredWithRawResponse:
    """The methods of :class:`FakerCreateTableStructured`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FakerCreateTableStructured) -> None:
        self.create_faker_table_structured = to_raw_response_wrapper(
            resource.create_faker_table_structured
        )
