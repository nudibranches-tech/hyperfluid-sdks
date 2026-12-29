# this file is @generated
"""Kafka services API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateKafkaHfServiceRequest,
    KafkaAuthorizationModeDto,
    KafkaAuthorizationModeDtoLiteral,
    KafkaClusterCaResponse,
    KafkaExternalAccessDto,
    KafkaHfServiceResponse,
    KafkaHfServicesPage,
    KafkaMetadata,
    KafkaNodePoolMigrationResponse,
    KafkaSizePresetDto,
    KafkaSizePresetDtoLiteral,
    UpdateKafkaHfServiceRequest,
    WorkloadEgress,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncKafkaServicesListPage,
    KafkaServicesListPage,
)
from ._pagination import (
    AsyncPaginator,
    PagePaging,
)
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
from .kafka_services_rebalance import (
    AsyncKafkaServicesRebalance,
    AsyncKafkaServicesRebalanceWithRawResponse,
    KafkaServicesRebalance,
    KafkaServicesRebalanceWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        KafkaExternalAccessDtoParam,
        WorkloadEgressParam,
    )


class AsyncKafkaServices(ApiBaseAsync):
    """Kafka services API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaServicesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaServicesWithRawResponse(self)

    @functools.cached_property
    def rebalance(self) -> AsyncKafkaServicesRebalance:
        """The rebalance API."""
        return AsyncKafkaServicesRebalance(self._cfg, self._httpx_client)

    async def retrieve(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfServiceResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, KafkaHfServiceResponse)

    async def delete_kafka_hf_service(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/kafka-services/{kafka_service_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/kafka-services/{kafka_service_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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

    async def update(
        self,
        kafka_service_id: UUID,
        *,
        authorization: KafkaAuthorizationModeDto
        | KafkaAuthorizationModeDtoLiteral
        | None
        | Unset = UNSET,
        broker_replicas: int | None | Unset = UNSET,
        consumer_lag_metrics: bool | None | Unset = UNSET,
        cpu_limit: str | None | Unset = UNSET,
        cpu_request: str | None | Unset = UNSET,
        cruise_control: bool | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        external_access: KafkaExternalAccessDto
        | KafkaExternalAccessDtoParam
        | None
        | Unset = UNSET,
        force: bool | None | Unset = UNSET,
        memory_limit: str | None | Unset = UNSET,
        memory_request: str | None | Unset = UNSET,
        min_insync_replicas: int | None | Unset = UNSET,
        replication_factor: int | None | Unset = UNSET,
        schema_registry_enabled: bool | None | Unset = UNSET,
        size: KafkaSizePresetDto | KafkaSizePresetDtoLiteral | None | Unset = UNSET,
        sleep_mode: bool | None | Unset = UNSET,
        storage_size_gb: int | None | Unset = UNSET,
        tiered_storage: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfServiceResponse:
        """`PATCH /api/v1/kafka-services/{kafka_service_id}`.

        :param force: Switches to `grants` although principals other than the cluster's own service accounts used it in the last 7 days (they lose access). Not stored.
        :param sleep_mode: `true` puts the cluster to sleep (409 `KAFKA_SLEEP_BLOCKED_BY_CDC` while a running postgres-cdc connector uses it, 409 `KAFKA_NODE_POOL_MIGRATION_IN_PROGRESS` during a node pool migration); `false` wakes it."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/kafka-services/{kafka_service_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateKafkaHfServiceRequest(
                        authorization=authorization,
                        broker_replicas=broker_replicas,
                        consumer_lag_metrics=consumer_lag_metrics,
                        cpu_limit=cpu_limit,
                        cpu_request=cpu_request,
                        cruise_control=cruise_control,
                        description=description,
                        egress=egress,
                        external_access=external_access,
                        force=force,
                        memory_limit=memory_limit,
                        memory_request=memory_request,
                        min_insync_replicas=min_insync_replicas,
                        replication_factor=replication_factor,
                        schema_registry_enabled=schema_registry_enabled,
                        size=size,
                        sleep_mode=sleep_mode,
                        storage_size_gb=storage_size_gb,
                        tiered_storage=tiered_storage,
                    ),
                    UpdateKafkaHfServiceRequest,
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
        return decode_response(response, KafkaHfServiceResponse)

    async def retrieve_cluster_ca(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaClusterCaResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/cluster-ca`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/cluster-ca",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, KafkaClusterCaResponse)

    async def retrieve_metadata(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaMetadata:
        """The cluster's metadata as the console stored it. Superseded by the live broker routes
        (`GET .../broker`, `.../topics`, `.../consumer-groups`): the console no longer calls it.

        .. deprecated:: This operation is deprecated."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/metadata",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, KafkaMetadata)

    async def node_pool_migration(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaNodePoolMigrationResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/node-pool-migration`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/node-pool-migration",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, KafkaNodePoolMigrationResponse)

    def list(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[KafkaHfServiceResponse, AsyncKafkaServicesListPage]:
        """`GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`: the first page, iterate it for every item.

        :param page: Zero-based page (default 0).
        :param limit: Page size, clamped to 1..=200 (default 50).
        :param search: Case-insensitive part of the name."""

        async def fetch(page_param: int | None) -> KafkaHfServicesPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services",
                    path_params={
                        "org_id": encode_path_param("org_id", org_id, "simple", False),
                        "harbor_id": encode_path_param(
                            "harbor_id", harbor_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "search": search,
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
            return decode_response(response, KafkaHfServicesPage)

        paging = PagePaging[KafkaHfServicesPage, KafkaHfServiceResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncKafkaServicesListPage._first(fetch, page, paging)
        )

    async def create(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        authorization: KafkaAuthorizationModeDto
        | KafkaAuthorizationModeDtoLiteral
        | None
        | Unset = UNSET,
        broker_replicas: int | None | Unset = UNSET,
        consumer_lag_metrics: bool | None | Unset = UNSET,
        cpu_limit: str | None | Unset = UNSET,
        cpu_request: str | None | Unset = UNSET,
        cruise_control: bool | None | Unset = UNSET,
        description: str | None = None,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        external_access: KafkaExternalAccessDto
        | KafkaExternalAccessDtoParam
        | None
        | Unset = UNSET,
        memory_limit: str | None | Unset = UNSET,
        memory_request: str | None | Unset = UNSET,
        min_insync_replicas: int | None | Unset = UNSET,
        replication_factor: int | None | Unset = UNSET,
        schema_registry_enabled: bool | None | Unset = UNSET,
        size: KafkaSizePresetDto | KafkaSizePresetDtoLiteral | None | Unset = UNSET,
        storage_size_gb: int | None | Unset = UNSET,
        tiered_storage: bool | None | Unset = UNSET,
        volume_backend: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfServiceResponse:
        """`POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`.

        :param consumer_lag_metrics: Deploys the Kafka Exporter for consumer-group lag.
        :param volume_backend: Volume backend (a `VolumeBackend` id, from `GET /organizations/{id}/volume-backends?product=Kafka`) the brokers' volumes sit on. Absent, the platform chooses the default. `403` when the backend is not granted to the environment, `422` when it is not ready or cannot serve a `ReadWriteOnce` filesystem volume."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateKafkaHfServiceRequest(
                        authorization=authorization,
                        broker_replicas=broker_replicas,
                        consumer_lag_metrics=consumer_lag_metrics,
                        cpu_limit=cpu_limit,
                        cpu_request=cpu_request,
                        cruise_control=cruise_control,
                        description=description,
                        egress=egress,
                        external_access=external_access,
                        memory_limit=memory_limit,
                        memory_request=memory_request,
                        min_insync_replicas=min_insync_replicas,
                        name=name,
                        replication_factor=replication_factor,
                        schema_registry_enabled=schema_registry_enabled,
                        size=size,
                        storage_size_gb=storage_size_gb,
                        tiered_storage=tiered_storage,
                        volume_backend=volume_backend,
                    ),
                    CreateKafkaHfServiceRequest,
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
        return decode_response(response, KafkaHfServiceResponse)

    async def delete_kafka_hf_service_by_harbor(
        self,
        org_id: UUID,
        harbor_id: UUID,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Deprecated: superseded by the id-scoped canonical
        `DELETE /api/v1/kafka-services/{kafka_service_id}` above. Kept as a
        harbor-scoped alias only because hfctl/terraform may still be pinned to
        this path — do not remove without a deprecation window.

        Deprecated: use `DELETE /api/v1/kafka-services/{kafka_service_id}` instead. Kept for existing hfctl/terraform callers pinned to the harbor-scoped path."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services/{kafka_service_id}",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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


class AsyncKafkaServicesWithRawResponse:
    """The methods of :class:`AsyncKafkaServices`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaServices) -> None:
        self._resource = resource
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete_kafka_hf_service = async_to_raw_response_wrapper(
            resource.delete_kafka_hf_service
        )
        self.update = async_to_raw_response_wrapper(resource.update)
        self.retrieve_cluster_ca = async_to_raw_response_wrapper(
            resource.retrieve_cluster_ca
        )
        self.retrieve_metadata = async_to_raw_response_wrapper(
            resource.retrieve_metadata
        )
        self.node_pool_migration = async_to_raw_response_wrapper(
            resource.node_pool_migration
        )
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete_kafka_hf_service_by_harbor = async_to_raw_response_wrapper(
            resource.delete_kafka_hf_service_by_harbor
        )

    @property
    def rebalance(self) -> AsyncKafkaServicesRebalanceWithRawResponse:
        """The rebalance API."""
        return AsyncKafkaServicesRebalanceWithRawResponse(self._resource.rebalance)


class KafkaServices(ApiBaseSync):
    """Kafka services API."""

    @property
    def with_raw_response(self) -> KafkaServicesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaServicesWithRawResponse(self)

    @functools.cached_property
    def rebalance(self) -> KafkaServicesRebalance:
        """The rebalance API."""
        return KafkaServicesRebalance(self._cfg, self._httpx_client)

    def retrieve(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfServiceResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, KafkaHfServiceResponse)

    def delete_kafka_hf_service(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/kafka-services/{kafka_service_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/kafka-services/{kafka_service_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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

    def update(
        self,
        kafka_service_id: UUID,
        *,
        authorization: KafkaAuthorizationModeDto
        | KafkaAuthorizationModeDtoLiteral
        | None
        | Unset = UNSET,
        broker_replicas: int | None | Unset = UNSET,
        consumer_lag_metrics: bool | None | Unset = UNSET,
        cpu_limit: str | None | Unset = UNSET,
        cpu_request: str | None | Unset = UNSET,
        cruise_control: bool | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        external_access: KafkaExternalAccessDto
        | KafkaExternalAccessDtoParam
        | None
        | Unset = UNSET,
        force: bool | None | Unset = UNSET,
        memory_limit: str | None | Unset = UNSET,
        memory_request: str | None | Unset = UNSET,
        min_insync_replicas: int | None | Unset = UNSET,
        replication_factor: int | None | Unset = UNSET,
        schema_registry_enabled: bool | None | Unset = UNSET,
        size: KafkaSizePresetDto | KafkaSizePresetDtoLiteral | None | Unset = UNSET,
        sleep_mode: bool | None | Unset = UNSET,
        storage_size_gb: int | None | Unset = UNSET,
        tiered_storage: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfServiceResponse:
        """`PATCH /api/v1/kafka-services/{kafka_service_id}`.

        :param force: Switches to `grants` although principals other than the cluster's own service accounts used it in the last 7 days (they lose access). Not stored.
        :param sleep_mode: `true` puts the cluster to sleep (409 `KAFKA_SLEEP_BLOCKED_BY_CDC` while a running postgres-cdc connector uses it, 409 `KAFKA_NODE_POOL_MIGRATION_IN_PROGRESS` during a node pool migration); `false` wakes it."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/kafka-services/{kafka_service_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateKafkaHfServiceRequest(
                        authorization=authorization,
                        broker_replicas=broker_replicas,
                        consumer_lag_metrics=consumer_lag_metrics,
                        cpu_limit=cpu_limit,
                        cpu_request=cpu_request,
                        cruise_control=cruise_control,
                        description=description,
                        egress=egress,
                        external_access=external_access,
                        force=force,
                        memory_limit=memory_limit,
                        memory_request=memory_request,
                        min_insync_replicas=min_insync_replicas,
                        replication_factor=replication_factor,
                        schema_registry_enabled=schema_registry_enabled,
                        size=size,
                        sleep_mode=sleep_mode,
                        storage_size_gb=storage_size_gb,
                        tiered_storage=tiered_storage,
                    ),
                    UpdateKafkaHfServiceRequest,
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
        return decode_response(response, KafkaHfServiceResponse)

    def retrieve_cluster_ca(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaClusterCaResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/cluster-ca`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/cluster-ca",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, KafkaClusterCaResponse)

    def retrieve_metadata(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaMetadata:
        """The cluster's metadata as the console stored it. Superseded by the live broker routes
        (`GET .../broker`, `.../topics`, `.../consumer-groups`): the console no longer calls it.

        .. deprecated:: This operation is deprecated."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/metadata",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, KafkaMetadata)

    def node_pool_migration(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaNodePoolMigrationResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/node-pool-migration`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/node-pool-migration",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, KafkaNodePoolMigrationResponse)

    def list(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaServicesListPage:
        """`GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`: the first page, iterate it for every item.

        :param page: Zero-based page (default 0).
        :param limit: Page size, clamped to 1..=200 (default 50).
        :param search: Case-insensitive part of the name."""

        def fetch(page_param: int | None) -> KafkaHfServicesPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services",
                    path_params={
                        "org_id": encode_path_param("org_id", org_id, "simple", False),
                        "harbor_id": encode_path_param(
                            "harbor_id", harbor_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "search": search,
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
            return decode_response(response, KafkaHfServicesPage)

        paging = PagePaging[KafkaHfServicesPage, KafkaHfServiceResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return KafkaServicesListPage._first(fetch, page, paging)

    def create(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        authorization: KafkaAuthorizationModeDto
        | KafkaAuthorizationModeDtoLiteral
        | None
        | Unset = UNSET,
        broker_replicas: int | None | Unset = UNSET,
        consumer_lag_metrics: bool | None | Unset = UNSET,
        cpu_limit: str | None | Unset = UNSET,
        cpu_request: str | None | Unset = UNSET,
        cruise_control: bool | None | Unset = UNSET,
        description: str | None = None,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        external_access: KafkaExternalAccessDto
        | KafkaExternalAccessDtoParam
        | None
        | Unset = UNSET,
        memory_limit: str | None | Unset = UNSET,
        memory_request: str | None | Unset = UNSET,
        min_insync_replicas: int | None | Unset = UNSET,
        replication_factor: int | None | Unset = UNSET,
        schema_registry_enabled: bool | None | Unset = UNSET,
        size: KafkaSizePresetDto | KafkaSizePresetDtoLiteral | None | Unset = UNSET,
        storage_size_gb: int | None | Unset = UNSET,
        tiered_storage: bool | None | Unset = UNSET,
        volume_backend: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfServiceResponse:
        """`POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`.

        :param consumer_lag_metrics: Deploys the Kafka Exporter for consumer-group lag.
        :param volume_backend: Volume backend (a `VolumeBackend` id, from `GET /organizations/{id}/volume-backends?product=Kafka`) the brokers' volumes sit on. Absent, the platform chooses the default. `403` when the backend is not granted to the environment, `422` when it is not ready or cannot serve a `ReadWriteOnce` filesystem volume."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateKafkaHfServiceRequest(
                        authorization=authorization,
                        broker_replicas=broker_replicas,
                        consumer_lag_metrics=consumer_lag_metrics,
                        cpu_limit=cpu_limit,
                        cpu_request=cpu_request,
                        cruise_control=cruise_control,
                        description=description,
                        egress=egress,
                        external_access=external_access,
                        memory_limit=memory_limit,
                        memory_request=memory_request,
                        min_insync_replicas=min_insync_replicas,
                        name=name,
                        replication_factor=replication_factor,
                        schema_registry_enabled=schema_registry_enabled,
                        size=size,
                        storage_size_gb=storage_size_gb,
                        tiered_storage=tiered_storage,
                        volume_backend=volume_backend,
                    ),
                    CreateKafkaHfServiceRequest,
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
        return decode_response(response, KafkaHfServiceResponse)

    def delete_kafka_hf_service_by_harbor(
        self,
        org_id: UUID,
        harbor_id: UUID,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Deprecated: superseded by the id-scoped canonical
        `DELETE /api/v1/kafka-services/{kafka_service_id}` above. Kept as a
        harbor-scoped alias only because hfctl/terraform may still be pinned to
        this path — do not remove without a deprecation window.

        Deprecated: use `DELETE /api/v1/kafka-services/{kafka_service_id}` instead. Kept for existing hfctl/terraform callers pinned to the harbor-scoped path."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services/{kafka_service_id}",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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


class KafkaServicesWithRawResponse:
    """The methods of :class:`KafkaServices`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaServices) -> None:
        self._resource = resource
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete_kafka_hf_service = to_raw_response_wrapper(
            resource.delete_kafka_hf_service
        )
        self.update = to_raw_response_wrapper(resource.update)
        self.retrieve_cluster_ca = to_raw_response_wrapper(resource.retrieve_cluster_ca)
        self.retrieve_metadata = to_raw_response_wrapper(resource.retrieve_metadata)
        self.node_pool_migration = to_raw_response_wrapper(resource.node_pool_migration)
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.delete_kafka_hf_service_by_harbor = to_raw_response_wrapper(
            resource.delete_kafka_hf_service_by_harbor
        )

    @property
    def rebalance(self) -> KafkaServicesRebalanceWithRawResponse:
        """The rebalance API."""
        return KafkaServicesRebalanceWithRawResponse(self._resource.rebalance)
