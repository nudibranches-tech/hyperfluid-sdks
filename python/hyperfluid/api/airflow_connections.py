# this file is @generated
"""Airflow connections API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ForeignAirflowConnectionsResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .airflow_connections_connections import (
    AirflowConnectionsConnections,
    AirflowConnectionsConnectionsWithRawResponse,
    AsyncAirflowConnectionsConnections,
    AsyncAirflowConnectionsConnectionsWithRawResponse,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)


class AsyncAirflowConnections(ApiBaseAsync):
    """Airflow connections API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAirflowConnectionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAirflowConnectionsWithRawResponse(self)

    @functools.cached_property
    def connections(self) -> AsyncAirflowConnectionsConnections:
        """The connections API."""
        return AsyncAirflowConnectionsConnections(self._cfg, self._httpx_client)

    async def list_organization_airflow_foreign_connections(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ForeignAirflowConnectionsResponse:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, ForeignAirflowConnectionsResponse)


class AsyncAirflowConnectionsWithRawResponse:
    """The methods of :class:`AsyncAirflowConnections`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAirflowConnections) -> None:
        self._resource = resource
        self.list_organization_airflow_foreign_connections = (
            async_to_raw_response_wrapper(
                resource.list_organization_airflow_foreign_connections
            )
        )

    @property
    def connections(self) -> AsyncAirflowConnectionsConnectionsWithRawResponse:
        """The connections API."""
        return AsyncAirflowConnectionsConnectionsWithRawResponse(
            self._resource.connections
        )


class AirflowConnections(ApiBaseSync):
    """Airflow connections API."""

    @property
    def with_raw_response(self) -> AirflowConnectionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AirflowConnectionsWithRawResponse(self)

    @functools.cached_property
    def connections(self) -> AirflowConnectionsConnections:
        """The connections API."""
        return AirflowConnectionsConnections(self._cfg, self._httpx_client)

    def list_organization_airflow_foreign_connections(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ForeignAirflowConnectionsResponse:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/foreign-connections",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, ForeignAirflowConnectionsResponse)


class AirflowConnectionsWithRawResponse:
    """The methods of :class:`AirflowConnections`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AirflowConnections) -> None:
        self._resource = resource
        self.list_organization_airflow_foreign_connections = to_raw_response_wrapper(
            resource.list_organization_airflow_foreign_connections
        )

    @property
    def connections(self) -> AirflowConnectionsConnectionsWithRawResponse:
        """The connections API."""
        return AirflowConnectionsConnectionsWithRawResponse(self._resource.connections)
