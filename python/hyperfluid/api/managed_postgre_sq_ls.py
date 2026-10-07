# this file is @generated
"""Managed postgre sq ls API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BackupPolicy,
    BackupPolicyLiteral,
    ConfigurationModel,
    ConfigurationModelLiteral,
    CreateManagedPostgresqlCrdRequestBody,
    Engine,
    EngineLiteral,
    ManagedPostgresqlCrdSpecResponse,
    ManagedPostgresqlResponse,
    NodeTier,
    NodeTierLiteral,
    PatchManagedPostgresqlCrdRequestBody,
    PitrRequest,
    RestoreFromBackup,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncEventStream,
    EventStream,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)


class AsyncManagedPostgreSqLs(ApiBaseAsync):
    """Managed postgre sq ls API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncManagedPostgreSqLsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncManagedPostgreSqLsWithRawResponse(self)

    async def list_organization_harbor_managed_postgresqls(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ManagedPostgresqlResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[ManagedPostgresqlResponse])

    async def create_managed_postgresql_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        database_name: str,
        name: str,
        backup_policy: BackupPolicy | BackupPolicyLiteral | None = None,
        backup_target_id: UUID | None | Unset = UNSET,
        configuration: ConfigurationModel | ConfigurationModelLiteral | None = None,
        description: str | None | Unset = UNSET,
        engine: Engine | EngineLiteral | None = None,
        expose_to_internet: bool | None = None,
        node_tier: NodeTier | NodeTierLiteral | None = None,
        pitr: PitrRequest | None | Unset = UNSET,
        restore: RestoreFromBackup | None | Unset = UNSET,
        storage_capacity: int | None = None,
        tags: list[str] | None = None,
        version: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd`.

        :param backup_target_id: BackupTarget to use for on-demand and scheduled backups. Required when `backup_policy` is `automated`. Optional for `manual`, where it enables on-demand backups (target only, no schedule).
        :param database_name: Name of the application database to create inside the PostgreSQL cluster. Must be a valid PostgreSQL identifier: lowercase letters, digits, and underscores only; must start with a letter or underscore.
        :param description: Optional description for this database instance
        :param expose_to_internet: When true, the operator creates an external NodePort Service and publishes the endpoint. Defaults to false — clusters are private (in-cluster only) unless explicitly opted in.
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param storage_capacity: Storage capacity in GB (1-30)
        :param tags: User-defined tags
        :param version: PostgreSQL major version (e.g. "17")"""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateManagedPostgresqlCrdRequestBody(
                        backup_policy=t.cast("BackupPolicy | None", backup_policy),
                        backup_target_id=backup_target_id,
                        configuration=t.cast(
                            "ConfigurationModel | None", configuration
                        ),
                        database_name=database_name,
                        description=description,
                        engine=t.cast("Engine | None", engine),
                        expose_to_internet=expose_to_internet,
                        name=name,
                        node_tier=t.cast("NodeTier | None", node_tier),
                        pitr=pitr,
                        restore=restore,
                        storage_capacity=storage_capacity,
                        tags=tags,
                        version=version,
                    ),
                    CreateManagedPostgresqlCrdRequestBody,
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
        return decode_response(response, ManagedPostgresqlResponse)

    async def retrieve_organization_managed_postgresql(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}",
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
        return decode_response(response, ManagedPostgresqlResponse)

    async def retrieve_organization_managed_postgresql_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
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
        return decode_response(response, ManagedPostgresqlCrdSpecResponse)

    async def delete_organization_managed_postgresql_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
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

    async def update_organization_managed_postgresql_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        backup_policy: BackupPolicy | BackupPolicyLiteral | None | Unset = UNSET,
        backup_target_id: UUID | None | Unset = UNSET,
        configuration: ConfigurationModel
        | ConfigurationModelLiteral
        | None
        | Unset = UNSET,
        description: str | None | Unset = UNSET,
        expose_to_internet: bool | None | Unset = UNSET,
        node_tier: NodeTier | NodeTierLiteral | None | Unset = UNSET,
        pitr: PitrRequest | None | Unset = UNSET,
        storage_capacity: int | None | Unset = UNSET,
        tags: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`.

        :param backup_target_id: Attach or change the backup target (by id). Enables on-demand backups on a previously target-less database. `None` leaves the current target unchanged.
        :param description: Optional description (DB-only, not stored in CRD)
        :param expose_to_internet: When false, no external NodePort Service is created and no public endpoint is published. Flippable after creation.
        :param storage_capacity: Storage capacity in GB (1-30)
        :param tags: User-defined tags (DB-only, not stored in CRD)"""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchManagedPostgresqlCrdRequestBody(
                        backup_policy=t.cast(
                            "BackupPolicy | None | Unset", backup_policy
                        ),
                        backup_target_id=backup_target_id,
                        configuration=t.cast(
                            "ConfigurationModel | None | Unset", configuration
                        ),
                        description=description,
                        expose_to_internet=expose_to_internet,
                        node_tier=t.cast("NodeTier | None | Unset", node_tier),
                        pitr=pitr,
                        storage_capacity=storage_capacity,
                        tags=tags,
                    ),
                    PatchManagedPostgresqlCrdRequestBody,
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

    async def list_organization_managed_postgresql_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        tail_lines: int | None = None,
        follow: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncEventStream:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs`.

        :param tail_lines: Number of recent log lines to include before streaming live output. Defaults to 100.
        :param follow: Keep streaming after the initial tail. Defaults to true (frontend) — pass false to get a finite response."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                        "follow": follow,
                    },
                ),
                stream=True,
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
        return AsyncEventStream(response)


class AsyncManagedPostgreSqLsWithRawResponse:
    """The methods of :class:`AsyncManagedPostgreSqLs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncManagedPostgreSqLs) -> None:
        self.list_organization_harbor_managed_postgresqls = (
            async_to_raw_response_wrapper(
                resource.list_organization_harbor_managed_postgresqls
            )
        )
        self.create_managed_postgresql_crd = async_to_raw_response_wrapper(
            resource.create_managed_postgresql_crd
        )
        self.retrieve_organization_managed_postgresql = async_to_raw_response_wrapper(
            resource.retrieve_organization_managed_postgresql
        )
        self.retrieve_organization_managed_postgresql_crd = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_managed_postgresql_crd
            )
        )
        self.delete_organization_managed_postgresql_crd = async_to_raw_response_wrapper(
            resource.delete_organization_managed_postgresql_crd
        )
        self.update_organization_managed_postgresql_crd = async_to_raw_response_wrapper(
            resource.update_organization_managed_postgresql_crd
        )
        self.list_organization_managed_postgresql_logs = async_to_raw_response_wrapper(
            resource.list_organization_managed_postgresql_logs
        )


class ManagedPostgreSqLs(ApiBaseSync):
    """Managed postgre sq ls API."""

    @property
    def with_raw_response(self) -> ManagedPostgreSqLsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ManagedPostgreSqLsWithRawResponse(self)

    def list_organization_harbor_managed_postgresqls(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ManagedPostgresqlResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[ManagedPostgresqlResponse])

    def create_managed_postgresql_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        database_name: str,
        name: str,
        backup_policy: BackupPolicy | BackupPolicyLiteral | None = None,
        backup_target_id: UUID | None | Unset = UNSET,
        configuration: ConfigurationModel | ConfigurationModelLiteral | None = None,
        description: str | None | Unset = UNSET,
        engine: Engine | EngineLiteral | None = None,
        expose_to_internet: bool | None = None,
        node_tier: NodeTier | NodeTierLiteral | None = None,
        pitr: PitrRequest | None | Unset = UNSET,
        restore: RestoreFromBackup | None | Unset = UNSET,
        storage_capacity: int | None = None,
        tags: list[str] | None = None,
        version: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd`.

        :param backup_target_id: BackupTarget to use for on-demand and scheduled backups. Required when `backup_policy` is `automated`. Optional for `manual`, where it enables on-demand backups (target only, no schedule).
        :param database_name: Name of the application database to create inside the PostgreSQL cluster. Must be a valid PostgreSQL identifier: lowercase letters, digits, and underscores only; must start with a letter or underscore.
        :param description: Optional description for this database instance
        :param expose_to_internet: When true, the operator creates an external NodePort Service and publishes the endpoint. Defaults to false — clusters are private (in-cluster only) unless explicitly opted in.
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param storage_capacity: Storage capacity in GB (1-30)
        :param tags: User-defined tags
        :param version: PostgreSQL major version (e.g. "17")"""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/managed-postgresqls/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateManagedPostgresqlCrdRequestBody(
                        backup_policy=t.cast("BackupPolicy | None", backup_policy),
                        backup_target_id=backup_target_id,
                        configuration=t.cast(
                            "ConfigurationModel | None", configuration
                        ),
                        database_name=database_name,
                        description=description,
                        engine=t.cast("Engine | None", engine),
                        expose_to_internet=expose_to_internet,
                        name=name,
                        node_tier=t.cast("NodeTier | None", node_tier),
                        pitr=pitr,
                        restore=restore,
                        storage_capacity=storage_capacity,
                        tags=tags,
                        version=version,
                    ),
                    CreateManagedPostgresqlCrdRequestBody,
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
        return decode_response(response, ManagedPostgresqlResponse)

    def retrieve_organization_managed_postgresql(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}",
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
        return decode_response(response, ManagedPostgresqlResponse)

    def retrieve_organization_managed_postgresql_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ManagedPostgresqlCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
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
        return decode_response(response, ManagedPostgresqlCrdSpecResponse)

    def delete_organization_managed_postgresql_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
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

    def update_organization_managed_postgresql_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        backup_policy: BackupPolicy | BackupPolicyLiteral | None | Unset = UNSET,
        backup_target_id: UUID | None | Unset = UNSET,
        configuration: ConfigurationModel
        | ConfigurationModelLiteral
        | None
        | Unset = UNSET,
        description: str | None | Unset = UNSET,
        expose_to_internet: bool | None | Unset = UNSET,
        node_tier: NodeTier | NodeTierLiteral | None | Unset = UNSET,
        pitr: PitrRequest | None | Unset = UNSET,
        storage_capacity: int | None | Unset = UNSET,
        tags: list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd`.

        :param backup_target_id: Attach or change the backup target (by id). Enables on-demand backups on a previously target-less database. `None` leaves the current target unchanged.
        :param description: Optional description (DB-only, not stored in CRD)
        :param expose_to_internet: When false, no external NodePort Service is created and no public endpoint is published. Flippable after creation.
        :param storage_capacity: Storage capacity in GB (1-30)
        :param tags: User-defined tags (DB-only, not stored in CRD)"""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchManagedPostgresqlCrdRequestBody(
                        backup_policy=t.cast(
                            "BackupPolicy | None | Unset", backup_policy
                        ),
                        backup_target_id=backup_target_id,
                        configuration=t.cast(
                            "ConfigurationModel | None | Unset", configuration
                        ),
                        description=description,
                        expose_to_internet=expose_to_internet,
                        node_tier=t.cast("NodeTier | None | Unset", node_tier),
                        pitr=pitr,
                        storage_capacity=storage_capacity,
                        tags=tags,
                    ),
                    PatchManagedPostgresqlCrdRequestBody,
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

    def list_organization_managed_postgresql_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        tail_lines: int | None = None,
        follow: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EventStream:
        """`GET /api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs`.

        :param tail_lines: Number of recent log lines to include before streaming live output. Defaults to 100.
        :param follow: Keep streaming after the initial tail. Defaults to true (frontend) — pass false to get a finite response."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/managed-postgresqls/{instance_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                        "follow": follow,
                    },
                ),
                stream=True,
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
        return EventStream(response)


class ManagedPostgreSqLsWithRawResponse:
    """The methods of :class:`ManagedPostgreSqLs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ManagedPostgreSqLs) -> None:
        self.list_organization_harbor_managed_postgresqls = to_raw_response_wrapper(
            resource.list_organization_harbor_managed_postgresqls
        )
        self.create_managed_postgresql_crd = to_raw_response_wrapper(
            resource.create_managed_postgresql_crd
        )
        self.retrieve_organization_managed_postgresql = to_raw_response_wrapper(
            resource.retrieve_organization_managed_postgresql
        )
        self.retrieve_organization_managed_postgresql_crd = to_raw_response_wrapper(
            resource.retrieve_organization_managed_postgresql_crd
        )
        self.delete_organization_managed_postgresql_crd = to_raw_response_wrapper(
            resource.delete_organization_managed_postgresql_crd
        )
        self.update_organization_managed_postgresql_crd = to_raw_response_wrapper(
            resource.update_organization_managed_postgresql_crd
        )
        self.list_organization_managed_postgresql_logs = to_raw_response_wrapper(
            resource.list_organization_managed_postgresql_logs
        )
