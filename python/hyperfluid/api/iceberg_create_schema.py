# this file is @generated
"""Iceberg create schema API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateMedallionSchemaRequest,
    IcebergSchemaMetadata,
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


class AsyncIcebergCreateSchema(ApiBaseAsync):
    """Iceberg create schema API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncIcebergCreateSchemaWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIcebergCreateSchemaWithRawResponse(self)

    async def create_data_container_iceberg_schema(
        self,
        data_container_id: UUID,
        *,
        name: str,
        cdc_enabled: bool | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        tier: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergSchemaMetadata:
        """`POST /api/v1/data-containers/iceberg/{data_container_id}/schemas`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/iceberg/{data_container_id}/schemas",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateMedallionSchemaRequest(
                        cdc_enabled=cdc_enabled,
                        description=description,
                        name=name,
                        tier=tier,
                    ),
                    CreateMedallionSchemaRequest,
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
        return decode_response(response, IcebergSchemaMetadata)


class AsyncIcebergCreateSchemaWithRawResponse:
    """The methods of :class:`AsyncIcebergCreateSchema`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIcebergCreateSchema) -> None:
        self.create_data_container_iceberg_schema = async_to_raw_response_wrapper(
            resource.create_data_container_iceberg_schema
        )


class IcebergCreateSchema(ApiBaseSync):
    """Iceberg create schema API."""

    @property
    def with_raw_response(self) -> IcebergCreateSchemaWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IcebergCreateSchemaWithRawResponse(self)

    def create_data_container_iceberg_schema(
        self,
        data_container_id: UUID,
        *,
        name: str,
        cdc_enabled: bool | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        tier: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergSchemaMetadata:
        """`POST /api/v1/data-containers/iceberg/{data_container_id}/schemas`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/iceberg/{data_container_id}/schemas",
                path_params={
                    "data_container_id": encode_path_param(
                        "data_container_id", data_container_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateMedallionSchemaRequest(
                        cdc_enabled=cdc_enabled,
                        description=description,
                        name=name,
                        tier=tier,
                    ),
                    CreateMedallionSchemaRequest,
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
        return decode_response(response, IcebergSchemaMetadata)


class IcebergCreateSchemaWithRawResponse:
    """The methods of :class:`IcebergCreateSchema`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IcebergCreateSchema) -> None:
        self.create_data_container_iceberg_schema = to_raw_response_wrapper(
            resource.create_data_container_iceberg_schema
        )
