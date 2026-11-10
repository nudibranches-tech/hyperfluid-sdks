# this file is @generated
"""Kafka services API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateKafkaHfServiceRequest,
    KafkaHfServiceResponse,
    KafkaMetadata,
    UpdateKafkaHfServiceRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncBinaryResponse,
    BinaryResponse,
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

if t.TYPE_CHECKING:
    pass


class AsyncKafkaServices(ApiBaseAsync):
    """Kafka services API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaServicesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaServicesWithRawResponse(self)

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
        broker_replicas: int | None | Unset = UNSET,
        cpu_limit: str | None | Unset = UNSET,
        cpu_request: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        memory_limit: str | None | Unset = UNSET,
        memory_request: str | None | Unset = UNSET,
        min_insync_replicas: int | None | Unset = UNSET,
        replication_factor: int | None | Unset = UNSET,
        schema_registry_enabled: bool | None | Unset = UNSET,
        storage_size_gb: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfServiceResponse:
        """`PATCH /api/v1/kafka-services/{kafka_service_id}`."""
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
                        broker_replicas=broker_replicas,
                        cpu_limit=cpu_limit,
                        cpu_request=cpu_request,
                        description=description,
                        memory_limit=memory_limit,
                        memory_request=memory_request,
                        min_insync_replicas=min_insync_replicas,
                        replication_factor=replication_factor,
                        schema_registry_enabled=schema_registry_enabled,
                        storage_size_gb=storage_size_gb,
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

    async def retrieve_last_bundle(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncBinaryResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/last-bundle`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/last-bundle",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                binary=True,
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
        return AsyncBinaryResponse(response)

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
        """`GET /api/v1/kafka-services/{kafka_service_id}/metadata`."""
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

    async def list(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[KafkaHfServiceResponse]:
        """`GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`.

        :param limit: Maximum results (default 100).
        :param offset: Pagination offset (default 0)."""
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
        return decode_response(response, list[KafkaHfServiceResponse])

    async def create(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        broker_replicas: int | None = None,
        cpu_limit: str | None | Unset = UNSET,
        cpu_request: str | None | Unset = UNSET,
        description: str | None = None,
        memory_limit: str | None | Unset = UNSET,
        memory_request: str | None | Unset = UNSET,
        min_insync_replicas: int | None = None,
        replication_factor: int | None = None,
        schema_registry_enabled: bool | None = None,
        storage_size_gb: int | None = None,
        volume_backend: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfServiceResponse:
        """`POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`.

        :param volume_backend: Volume backend (a `VolumeBackend` id, from `GET /organizations/{id}/volume-backends?product=Kafka`) the brokers' volumes sit on. Absent, the platform resolves the default when the cluster is reconciled and nothing is stored in the KafkaHFService spec. `403` when the backend is not granted to the environment, `422` when it is not ready or cannot serve a `ReadWriteOnce` filesystem volume."""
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
                        broker_replicas=broker_replicas,
                        cpu_limit=cpu_limit,
                        cpu_request=cpu_request,
                        description=description,
                        memory_limit=memory_limit,
                        memory_request=memory_request,
                        min_insync_replicas=min_insync_replicas,
                        name=name,
                        replication_factor=replication_factor,
                        schema_registry_enabled=schema_registry_enabled,
                        storage_size_gb=storage_size_gb,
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
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete_kafka_hf_service = async_to_raw_response_wrapper(
            resource.delete_kafka_hf_service
        )
        self.update = async_to_raw_response_wrapper(resource.update)
        self.retrieve_last_bundle = async_to_raw_response_wrapper(
            resource.retrieve_last_bundle
        )
        self.retrieve_metadata = async_to_raw_response_wrapper(
            resource.retrieve_metadata
        )
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete_kafka_hf_service_by_harbor = async_to_raw_response_wrapper(
            resource.delete_kafka_hf_service_by_harbor
        )


class KafkaServices(ApiBaseSync):
    """Kafka services API."""

    @property
    def with_raw_response(self) -> KafkaServicesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaServicesWithRawResponse(self)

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
        broker_replicas: int | None | Unset = UNSET,
        cpu_limit: str | None | Unset = UNSET,
        cpu_request: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        memory_limit: str | None | Unset = UNSET,
        memory_request: str | None | Unset = UNSET,
        min_insync_replicas: int | None | Unset = UNSET,
        replication_factor: int | None | Unset = UNSET,
        schema_registry_enabled: bool | None | Unset = UNSET,
        storage_size_gb: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfServiceResponse:
        """`PATCH /api/v1/kafka-services/{kafka_service_id}`."""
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
                        broker_replicas=broker_replicas,
                        cpu_limit=cpu_limit,
                        cpu_request=cpu_request,
                        description=description,
                        memory_limit=memory_limit,
                        memory_request=memory_request,
                        min_insync_replicas=min_insync_replicas,
                        replication_factor=replication_factor,
                        schema_registry_enabled=schema_registry_enabled,
                        storage_size_gb=storage_size_gb,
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

    def retrieve_last_bundle(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BinaryResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/last-bundle`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/last-bundle",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                binary=True,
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
        return BinaryResponse(response)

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
        """`GET /api/v1/kafka-services/{kafka_service_id}/metadata`."""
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

    def list(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[KafkaHfServiceResponse]:
        """`GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`.

        :param limit: Maximum results (default 100).
        :param offset: Pagination offset (default 0)."""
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
        return decode_response(response, list[KafkaHfServiceResponse])

    def create(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        broker_replicas: int | None = None,
        cpu_limit: str | None | Unset = UNSET,
        cpu_request: str | None | Unset = UNSET,
        description: str | None = None,
        memory_limit: str | None | Unset = UNSET,
        memory_request: str | None | Unset = UNSET,
        min_insync_replicas: int | None = None,
        replication_factor: int | None = None,
        schema_registry_enabled: bool | None = None,
        storage_size_gb: int | None = None,
        volume_backend: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfServiceResponse:
        """`POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-services`.

        :param volume_backend: Volume backend (a `VolumeBackend` id, from `GET /organizations/{id}/volume-backends?product=Kafka`) the brokers' volumes sit on. Absent, the platform resolves the default when the cluster is reconciled and nothing is stored in the KafkaHFService spec. `403` when the backend is not granted to the environment, `422` when it is not ready or cannot serve a `ReadWriteOnce` filesystem volume."""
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
                        broker_replicas=broker_replicas,
                        cpu_limit=cpu_limit,
                        cpu_request=cpu_request,
                        description=description,
                        memory_limit=memory_limit,
                        memory_request=memory_request,
                        min_insync_replicas=min_insync_replicas,
                        name=name,
                        replication_factor=replication_factor,
                        schema_registry_enabled=schema_registry_enabled,
                        storage_size_gb=storage_size_gb,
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
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete_kafka_hf_service = to_raw_response_wrapper(
            resource.delete_kafka_hf_service
        )
        self.update = to_raw_response_wrapper(resource.update)
        self.retrieve_last_bundle = to_raw_response_wrapper(
            resource.retrieve_last_bundle
        )
        self.retrieve_metadata = to_raw_response_wrapper(resource.retrieve_metadata)
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.delete_kafka_hf_service_by_harbor = to_raw_response_wrapper(
            resource.delete_kafka_hf_service_by_harbor
        )
