# this file is @generated
"""Harbors API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateHarborCrdRequestBody,
    DataDockExternalResponseData,
    EnableSqlEngineRequest,
    EnableSqlEngineResponse,
    Harbor,
    HarborNetworkIsolationResponse,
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
    serialize_query_params,
)


class AsyncHarbors(ApiBaseAsync):
    """Harbors API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncHarborsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncHarborsWithRawResponse(self)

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
        bucket_name: str | None = None,
        catalog_name: str | None = None,
        expose_to_internet: bool | None | Unset = UNSET,
        seed_demo_catalog: bool | None = None,
        worker_replicas: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnableSqlEngineResponse:
        """`POST /api/v1/harbors/{harbor_id}/sql-engine/enable`.

        :param bucket_name: Name of the HFBucket to create/reuse for the Iceberg warehouse (only used when `seed_demo_catalog = true`). Defaults to `"demo-iceberg"`.
        :param catalog_name: Name of the Iceberg catalog to create (only used when `seed_demo_catalog = true`). Defaults to `"demo_iceberg"`.
        :param expose_to_internet: Whether the operator publishes an internet-facing Ingress in front of the new cluster's Trino coordinator.  Absent (the default) leaves `spec.config.expose_to_internet` out of the DataDock CR entirely, so the operator resolves the platform default — exposed — at reconcile time and the resolved value is never frozen into the spec (CLAUDE.md). `false` creates the cluster private: Trino is reachable in-cluster only (Bifrost, Petite Requête, pipelines), with no public route ever published, which is why this belongs on the create call rather than a follow-up `PUT .../internet-exposure` that would race the first reconcile. Flippable afterwards from that same endpoint.
        :param name: Display name for the Trino cluster.
        :param seed_demo_catalog: When true, also creates a demo HFBucket and an Iceberg TrinoCatalog with medallion scaffold enabled. Both are idempotent (409 = already exists is treated as success). Defaults to false.
        :param slug: K8s-safe slug (lowercase alphanumeric + hyphens). Used as the DataDock CRD name and as the `data_dock_ref` in the TrinoCatalog.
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

    async def list(
        self,
        organization_id: UUID,
        *,
        name: str | None = None,
        slug: str | None = None,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[Harbor]:
        """`GET /api/v1/organizations/{organization_id}/harbors`."""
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
                        "limit": limit,
                        "offset": offset,
                    },
                ),
                security=[["shared_secret"]],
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

    async def create_crd(
        self,
        organization_id: UUID,
        *,
        name: str,
        slug: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Harbor:
        """`POST /api/v1/organizations/{organization_id}/harbors/crd`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateHarborCrdRequestBody(
                        name=name,
                        slug=slug,
                    ),
                    CreateHarborCrdRequestBody,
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
        return decode_response(response, Harbor)

    async def delete_crd(
        self,
        organization_id: UUID,
        harbor_slug: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_slug": harbor_slug,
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


class AsyncHarborsWithRawResponse:
    """The methods of :class:`AsyncHarbors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncHarbors) -> None:
        self.list_data_docks = async_to_raw_response_wrapper(resource.list_data_docks)
        self.enable_sql_engine = async_to_raw_response_wrapper(
            resource.enable_sql_engine
        )
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.retrieve_network_isolation = async_to_raw_response_wrapper(
            resource.retrieve_network_isolation
        )


class Harbors(ApiBaseSync):
    """Harbors API."""

    @property
    def with_raw_response(self) -> HarborsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return HarborsWithRawResponse(self)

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
        bucket_name: str | None = None,
        catalog_name: str | None = None,
        expose_to_internet: bool | None | Unset = UNSET,
        seed_demo_catalog: bool | None = None,
        worker_replicas: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnableSqlEngineResponse:
        """`POST /api/v1/harbors/{harbor_id}/sql-engine/enable`.

        :param bucket_name: Name of the HFBucket to create/reuse for the Iceberg warehouse (only used when `seed_demo_catalog = true`). Defaults to `"demo-iceberg"`.
        :param catalog_name: Name of the Iceberg catalog to create (only used when `seed_demo_catalog = true`). Defaults to `"demo_iceberg"`.
        :param expose_to_internet: Whether the operator publishes an internet-facing Ingress in front of the new cluster's Trino coordinator.  Absent (the default) leaves `spec.config.expose_to_internet` out of the DataDock CR entirely, so the operator resolves the platform default — exposed — at reconcile time and the resolved value is never frozen into the spec (CLAUDE.md). `false` creates the cluster private: Trino is reachable in-cluster only (Bifrost, Petite Requête, pipelines), with no public route ever published, which is why this belongs on the create call rather than a follow-up `PUT .../internet-exposure` that would race the first reconcile. Flippable afterwards from that same endpoint.
        :param name: Display name for the Trino cluster.
        :param seed_demo_catalog: When true, also creates a demo HFBucket and an Iceberg TrinoCatalog with medallion scaffold enabled. Both are idempotent (409 = already exists is treated as success). Defaults to false.
        :param slug: K8s-safe slug (lowercase alphanumeric + hyphens). Used as the DataDock CRD name and as the `data_dock_ref` in the TrinoCatalog.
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

    def list(
        self,
        organization_id: UUID,
        *,
        name: str | None = None,
        slug: str | None = None,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[Harbor]:
        """`GET /api/v1/organizations/{organization_id}/harbors`."""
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
                        "limit": limit,
                        "offset": offset,
                    },
                ),
                security=[["shared_secret"]],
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

    def create_crd(
        self,
        organization_id: UUID,
        *,
        name: str,
        slug: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Harbor:
        """`POST /api/v1/organizations/{organization_id}/harbors/crd`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateHarborCrdRequestBody(
                        name=name,
                        slug=slug,
                    ),
                    CreateHarborCrdRequestBody,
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
        return decode_response(response, Harbor)

    def delete_crd(
        self,
        organization_id: UUID,
        harbor_slug: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/crd/{harbor_slug}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_slug": harbor_slug,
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


class HarborsWithRawResponse:
    """The methods of :class:`Harbors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Harbors) -> None:
        self.list_data_docks = to_raw_response_wrapper(resource.list_data_docks)
        self.enable_sql_engine = to_raw_response_wrapper(resource.enable_sql_engine)
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.retrieve_network_isolation = to_raw_response_wrapper(
            resource.retrieve_network_isolation
        )
