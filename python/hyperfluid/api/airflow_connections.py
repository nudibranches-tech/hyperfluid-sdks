# this file is @generated
"""Airflow connections API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AirflowConnectionResponse,
    AirflowConnectionS3Session,
    CreateAirflowConnectionRequest,
    PatchAirflowConnectionRequest,
    PermissionLevel,
    PermissionLevelLiteral,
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


class AsyncAirflowConnections(ApiBaseAsync):
    """Airflow connections API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAirflowConnectionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAirflowConnectionsWithRawResponse(self)

    async def list_organization_airflow_connections(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AirflowConnectionResponse]:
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

    async def create_organization_airflow_connection(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        conn_id: str,
        bucket_ref: str | None | Unset = UNSET,
        catalog: str | None | Unset = UNSET,
        managed_postgresql_ref: str | None | Unset = UNSET,
        permission_level: PermissionLevel
        | PermissionLevelLiteral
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
        :param catalog: The Trino catalog every session on the connection opens against. REQUIRED with `trino_ref`, and refused with either other target.  The session **default** for unqualified table names, and not a scope: OPA decides every statement against the catalog of the table being touched, so a DAG that writes `other_catalog.schema.table` in full reaches it, bounded by the grants the environment's service account already holds. Two connections on one dock naming different catalogs therefore carry identical authority — this field is ergonomics, not isolation.  Required rather than defaulted because `TrinoHook` falls back to `catalog="hive"`, which exists on no Hyperfluid dock: a row without one aims every query at something that is not there. The platform cannot pick for the user either — a dock carries as many catalogs as the harbor has data containers.  The charset is the CRD's own (`^[A-Za-z0-9_-]{1,63}$`) because the value leaves as the `X-Trino-Catalog` header, and it is answered here with a `400` rather than deferred to the Kubernetes API server: a `catalog` the CEL rule refuses — `hive.default`, say, which is what a caller reaching for `catalog.schema` writes first — comes back as a field error naming the rule instead of an opaque failure.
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
                        permission_level=t.cast(
                            "PermissionLevel | None | Unset", permission_level
                        ),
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

    async def retrieve_organization_airflow_connection(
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

    async def delete_organization_airflow_connection(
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

    async def update_organization_airflow_connection(
        self,
        organization_id: UUID,
        instance_id: UUID,
        connection_name: str,
        *,
        bucket_ref: str | None | Unset = UNSET,
        catalog: str | None | Unset = UNSET,
        managed_postgresql_ref: str | None | Unset = UNSET,
        permission_level: PermissionLevel
        | PermissionLevelLiteral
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

        :param catalog: Travels with `trino_ref`, never alone: a target edit replaces the whole payload (see the `PATCH` handler), so changing the catalog of a Trino connection names its dock again in the same request. The console form reads both back from the projection, so it always has them to send.  Same charset as the create body's, and checked for the same reason.
        :param takeover_challenge: A collision challenge copied from the current safe projection. The controller consumes it once after its own final observation."""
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
                        permission_level=t.cast(
                            "PermissionLevel | None | Unset", permission_level
                        ),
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

    async def create_s3_session(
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
        """The environment identity asking is not the identity the session is minted
        for, and that separation is the whole design.

        A task pod authenticates as the environment's data-plane service account —
        the one ADR-0020 §3 makes every DAG act as, whose credentials already sit in
        the reserved `hyperfluid_default` row. That proves *which environment* is
        asking. What it gets is a session for the **connection's own** scoped
        identity, so the access level stays a property of the declaration (D2) and
        two connections on one environment still differ.

        Three checks, none of them redundant:

        1. the caller is a service account, and it is *this* environment's
           (`Airflow.status.dataPlaneIdentity`, published by the operator so the
           derivation lives in one binary);
        2. the declaration is bound to this environment — `scoped_connection`
           compares the CR's `airflowRef.uid`, so a same-named replacement does not
           inherit it;
        3. the principal the declaration names is a platform identity owned by that
           very declaration. Without this, a forged `status.objectStorePrincipal`
           would be a request to mint a session for any subject at all; with it, a
           forged value names an account whose managed owner is not this connection
           and the mint never happens."""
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


class AsyncAirflowConnectionsWithRawResponse:
    """The methods of :class:`AsyncAirflowConnections`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAirflowConnections) -> None:
        self.list_organization_airflow_connections = async_to_raw_response_wrapper(
            resource.list_organization_airflow_connections
        )
        self.create_organization_airflow_connection = async_to_raw_response_wrapper(
            resource.create_organization_airflow_connection
        )
        self.retrieve_organization_airflow_connection = async_to_raw_response_wrapper(
            resource.retrieve_organization_airflow_connection
        )
        self.delete_organization_airflow_connection = async_to_raw_response_wrapper(
            resource.delete_organization_airflow_connection
        )
        self.update_organization_airflow_connection = async_to_raw_response_wrapper(
            resource.update_organization_airflow_connection
        )
        self.create_s3_session = async_to_raw_response_wrapper(
            resource.create_s3_session
        )


class AirflowConnections(ApiBaseSync):
    """Airflow connections API."""

    @property
    def with_raw_response(self) -> AirflowConnectionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AirflowConnectionsWithRawResponse(self)

    def list_organization_airflow_connections(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AirflowConnectionResponse]:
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

    def create_organization_airflow_connection(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        conn_id: str,
        bucket_ref: str | None | Unset = UNSET,
        catalog: str | None | Unset = UNSET,
        managed_postgresql_ref: str | None | Unset = UNSET,
        permission_level: PermissionLevel
        | PermissionLevelLiteral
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
        :param catalog: The Trino catalog every session on the connection opens against. REQUIRED with `trino_ref`, and refused with either other target.  The session **default** for unqualified table names, and not a scope: OPA decides every statement against the catalog of the table being touched, so a DAG that writes `other_catalog.schema.table` in full reaches it, bounded by the grants the environment's service account already holds. Two connections on one dock naming different catalogs therefore carry identical authority — this field is ergonomics, not isolation.  Required rather than defaulted because `TrinoHook` falls back to `catalog="hive"`, which exists on no Hyperfluid dock: a row without one aims every query at something that is not there. The platform cannot pick for the user either — a dock carries as many catalogs as the harbor has data containers.  The charset is the CRD's own (`^[A-Za-z0-9_-]{1,63}$`) because the value leaves as the `X-Trino-Catalog` header, and it is answered here with a `400` rather than deferred to the Kubernetes API server: a `catalog` the CEL rule refuses — `hive.default`, say, which is what a caller reaching for `catalog.schema` writes first — comes back as a field error naming the rule instead of an opaque failure.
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
                        permission_level=t.cast(
                            "PermissionLevel | None | Unset", permission_level
                        ),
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

    def retrieve_organization_airflow_connection(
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

    def delete_organization_airflow_connection(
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

    def update_organization_airflow_connection(
        self,
        organization_id: UUID,
        instance_id: UUID,
        connection_name: str,
        *,
        bucket_ref: str | None | Unset = UNSET,
        catalog: str | None | Unset = UNSET,
        managed_postgresql_ref: str | None | Unset = UNSET,
        permission_level: PermissionLevel
        | PermissionLevelLiteral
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

        :param catalog: Travels with `trino_ref`, never alone: a target edit replaces the whole payload (see the `PATCH` handler), so changing the catalog of a Trino connection names its dock again in the same request. The console form reads both back from the projection, so it always has them to send.  Same charset as the create body's, and checked for the same reason.
        :param takeover_challenge: A collision challenge copied from the current safe projection. The controller consumes it once after its own final observation."""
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
                        permission_level=t.cast(
                            "PermissionLevel | None | Unset", permission_level
                        ),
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

    def create_s3_session(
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
        """The environment identity asking is not the identity the session is minted
        for, and that separation is the whole design.

        A task pod authenticates as the environment's data-plane service account —
        the one ADR-0020 §3 makes every DAG act as, whose credentials already sit in
        the reserved `hyperfluid_default` row. That proves *which environment* is
        asking. What it gets is a session for the **connection's own** scoped
        identity, so the access level stays a property of the declaration (D2) and
        two connections on one environment still differ.

        Three checks, none of them redundant:

        1. the caller is a service account, and it is *this* environment's
           (`Airflow.status.dataPlaneIdentity`, published by the operator so the
           derivation lives in one binary);
        2. the declaration is bound to this environment — `scoped_connection`
           compares the CR's `airflowRef.uid`, so a same-named replacement does not
           inherit it;
        3. the principal the declaration names is a platform identity owned by that
           very declaration. Without this, a forged `status.objectStorePrincipal`
           would be a request to mint a session for any subject at all; with it, a
           forged value names an account whose managed owner is not this connection
           and the mint never happens."""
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


class AirflowConnectionsWithRawResponse:
    """The methods of :class:`AirflowConnections`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AirflowConnections) -> None:
        self.list_organization_airflow_connections = to_raw_response_wrapper(
            resource.list_organization_airflow_connections
        )
        self.create_organization_airflow_connection = to_raw_response_wrapper(
            resource.create_organization_airflow_connection
        )
        self.retrieve_organization_airflow_connection = to_raw_response_wrapper(
            resource.retrieve_organization_airflow_connection
        )
        self.delete_organization_airflow_connection = to_raw_response_wrapper(
            resource.delete_organization_airflow_connection
        )
        self.update_organization_airflow_connection = to_raw_response_wrapper(
            resource.update_organization_airflow_connection
        )
        self.create_s3_session = to_raw_response_wrapper(resource.create_s3_session)
