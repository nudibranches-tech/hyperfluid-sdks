# this file is @generated
"""Harbors API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DataDockExternalResponseData,
    EnableSqlEngineRequest,
    EnableSqlEngineResponse,
    EnvironmentDirectoryEntry,
    EnvironmentGovernance,
    EnvironmentLabel,
    EnvironmentLabelLiteral,
    Harbor,
    HarborNetworkIsolationResponse,
    NetworkIsolationView,
    NetworkIsolationViewLiteral,
    SetHarborNetworkIsolationRequest,
)
from ..serialization import UNSET, Unset, to_json_value, with_nulls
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
from .harbors_crd import (
    AsyncHarborsCrd,
    AsyncHarborsCrdWithRawResponse,
    HarborsCrd,
    HarborsCrdWithRawResponse,
)

if t.TYPE_CHECKING:
    pass


class AsyncHarbors(ApiBaseAsync):
    """Harbors API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncHarborsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncHarborsWithRawResponse(self)

    @functools.cached_property
    def crd(self) -> AsyncHarborsCrd:
        """The crd API."""
        return AsyncHarborsCrd(self._cfg, self._httpx_client)

    async def list_data_docks(
        self,
        harbor_id: UUID,
        *,
        slug: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[DataDockExternalResponseData]:
        """`GET /api/v1/harbors/{harbor_id}/data-docks`.

        :param slug: Filter by exact data dock slug (slugs are unique within a harbor)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/data-docks",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "slug": slug,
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
        return decode_response(response, list[DataDockExternalResponseData])

    async def enable_sql_engine(
        self,
        harbor_id: UUID,
        *,
        name: str,
        slug: str,
        bucket_name: str | None | Unset = UNSET,
        catalog_name: str | None = None,
        expose_to_internet: bool | None | Unset = UNSET,
        seed_demo_catalog: bool | None = None,
        volume_backend: str | None | Unset = UNSET,
        worker_replicas: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnableSqlEngineResponse:
        """`POST /api/v1/harbors/{harbor_id}/sql-engine/enable`.

        :param bucket_name: Name of the HFBucket to create/reuse for the Iceberg warehouse (only used when `seed_demo_catalog = true`). Defaults to the environment's own `"<environment slug>-demo-iceberg"`, under the organization prefix on an `s3` zone.
        :param catalog_name: Name of the Iceberg catalog to create (only used when `seed_demo_catalog = true`). Defaults to `"demo_iceberg"`.
        :param expose_to_internet: Whether the operator publishes an internet-facing Ingress in front of the new cluster's Trino coordinator.  Absent (the default) leaves `spec.config.expose_to_internet` out of the DataDock CR entirely, so the operator resolves the platform default — exposed — at reconcile time and the resolved value is never frozen into the spec (CLAUDE.md). `false` creates the cluster private: Trino is reachable in-cluster only (Bifrost, Petite Requête, pipelines), with no public route ever published, which is why this belongs on the create call rather than a follow-up `PUT .../internet-exposure` that would race the first reconcile. Flippable afterwards from that same endpoint.
        :param name: Display name for the Trino cluster.
        :param seed_demo_catalog: When true, also creates a demo HFBucket and an Iceberg TrinoCatalog with medallion scaffold enabled. Both are idempotent (409 = already exists is treated as success). Defaults to false.
        :param slug: K8s-safe slug (lowercase alphanumeric + hyphens). Used as the DataDock CRD name and as the `data_dock_ref` in the TrinoCatalog.
        :param volume_backend: Volume backend (a `VolumeBackend` id, from `GET /organizations/{id}/volume-backends?product=Trino`) the cluster's Trino volume sits on. Absent, the platform resolves the default when the cluster is reconciled and nothing is stored in the DataDock spec. `403` when the backend is not granted to the environment, `422` when it is not ready or cannot serve a `ReadWriteOnce` filesystem volume.
        :param worker_replicas: Number of Trino worker replicas. Clamped to ≥1. Defaults to 2."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/sql-engine/enable",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    EnableSqlEngineRequest(
                        bucket_name=bucket_name,
                        catalog_name=catalog_name,
                        expose_to_internet=expose_to_internet,
                        name=name,
                        seed_demo_catalog=seed_demo_catalog,
                        slug=slug,
                        volume_backend=volume_backend,
                        worker_replicas=worker_replicas,
                    ),
                    EnableSqlEngineRequest,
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
        return decode_response(response, EnableSqlEngineResponse)

    async def list_organization_environments_directory(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[EnvironmentDirectoryEntry]:
        """`GET /api/v1/organizations/{organization_id}/environments/directory`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/environments/directory",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, list[EnvironmentDirectoryEntry])

    async def list(
        self,
        organization_id: UUID,
        *,
        name: str | None = None,
        slug: str | None = None,
        q: str | None = None,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[Harbor]:
        """Lists the harbors the caller may read: all of them with an org-wide
        `harbor:read`, otherwise only those a harbor-scoped grant reaches.

        :param name: Exact name.
        :param slug: Exact slug.
        :param q: A substring of the name or the slug, case-insensitive. Combines with the exact filters."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "name": name,
                        "slug": slug,
                        "q": q,
                        "limit": limit,
                        "offset": offset,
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
        return decode_response(response, list[Harbor])

    async def retrieve_governance(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentGovernance:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance",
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
        return decode_response(response, EnvironmentGovernance)

    async def update_governance(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        discoverable: bool,
        classification: EnvironmentLabel
        | EnvironmentLabelLiteral
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentGovernance:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance`.

        :param discoverable: Whether members of the organization may find the environment by name in the directory, to ask for access to it."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    with_nulls(
                        EnvironmentGovernance(
                            classification=t.cast(
                                "EnvironmentLabel | None",
                                None
                                if isinstance(classification, Unset)
                                else classification,
                            ),
                            discoverable=discoverable,
                        ),
                        classification=classification,
                    ),
                    EnvironmentGovernance,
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
        return decode_response(response, EnvironmentGovernance)

    async def retrieve_network_isolation(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborNetworkIsolationResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation",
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
        return decode_response(response, HarborNetworkIsolationResponse)

    async def update_network_isolation(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        network_isolation: NetworkIsolationView | NetworkIsolationViewLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborNetworkIsolationResponse:
        """Switch a harbor between `lenient` and `strict` east-west isolation.

        Writes `spec.networkIsolation` on the Harbor CR; the operator re-renders
        the network policies of the harbor's workloads on its next reconcile."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetHarborNetworkIsolationRequest(
                        network_isolation=network_isolation,
                    ),
                    SetHarborNetworkIsolationRequest,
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
        return decode_response(response, HarborNetworkIsolationResponse)


class AsyncHarborsWithRawResponse:
    """The methods of :class:`AsyncHarbors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncHarbors) -> None:
        self._resource = resource
        self.list_data_docks = async_to_raw_response_wrapper(resource.list_data_docks)
        self.enable_sql_engine = async_to_raw_response_wrapper(
            resource.enable_sql_engine
        )
        self.list_organization_environments_directory = async_to_raw_response_wrapper(
            resource.list_organization_environments_directory
        )
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve_governance = async_to_raw_response_wrapper(
            resource.retrieve_governance
        )
        self.update_governance = async_to_raw_response_wrapper(
            resource.update_governance
        )
        self.retrieve_network_isolation = async_to_raw_response_wrapper(
            resource.retrieve_network_isolation
        )
        self.update_network_isolation = async_to_raw_response_wrapper(
            resource.update_network_isolation
        )

    @property
    def crd(self) -> AsyncHarborsCrdWithRawResponse:
        """The crd API."""
        return AsyncHarborsCrdWithRawResponse(self._resource.crd)


class Harbors(ApiBaseSync):
    """Harbors API."""

    @property
    def with_raw_response(self) -> HarborsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return HarborsWithRawResponse(self)

    @functools.cached_property
    def crd(self) -> HarborsCrd:
        """The crd API."""
        return HarborsCrd(self._cfg, self._httpx_client)

    def list_data_docks(
        self,
        harbor_id: UUID,
        *,
        slug: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[DataDockExternalResponseData]:
        """`GET /api/v1/harbors/{harbor_id}/data-docks`.

        :param slug: Filter by exact data dock slug (slugs are unique within a harbor)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/data-docks",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "slug": slug,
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
        return decode_response(response, list[DataDockExternalResponseData])

    def enable_sql_engine(
        self,
        harbor_id: UUID,
        *,
        name: str,
        slug: str,
        bucket_name: str | None | Unset = UNSET,
        catalog_name: str | None = None,
        expose_to_internet: bool | None | Unset = UNSET,
        seed_demo_catalog: bool | None = None,
        volume_backend: str | None | Unset = UNSET,
        worker_replicas: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnableSqlEngineResponse:
        """`POST /api/v1/harbors/{harbor_id}/sql-engine/enable`.

        :param bucket_name: Name of the HFBucket to create/reuse for the Iceberg warehouse (only used when `seed_demo_catalog = true`). Defaults to the environment's own `"<environment slug>-demo-iceberg"`, under the organization prefix on an `s3` zone.
        :param catalog_name: Name of the Iceberg catalog to create (only used when `seed_demo_catalog = true`). Defaults to `"demo_iceberg"`.
        :param expose_to_internet: Whether the operator publishes an internet-facing Ingress in front of the new cluster's Trino coordinator.  Absent (the default) leaves `spec.config.expose_to_internet` out of the DataDock CR entirely, so the operator resolves the platform default — exposed — at reconcile time and the resolved value is never frozen into the spec (CLAUDE.md). `false` creates the cluster private: Trino is reachable in-cluster only (Bifrost, Petite Requête, pipelines), with no public route ever published, which is why this belongs on the create call rather than a follow-up `PUT .../internet-exposure` that would race the first reconcile. Flippable afterwards from that same endpoint.
        :param name: Display name for the Trino cluster.
        :param seed_demo_catalog: When true, also creates a demo HFBucket and an Iceberg TrinoCatalog with medallion scaffold enabled. Both are idempotent (409 = already exists is treated as success). Defaults to false.
        :param slug: K8s-safe slug (lowercase alphanumeric + hyphens). Used as the DataDock CRD name and as the `data_dock_ref` in the TrinoCatalog.
        :param volume_backend: Volume backend (a `VolumeBackend` id, from `GET /organizations/{id}/volume-backends?product=Trino`) the cluster's Trino volume sits on. Absent, the platform resolves the default when the cluster is reconciled and nothing is stored in the DataDock spec. `403` when the backend is not granted to the environment, `422` when it is not ready or cannot serve a `ReadWriteOnce` filesystem volume.
        :param worker_replicas: Number of Trino worker replicas. Clamped to ≥1. Defaults to 2."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/sql-engine/enable",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    EnableSqlEngineRequest(
                        bucket_name=bucket_name,
                        catalog_name=catalog_name,
                        expose_to_internet=expose_to_internet,
                        name=name,
                        seed_demo_catalog=seed_demo_catalog,
                        slug=slug,
                        volume_backend=volume_backend,
                        worker_replicas=worker_replicas,
                    ),
                    EnableSqlEngineRequest,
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
        return decode_response(response, EnableSqlEngineResponse)

    def list_organization_environments_directory(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[EnvironmentDirectoryEntry]:
        """`GET /api/v1/organizations/{organization_id}/environments/directory`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/environments/directory",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, list[EnvironmentDirectoryEntry])

    def list(
        self,
        organization_id: UUID,
        *,
        name: str | None = None,
        slug: str | None = None,
        q: str | None = None,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[Harbor]:
        """Lists the harbors the caller may read: all of them with an org-wide
        `harbor:read`, otherwise only those a harbor-scoped grant reaches.

        :param name: Exact name.
        :param slug: Exact slug.
        :param q: A substring of the name or the slug, case-insensitive. Combines with the exact filters."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "name": name,
                        "slug": slug,
                        "q": q,
                        "limit": limit,
                        "offset": offset,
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
        return decode_response(response, list[Harbor])

    def retrieve_governance(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentGovernance:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance",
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
        return decode_response(response, EnvironmentGovernance)

    def update_governance(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        discoverable: bool,
        classification: EnvironmentLabel
        | EnvironmentLabelLiteral
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentGovernance:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance`.

        :param discoverable: Whether members of the organization may find the environment by name in the directory, to ask for access to it."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/governance",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    with_nulls(
                        EnvironmentGovernance(
                            classification=t.cast(
                                "EnvironmentLabel | None",
                                None
                                if isinstance(classification, Unset)
                                else classification,
                            ),
                            discoverable=discoverable,
                        ),
                        classification=classification,
                    ),
                    EnvironmentGovernance,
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
        return decode_response(response, EnvironmentGovernance)

    def retrieve_network_isolation(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborNetworkIsolationResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation",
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
        return decode_response(response, HarborNetworkIsolationResponse)

    def update_network_isolation(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        network_isolation: NetworkIsolationView | NetworkIsolationViewLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborNetworkIsolationResponse:
        """Switch a harbor between `lenient` and `strict` east-west isolation.

        Writes `spec.networkIsolation` on the Harbor CR; the operator re-renders
        the network policies of the harbor's workloads on its next reconcile."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-isolation",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetHarborNetworkIsolationRequest(
                        network_isolation=network_isolation,
                    ),
                    SetHarborNetworkIsolationRequest,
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
        return decode_response(response, HarborNetworkIsolationResponse)


class HarborsWithRawResponse:
    """The methods of :class:`Harbors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Harbors) -> None:
        self._resource = resource
        self.list_data_docks = to_raw_response_wrapper(resource.list_data_docks)
        self.enable_sql_engine = to_raw_response_wrapper(resource.enable_sql_engine)
        self.list_organization_environments_directory = to_raw_response_wrapper(
            resource.list_organization_environments_directory
        )
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve_governance = to_raw_response_wrapper(resource.retrieve_governance)
        self.update_governance = to_raw_response_wrapper(resource.update_governance)
        self.retrieve_network_isolation = to_raw_response_wrapper(
            resource.retrieve_network_isolation
        )
        self.update_network_isolation = to_raw_response_wrapper(
            resource.update_network_isolation
        )

    @property
    def crd(self) -> HarborsCrdWithRawResponse:
        """The crd API."""
        return HarborsCrdWithRawResponse(self._resource.crd)
