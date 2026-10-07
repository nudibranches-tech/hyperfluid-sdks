# this file is @generated
"""Iceberg get iceberg data container API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    IcebergConnectorDataContainer,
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


class AsyncIcebergGetIcebergDataContainer(ApiBaseAsync):
    """Iceberg get iceberg data container API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncIcebergGetIcebergDataContainerWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncIcebergGetIcebergDataContainerWithRawResponse(self)

    async def retrieve_data_container_iceberg(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergConnectorDataContainer:
        """`GET /api/v1/data-containers/iceberg/{data_container_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/iceberg/{data_container_id}",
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
        return decode_response(response, IcebergConnectorDataContainer)


class AsyncIcebergGetIcebergDataContainerWithRawResponse:
    """The methods of :class:`AsyncIcebergGetIcebergDataContainer`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncIcebergGetIcebergDataContainer) -> None:
        self.retrieve_data_container_iceberg = async_to_raw_response_wrapper(
            resource.retrieve_data_container_iceberg
        )


class IcebergGetIcebergDataContainer(ApiBaseSync):
    """Iceberg get iceberg data container API."""

    @property
    def with_raw_response(self) -> IcebergGetIcebergDataContainerWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return IcebergGetIcebergDataContainerWithRawResponse(self)

    def retrieve_data_container_iceberg(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IcebergConnectorDataContainer:
        """`GET /api/v1/data-containers/iceberg/{data_container_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/iceberg/{data_container_id}",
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
        return decode_response(response, IcebergConnectorDataContainer)


class IcebergGetIcebergDataContainerWithRawResponse:
    """The methods of :class:`IcebergGetIcebergDataContainer`, returning an :class:`APIResponse`."""

    def __init__(self, resource: IcebergGetIcebergDataContainer) -> None:
        self.retrieve_data_container_iceberg = to_raw_response_wrapper(
            resource.retrieve_data_container_iceberg
        )
