# this file is @generated
"""Iceberg create iceberg data container API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateIcebergDataContainerRequestBody,
    DataContainerOverview,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
)

if t.TYPE_CHECKING:
    pass


class AsyncIcebergCreateIcebergDataContainer(ApiBaseAsync):
    """Iceberg create iceberg data container API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncIcebergCreateIcebergDataContainerWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIcebergCreateIcebergDataContainerWithRawResponse(self)

    async def create_iceberg_data_container(
        self,
        *,
        data_dock_id: UUID,
        name: str,
        s3_bucket: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataContainerOverview:
        """Create an Iceberg data container, and wait for its catalog to be ready.

        Deprecated: `POST /api/v1/data-docks/{data_dock_id}/catalogs` declares the
        same catalog without blocking.

        .. deprecated:: This operation is deprecated.

        :param name: Name of the container and of its Trino catalog: lowercase letters, digits and `-`, starting and ending with a letter or digit (e.g. `open-data-catalog`)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/iceberg",
                json_body=to_json_value(
                    CreateIcebergDataContainerRequestBody(
                        data_dock_id=data_dock_id,
                        name=name,
                        s3_bucket=s3_bucket,
                    ),
                    CreateIcebergDataContainerRequestBody,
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
        return decode_response(response, DataContainerOverview)


class AsyncIcebergCreateIcebergDataContainerWithRawResponse:
    """The methods of :class:`AsyncIcebergCreateIcebergDataContainer`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIcebergCreateIcebergDataContainer) -> None:
        self.create_iceberg_data_container = async_to_raw_response_wrapper(
            resource.create_iceberg_data_container
        )


class IcebergCreateIcebergDataContainer(ApiBaseSync):
    """Iceberg create iceberg data container API."""

    @property
    def with_raw_response(self) -> IcebergCreateIcebergDataContainerWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IcebergCreateIcebergDataContainerWithRawResponse(self)

    def create_iceberg_data_container(
        self,
        *,
        data_dock_id: UUID,
        name: str,
        s3_bucket: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataContainerOverview:
        """Create an Iceberg data container, and wait for its catalog to be ready.

        Deprecated: `POST /api/v1/data-docks/{data_dock_id}/catalogs` declares the
        same catalog without blocking.

        .. deprecated:: This operation is deprecated.

        :param name: Name of the container and of its Trino catalog: lowercase letters, digits and `-`, starting and ending with a letter or digit (e.g. `open-data-catalog`)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/iceberg",
                json_body=to_json_value(
                    CreateIcebergDataContainerRequestBody(
                        data_dock_id=data_dock_id,
                        name=name,
                        s3_bucket=s3_bucket,
                    ),
                    CreateIcebergDataContainerRequestBody,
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
        return decode_response(response, DataContainerOverview)


class IcebergCreateIcebergDataContainerWithRawResponse:
    """The methods of :class:`IcebergCreateIcebergDataContainer`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IcebergCreateIcebergDataContainer) -> None:
        self.create_iceberg_data_container = to_raw_response_wrapper(
            resource.create_iceberg_data_container
        )
