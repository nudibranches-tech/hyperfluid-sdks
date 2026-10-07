# this file is @generated
"""Get data container API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DataContainerOverview,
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


class AsyncGetDataContainer(ApiBaseAsync):
    """Get data container API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncGetDataContainerWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncGetDataContainerWithRawResponse(self)

    async def retrieve_data_container(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataContainerOverview:
        """`GET /api/v1/data-containers/{data_container_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}",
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
        return decode_response(response, DataContainerOverview)


class AsyncGetDataContainerWithRawResponse:
    """The methods of :class:`AsyncGetDataContainer`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncGetDataContainer) -> None:
        self.retrieve_data_container = async_to_raw_response_wrapper(
            resource.retrieve_data_container
        )


class GetDataContainer(ApiBaseSync):
    """Get data container API."""

    @property
    def with_raw_response(self) -> GetDataContainerWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return GetDataContainerWithRawResponse(self)

    def retrieve_data_container(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataContainerOverview:
        """`GET /api/v1/data-containers/{data_container_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/{data_container_id}",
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
        return decode_response(response, DataContainerOverview)


class GetDataContainerWithRawResponse:
    """The methods of :class:`GetDataContainer`, returning an :class:`APIResponse`."""

    def __init__(self, resource: GetDataContainer) -> None:
        self.retrieve_data_container = to_raw_response_wrapper(
            resource.retrieve_data_container
        )
