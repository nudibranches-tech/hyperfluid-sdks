# this file is @generated
"""Kafka topics topics API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateKafkaHfTopicRequest,
    KafkaHfTopicResponse,
    UpdateKafkaHfTopicRequest,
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

if t.TYPE_CHECKING:
    pass


class AsyncKafkaTopicsTopics(ApiBaseAsync):
    """Kafka topics topics API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaTopicsTopicsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaTopicsTopicsWithRawResponse(self)

    async def list(
        self,
        kafka_service_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[KafkaHfTopicResponse]:
        """`GET /api/v1/kafka-services/{kafka_service_id}/topics`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/topics",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, list[KafkaHfTopicResponse])

    async def create(
        self,
        kafka_service_id: UUID,
        *,
        name: str,
        config: dict[str, str] | None = None,
        partitions: int | None = None,
        replicas: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfTopicResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/topics`.

        :param replicas: Absent = inherit the owning KafkaHFService's `replication_factor`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/topics",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateKafkaHfTopicRequest(
                        config=config,
                        name=name,
                        partitions=partitions,
                        replicas=replicas,
                    ),
                    CreateKafkaHfTopicRequest,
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
        return decode_response(response, KafkaHfTopicResponse)

    async def retrieve(
        self,
        kafka_service_id: UUID,
        topic_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfTopicResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "topic_id": encode_path_param(
                        "topic_id", topic_id, "simple", False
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
        return decode_response(response, KafkaHfTopicResponse)

    async def delete(
        self,
        kafka_service_id: UUID,
        topic_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "topic_id": encode_path_param(
                        "topic_id", topic_id, "simple", False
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
        topic_id: UUID,
        *,
        config: dict[str, str] | None | Unset = UNSET,
        partitions: int | None | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfTopicResponse:
        """`PATCH /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}`.

        :param config: Whole-map replace when present (not a deep merge).
        :param replicas: Replication factor of the topic. Omit it to keep the current value; `null` clears it, and the topic follows the cluster's replication factor."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "topic_id": encode_path_param(
                        "topic_id", topic_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateKafkaHfTopicRequest(
                        config=config,
                        partitions=partitions,
                        replicas=replicas,
                    ),
                    UpdateKafkaHfTopicRequest,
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
        return decode_response(response, KafkaHfTopicResponse)


class AsyncKafkaTopicsTopicsWithRawResponse:
    """The methods of :class:`AsyncKafkaTopicsTopics`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaTopicsTopics) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)


class KafkaTopicsTopics(ApiBaseSync):
    """Kafka topics topics API."""

    @property
    def with_raw_response(self) -> KafkaTopicsTopicsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaTopicsTopicsWithRawResponse(self)

    def list(
        self,
        kafka_service_id: UUID,
        *,
        limit: int | None = None,
        offset: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[KafkaHfTopicResponse]:
        """`GET /api/v1/kafka-services/{kafka_service_id}/topics`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/topics",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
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
        return decode_response(response, list[KafkaHfTopicResponse])

    def create(
        self,
        kafka_service_id: UUID,
        *,
        name: str,
        config: dict[str, str] | None = None,
        partitions: int | None = None,
        replicas: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfTopicResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/topics`.

        :param replicas: Absent = inherit the owning KafkaHFService's `replication_factor`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/topics",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateKafkaHfTopicRequest(
                        config=config,
                        name=name,
                        partitions=partitions,
                        replicas=replicas,
                    ),
                    CreateKafkaHfTopicRequest,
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
        return decode_response(response, KafkaHfTopicResponse)

    def retrieve(
        self,
        kafka_service_id: UUID,
        topic_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfTopicResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "topic_id": encode_path_param(
                        "topic_id", topic_id, "simple", False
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
        return decode_response(response, KafkaHfTopicResponse)

    def delete(
        self,
        kafka_service_id: UUID,
        topic_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "topic_id": encode_path_param(
                        "topic_id", topic_id, "simple", False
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
        topic_id: UUID,
        *,
        config: dict[str, str] | None | Unset = UNSET,
        partitions: int | None | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfTopicResponse:
        """`PATCH /api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}`.

        :param config: Whole-map replace when present (not a deep merge).
        :param replicas: Replication factor of the topic. Omit it to keep the current value; `null` clears it, and the topic follows the cluster's replication factor."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/kafka-services/{kafka_service_id}/topics/{topic_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "topic_id": encode_path_param(
                        "topic_id", topic_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateKafkaHfTopicRequest(
                        config=config,
                        partitions=partitions,
                        replicas=replicas,
                    ),
                    UpdateKafkaHfTopicRequest,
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
        return decode_response(response, KafkaHfTopicResponse)


class KafkaTopicsTopicsWithRawResponse:
    """The methods of :class:`KafkaTopicsTopics`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaTopicsTopics) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
