# this file is @generated
"""Postgresql create postgresql data container API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreatePostgresqlDataContainerRequestBody,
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


class AsyncPostgresqlCreatePostgresqlDataContainer(ApiBaseAsync):
    """Postgresql create postgresql data container API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncPostgresqlCreatePostgresqlDataContainerWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncPostgresqlCreatePostgresqlDataContainerWithRawResponse(self)

    async def create_postgresql_data_container(
        self,
        *,
        data_dock_id: UUID,
        managed_postgresql_user_id: UUID,
        name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataContainerOverview:
        """Create a PostgreSQL data container, and wait for its catalog to be ready.

        Deprecated: `POST /api/v1/data-docks/{data_dock_id}/catalogs` declares the
        same catalog without blocking.

        .. deprecated:: This operation is deprecated.

        :param managed_postgresql_user_id: Managed PostgreSQL user whose credentials back the catalog. Must be a read-only (`viewer`) user of a managed database of the same organization.
        :param name: Trino catalog name."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/postgresql",
                json_body=to_json_value(
                    CreatePostgresqlDataContainerRequestBody(
                        data_dock_id=data_dock_id,
                        managed_postgresql_user_id=managed_postgresql_user_id,
                        name=name,
                    ),
                    CreatePostgresqlDataContainerRequestBody,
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


class AsyncPostgresqlCreatePostgresqlDataContainerWithRawResponse:
    """The methods of :class:`AsyncPostgresqlCreatePostgresqlDataContainer`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncPostgresqlCreatePostgresqlDataContainer) -> None:
        self.create_postgresql_data_container = async_to_raw_response_wrapper(
            resource.create_postgresql_data_container
        )


class PostgresqlCreatePostgresqlDataContainer(ApiBaseSync):
    """Postgresql create postgresql data container API."""

    @property
    def with_raw_response(
        self,
    ) -> PostgresqlCreatePostgresqlDataContainerWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return PostgresqlCreatePostgresqlDataContainerWithRawResponse(self)

    def create_postgresql_data_container(
        self,
        *,
        data_dock_id: UUID,
        managed_postgresql_user_id: UUID,
        name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DataContainerOverview:
        """Create a PostgreSQL data container, and wait for its catalog to be ready.

        Deprecated: `POST /api/v1/data-docks/{data_dock_id}/catalogs` declares the
        same catalog without blocking.

        .. deprecated:: This operation is deprecated.

        :param managed_postgresql_user_id: Managed PostgreSQL user whose credentials back the catalog. Must be a read-only (`viewer`) user of a managed database of the same organization.
        :param name: Trino catalog name."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/data-containers/postgresql",
                json_body=to_json_value(
                    CreatePostgresqlDataContainerRequestBody(
                        data_dock_id=data_dock_id,
                        managed_postgresql_user_id=managed_postgresql_user_id,
                        name=name,
                    ),
                    CreatePostgresqlDataContainerRequestBody,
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


class PostgresqlCreatePostgresqlDataContainerWithRawResponse:
    """The methods of :class:`PostgresqlCreatePostgresqlDataContainer`, returning an :class:`APIResponse`."""

    def __init__(self, resource: PostgresqlCreatePostgresqlDataContainer) -> None:
        self.create_postgresql_data_container = to_raw_response_wrapper(
            resource.create_postgresql_data_container
        )
