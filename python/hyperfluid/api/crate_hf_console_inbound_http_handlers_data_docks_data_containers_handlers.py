# this file is @generated
"""Crate hf console inbound http handlers data docks data containers handlers API."""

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
    serialize_query_params,
)


class AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers(
    ApiBaseAsync
):
    """Crate hf console inbound http handlers data docks data containers handlers API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse(
            self
        )

    async def list_data_dock_data_containers(
        self,
        data_dock_id: UUID,
        *,
        name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[DataContainerOverview]:
        """`GET /api/v1/data-docks/{data_dock_id}/data-containers`.

        :param name: Filter by exact data container name (names are unique within a data dock)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/data-containers",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "name": name,
                    },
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
        return decode_response(response, list[DataContainerOverview])


class AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse:
    """The methods of :class:`AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers`, returning an :class:`APIResponse`."""

    def __init__(
        self,
        resource: AsyncCrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers,
    ) -> None:
        self.list_data_dock_data_containers = async_to_raw_response_wrapper(
            resource.list_data_dock_data_containers
        )


class CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers(ApiBaseSync):
    """Crate hf console inbound http handlers data docks data containers handlers API."""

    @property
    def with_raw_response(
        self,
    ) -> (
        CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse
    ):
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse(
            self
        )

    def list_data_dock_data_containers(
        self,
        data_dock_id: UUID,
        *,
        name: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[DataContainerOverview]:
        """`GET /api/v1/data-docks/{data_dock_id}/data-containers`.

        :param name: Filter by exact data container name (names are unique within a data dock)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-docks/{data_dock_id}/data-containers",
                path_params={
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "name": name,
                    },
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
        return decode_response(response, list[DataContainerOverview])


class CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlersWithRawResponse:
    """The methods of :class:`CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers`, returning an :class:`APIResponse`."""

    def __init__(
        self, resource: CrateHfConsoleInboundHttpHandlersDataDocksDataContainersHandlers
    ) -> None:
        self.list_data_dock_data_containers = to_raw_response_wrapper(
            resource.list_data_dock_data_containers
        )
