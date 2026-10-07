# this file is @generated
"""Postgresql get postgresql data container API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    PostgresqlConnectorDetail,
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


class AsyncPostgresqlGetPostgresqlDataContainer(ApiBaseAsync):
    """Postgresql get postgresql data container API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncPostgresqlGetPostgresqlDataContainerWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncPostgresqlGetPostgresqlDataContainerWithRawResponse(self)

    async def retrieve_data_container_postgresql(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PostgresqlConnectorDetail:
        """`GET /api/v1/data-containers/postgresql/{data_container_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/postgresql/{data_container_id}",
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
        return decode_response(response, PostgresqlConnectorDetail)


class AsyncPostgresqlGetPostgresqlDataContainerWithRawResponse:
    """The methods of :class:`AsyncPostgresqlGetPostgresqlDataContainer`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncPostgresqlGetPostgresqlDataContainer) -> None:
        self.retrieve_data_container_postgresql = async_to_raw_response_wrapper(
            resource.retrieve_data_container_postgresql
        )


class PostgresqlGetPostgresqlDataContainer(ApiBaseSync):
    """Postgresql get postgresql data container API."""

    @property
    def with_raw_response(self) -> PostgresqlGetPostgresqlDataContainerWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return PostgresqlGetPostgresqlDataContainerWithRawResponse(self)

    def retrieve_data_container_postgresql(
        self,
        data_container_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PostgresqlConnectorDetail:
        """`GET /api/v1/data-containers/postgresql/{data_container_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/data-containers/postgresql/{data_container_id}",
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
        return decode_response(response, PostgresqlConnectorDetail)


class PostgresqlGetPostgresqlDataContainerWithRawResponse:
    """The methods of :class:`PostgresqlGetPostgresqlDataContainer`, returning an :class:`APIResponse`."""

    def __init__(self, resource: PostgresqlGetPostgresqlDataContainer) -> None:
        self.retrieve_data_container_postgresql = to_raw_response_wrapper(
            resource.retrieve_data_container_postgresql
        )
