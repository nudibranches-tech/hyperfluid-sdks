# this file is @generated
"""Super data access handlers API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    EffectiveDataAccessResponse,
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


class AsyncSuperDataAccessHandlers(ApiBaseAsync):
    """Super data access handlers API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncSuperDataAccessHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncSuperDataAccessHandlersWithRawResponse(self)

    async def retrieve_org_data_dock_data_access_effective(
        self,
        organization_id: UUID,
        data_dock_id: UUID,
        *,
        catalog: str,
        schema: str,
        table: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EffectiveDataAccessResponse:
        """What the caller may do on a table, and why not where they may not.

        :param catalog: Trino catalog name.
        :param schema: Schema name inside the catalog.
        :param table: Table name inside the schema."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/data-docks/{data_dock_id}/data-access/effective",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "catalog": catalog,
                        "schema": schema,
                        "table": table,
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
        return decode_response(response, EffectiveDataAccessResponse)


class AsyncSuperDataAccessHandlersWithRawResponse:
    """The methods of :class:`AsyncSuperDataAccessHandlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncSuperDataAccessHandlers) -> None:
        self.retrieve_org_data_dock_data_access_effective = (
            async_to_raw_response_wrapper(
                resource.retrieve_org_data_dock_data_access_effective
            )
        )


class SuperDataAccessHandlers(ApiBaseSync):
    """Super data access handlers API."""

    @property
    def with_raw_response(self) -> SuperDataAccessHandlersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return SuperDataAccessHandlersWithRawResponse(self)

    def retrieve_org_data_dock_data_access_effective(
        self,
        organization_id: UUID,
        data_dock_id: UUID,
        *,
        catalog: str,
        schema: str,
        table: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EffectiveDataAccessResponse:
        """What the caller may do on a table, and why not where they may not.

        :param catalog: Trino catalog name.
        :param schema: Schema name inside the catalog.
        :param table: Table name inside the schema."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/orgs/{organization_id}/data-docks/{data_dock_id}/data-access/effective",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "data_dock_id": encode_path_param(
                        "data_dock_id", data_dock_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "catalog": catalog,
                        "schema": schema,
                        "table": table,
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
        return decode_response(response, EffectiveDataAccessResponse)


class SuperDataAccessHandlersWithRawResponse:
    """The methods of :class:`SuperDataAccessHandlers`, returning an :class:`APIResponse`."""

    def __init__(self, resource: SuperDataAccessHandlers) -> None:
        self.retrieve_org_data_dock_data_access_effective = to_raw_response_wrapper(
            resource.retrieve_org_data_dock_data_access_effective
        )
