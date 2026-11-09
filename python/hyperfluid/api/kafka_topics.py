# this file is @generated
"""Kafka topics API."""

from __future__ import annotations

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


class AsyncKafkaTopics(ApiBaseAsync):
    """Kafka topics API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaTopicsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaTopicsWithRawResponse(self)

    async def list_kafka_service_topics(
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
    ) -> list[KafkaHfTopicResponse]:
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

    async def create_kafka_service_topic(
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

        :param replicas: `None` = inherit the owning KafkaHFService's `replication_factor`."""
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

    async def retrieve_kafka_service_topic(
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

    async def delete_kafka_service_topic(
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

    async def update_kafka_service_topic(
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
        :param replicas: Distinguish "field absent" (`None` = keep current value) from "field set to JSON `null`" (`Some(None)` = clear the override, reverting to inheriting the service's replication factor) — mirrors `UpdateKafkaHFServiceRequest`'s `cpu_request`/etc double-Option."""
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


class AsyncKafkaTopicsWithRawResponse:
    """The methods of :class:`AsyncKafkaTopics`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaTopics) -> None:
        self.list_kafka_service_topics = async_to_raw_response_wrapper(
            resource.list_kafka_service_topics
        )
        self.create_kafka_service_topic = async_to_raw_response_wrapper(
            resource.create_kafka_service_topic
        )
        self.retrieve_kafka_service_topic = async_to_raw_response_wrapper(
            resource.retrieve_kafka_service_topic
        )
        self.delete_kafka_service_topic = async_to_raw_response_wrapper(
            resource.delete_kafka_service_topic
        )
        self.update_kafka_service_topic = async_to_raw_response_wrapper(
            resource.update_kafka_service_topic
        )


class KafkaTopics(ApiBaseSync):
    """Kafka topics API."""

    @property
    def with_raw_response(self) -> KafkaTopicsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaTopicsWithRawResponse(self)

    def list_kafka_service_topics(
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
    ) -> list[KafkaHfTopicResponse]:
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

    def create_kafka_service_topic(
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

        :param replicas: `None` = inherit the owning KafkaHFService's `replication_factor`."""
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

    def retrieve_kafka_service_topic(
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

    def delete_kafka_service_topic(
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

    def update_kafka_service_topic(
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
        :param replicas: Distinguish "field absent" (`None` = keep current value) from "field set to JSON `null`" (`Some(None)` = clear the override, reverting to inheriting the service's replication factor) — mirrors `UpdateKafkaHFServiceRequest`'s `cpu_request`/etc double-Option."""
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


class KafkaTopicsWithRawResponse:
    """The methods of :class:`KafkaTopics`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaTopics) -> None:
        self.list_kafka_service_topics = to_raw_response_wrapper(
            resource.list_kafka_service_topics
        )
        self.create_kafka_service_topic = to_raw_response_wrapper(
            resource.create_kafka_service_topic
        )
        self.retrieve_kafka_service_topic = to_raw_response_wrapper(
            resource.retrieve_kafka_service_topic
        )
        self.delete_kafka_service_topic = to_raw_response_wrapper(
            resource.delete_kafka_service_topic
        )
        self.update_kafka_service_topic = to_raw_response_wrapper(
            resource.update_kafka_service_topic
        )
