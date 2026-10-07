# this file is @generated
"""Faker delete schema API."""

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


class AsyncFakerDeleteSchema(ApiBaseAsync):
    """Faker delete schema API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncFakerDeleteSchemaWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncFakerDeleteSchemaWithRawResponse(self)

    async def delete_data_container_faker_schema(
        self,
        data_container_id: UUID,
        schema_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "schema_id": encode_path_param(
                        "schema_id", schema_id, "simple", False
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


class AsyncFakerDeleteSchemaWithRawResponse:
    """The methods of :class:`AsyncFakerDeleteSchema`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncFakerDeleteSchema) -> None:
        self.delete_data_container_faker_schema = async_to_raw_response_wrapper(
            resource.delete_data_container_faker_schema
        )


class FakerDeleteSchema(ApiBaseSync):
    """Faker delete schema API."""

    @property
    def with_raw_response(self) -> FakerDeleteSchemaWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return FakerDeleteSchemaWithRawResponse(self)

    def delete_data_container_faker_schema(
        self,
        data_container_id: UUID,
        schema_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/data-containers/faker/{data_container_id}/schemas/{schema_id}",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                    "schema_id": encode_path_param(
                        "schema_id", schema_id, "simple", False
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


class FakerDeleteSchemaWithRawResponse:
    """The methods of :class:`FakerDeleteSchema`, returning an :class:`APIResponse`."""

    def __init__(self, resource: FakerDeleteSchema) -> None:
        self.delete_data_container_faker_schema = to_raw_response_wrapper(
            resource.delete_data_container_faker_schema
        )
