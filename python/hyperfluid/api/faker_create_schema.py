# this file is @generated
"""Faker create schema API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateFakerSchemaRequest,
    FakerSchemaOverview,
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


class AsyncFakerCreateSchema(ApiBaseAsync):
    """Faker create schema API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFakerCreateSchemaWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFakerCreateSchemaWithRawResponse(self)

    async def create_data_container_faker_schema(
        self,
        data_container_id: UUID,
        *,
        description: str,
        name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FakerSchemaOverview:
        """`POST /api/v1/data-containers/faker/{data_container_id}/schemas`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/faker/{data_container_id}/schemas",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateFakerSchemaRequest(
                        description=description,
                        name=name,
                    ),
                    CreateFakerSchemaRequest,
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
        return decode_response(response, FakerSchemaOverview)


class AsyncFakerCreateSchemaWithRawResponse:
    """The methods of :class:`AsyncFakerCreateSchema`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFakerCreateSchema) -> None:
        self.create_data_container_faker_schema = async_to_raw_response_wrapper(
            resource.create_data_container_faker_schema
        )


class FakerCreateSchema(ApiBaseSync):
    """Faker create schema API."""

    @property
    def with_raw_response(self) -> FakerCreateSchemaWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FakerCreateSchemaWithRawResponse(self)

    def create_data_container_faker_schema(
        self,
        data_container_id: UUID,
        *,
        description: str,
        name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FakerSchemaOverview:
        """`POST /api/v1/data-containers/faker/{data_container_id}/schemas`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/faker/{data_container_id}/schemas",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateFakerSchemaRequest(
                        description=description,
                        name=name,
                    ),
                    CreateFakerSchemaRequest,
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
        return decode_response(response, FakerSchemaOverview)


class FakerCreateSchemaWithRawResponse:
    """The methods of :class:`FakerCreateSchema`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FakerCreateSchema) -> None:
        self.create_data_container_faker_schema = to_raw_response_wrapper(
            resource.create_data_container_faker_schema
        )
