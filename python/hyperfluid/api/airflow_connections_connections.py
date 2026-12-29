# this file is @generated
"""Airflow connections connections API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AirflowConnectionPermissionLevel,
    AirflowConnectionPermissionLevelLiteral,
    AirflowConnectionResponse,
    AirflowConnectionS3Session,
    CreateAirflowConnectionRequest,
    PatchAirflowConnectionRequest,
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


class AsyncAirflowConnectionsConnections(ApiBaseAsync):
    """Airflow connections connections API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAirflowConnectionsConnectionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAirflowConnectionsConnectionsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AirflowConnectionResponse]:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections",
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
        return decode_response(response, list[AirflowConnectionResponse])

    async def create(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        conn_id: str,
        bucket_ref: str | None | Unset = UNSET,
        catalog: str | None | Unset = UNSET,
        managed_postgresql_ref: str | None | Unset = UNSET,
        permission_level: AirflowConnectionPermissionLevel
        | AirflowConnectionPermissionLevelLiteral
        | None
        | Unset = UNSET,
        trino_ref: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AirflowConnectionResponse:
        """`POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections`.

        :param bucket_ref: Name of the `HFBucket` to connect to, for a bucket connection.
        :param catalog: The Trino catalog every session on the connection opens against. REQUIRED with `trino_ref`, and refused with either other target.
        :param managed_postgresql_ref: Name of the `ManagedPostgreSQL` to connect to, for a Postgres connection. Exactly one of this, `bucket_ref` and `trino_ref` is given, and which one it is decides the connection's type.
        :param trino_ref: Name of the Trino `DataDock` to connect to, for a Trino connection. Requires `catalog` beside it."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateAirflowConnectionRequest(
                        bucket_ref=bucket_ref,
                        catalog=catalog,
                        conn_id=conn_id,
                        managed_postgresql_ref=managed_postgresql_ref,
                        permission_level=permission_level,
                        trino_ref=trino_ref,
                    ),
                    CreateAirflowConnectionRequest,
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
        return decode_response(response, AirflowConnectionResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        instance_id: UUID,
        connection_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AirflowConnectionResponse:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "connection_name": connection_name,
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
        return decode_response(response, AirflowConnectionResponse)

    async def delete(
        self,
        organization_id: UUID,
        instance_id: UUID,
        connection_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "connection_name": connection_name,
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

    async def update(
        self,
        organization_id: UUID,
        instance_id: UUID,
        connection_name: str,
        *,
        bucket_ref: str | None | Unset = UNSET,
        catalog: str | None | Unset = UNSET,
        managed_postgresql_ref: str | None | Unset = UNSET,
        permission_level: AirflowConnectionPermissionLevel
        | AirflowConnectionPermissionLevelLiteral
        | None
        | Unset = UNSET,
        takeover_challenge: UUID | None | Unset = UNSET,
        trino_ref: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}`.

        :param catalog: Travels with `trino_ref`, never alone: an edit replaces the whole target, so changing the catalog of a Trino connection names its dock again in the same request.
        :param takeover_challenge: A collision challenge copied from the current safe projection, usable once."""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "connection_name": connection_name,
                },
                json_body=to_json_value(
                    PatchAirflowConnectionRequest(
                        bucket_ref=bucket_ref,
                        catalog=catalog,
                        managed_postgresql_ref=managed_postgresql_ref,
                        permission_level=permission_level,
                        takeover_challenge=takeover_challenge,
                        trino_ref=trino_ref,
                    ),
                    PatchAirflowConnectionRequest,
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

    async def create_airflow_s3_session(
        self,
        organization_id: UUID,
        instance_id: UUID,
        connection_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AirflowConnectionS3Session:
        """Mint a short-lived S3 session scoped to one Airflow connection. Called by the
        environment's own service account.

        The environment identity asking is not the identity the session is minted
        for, and that separation is the whole design."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}/s3-session",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "connection_name": connection_name,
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
        return decode_response(response, AirflowConnectionS3Session)


class AsyncAirflowConnectionsConnectionsWithRawResponse:
    """The methods of :class:`AsyncAirflowConnectionsConnections`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAirflowConnectionsConnections) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.create_airflow_s3_session = async_to_raw_response_wrapper(
            resource.create_airflow_s3_session
        )


class AirflowConnectionsConnections(ApiBaseSync):
    """Airflow connections connections API."""

    @property
    def with_raw_response(self) -> AirflowConnectionsConnectionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AirflowConnectionsConnectionsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AirflowConnectionResponse]:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections",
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
        return decode_response(response, list[AirflowConnectionResponse])

    def create(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        conn_id: str,
        bucket_ref: str | None | Unset = UNSET,
        catalog: str | None | Unset = UNSET,
        managed_postgresql_ref: str | None | Unset = UNSET,
        permission_level: AirflowConnectionPermissionLevel
        | AirflowConnectionPermissionLevelLiteral
        | None
        | Unset = UNSET,
        trino_ref: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AirflowConnectionResponse:
        """`POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections`.

        :param bucket_ref: Name of the `HFBucket` to connect to, for a bucket connection.
        :param catalog: The Trino catalog every session on the connection opens against. REQUIRED with `trino_ref`, and refused with either other target.
        :param managed_postgresql_ref: Name of the `ManagedPostgreSQL` to connect to, for a Postgres connection. Exactly one of this, `bucket_ref` and `trino_ref` is given, and which one it is decides the connection's type.
        :param trino_ref: Name of the Trino `DataDock` to connect to, for a Trino connection. Requires `catalog` beside it."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateAirflowConnectionRequest(
                        bucket_ref=bucket_ref,
                        catalog=catalog,
                        conn_id=conn_id,
                        managed_postgresql_ref=managed_postgresql_ref,
                        permission_level=permission_level,
                        trino_ref=trino_ref,
                    ),
                    CreateAirflowConnectionRequest,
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
        return decode_response(response, AirflowConnectionResponse)

    def retrieve(
        self,
        organization_id: UUID,
        instance_id: UUID,
        connection_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AirflowConnectionResponse:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "connection_name": connection_name,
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
        return decode_response(response, AirflowConnectionResponse)

    def delete(
        self,
        organization_id: UUID,
        instance_id: UUID,
        connection_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "connection_name": connection_name,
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

    def update(
        self,
        organization_id: UUID,
        instance_id: UUID,
        connection_name: str,
        *,
        bucket_ref: str | None | Unset = UNSET,
        catalog: str | None | Unset = UNSET,
        managed_postgresql_ref: str | None | Unset = UNSET,
        permission_level: AirflowConnectionPermissionLevel
        | AirflowConnectionPermissionLevelLiteral
        | None
        | Unset = UNSET,
        takeover_challenge: UUID | None | Unset = UNSET,
        trino_ref: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}`.

        :param catalog: Travels with `trino_ref`, never alone: an edit replaces the whole target, so changing the catalog of a Trino connection names its dock again in the same request.
        :param takeover_challenge: A collision challenge copied from the current safe projection, usable once."""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "connection_name": connection_name,
                },
                json_body=to_json_value(
                    PatchAirflowConnectionRequest(
                        bucket_ref=bucket_ref,
                        catalog=catalog,
                        managed_postgresql_ref=managed_postgresql_ref,
                        permission_level=permission_level,
                        takeover_challenge=takeover_challenge,
                        trino_ref=trino_ref,
                    ),
                    PatchAirflowConnectionRequest,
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

    def create_airflow_s3_session(
        self,
        organization_id: UUID,
        instance_id: UUID,
        connection_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AirflowConnectionS3Session:
        """Mint a short-lived S3 session scoped to one Airflow connection. Called by the
        environment's own service account.

        The environment identity asking is not the identity the session is minted
        for, and that separation is the whole design."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/connections/{connection_name}/s3-session",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "connection_name": connection_name,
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
        return decode_response(response, AirflowConnectionS3Session)


class AirflowConnectionsConnectionsWithRawResponse:
    """The methods of :class:`AirflowConnectionsConnections`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AirflowConnectionsConnections) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.create_airflow_s3_session = to_raw_response_wrapper(
            resource.create_airflow_s3_session
        )
