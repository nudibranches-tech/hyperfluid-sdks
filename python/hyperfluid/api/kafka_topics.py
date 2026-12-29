# this file is @generated
"""Kafka topics API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    KafkaBrokerOverview,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)
from .kafka_topics_live_topics import (
    AsyncKafkaTopicsLiveTopics,
    AsyncKafkaTopicsLiveTopicsWithRawResponse,
    KafkaTopicsLiveTopics,
    KafkaTopicsLiveTopicsWithRawResponse,
)
from .kafka_topics_topics import (
    AsyncKafkaTopicsTopics,
    AsyncKafkaTopicsTopicsWithRawResponse,
    KafkaTopicsTopics,
    KafkaTopicsTopicsWithRawResponse,
)


class AsyncKafkaTopics(ApiBaseAsync):
    """Kafka topics API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaTopicsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaTopicsWithRawResponse(self)

    @functools.cached_property
    def live_topics(self) -> AsyncKafkaTopicsLiveTopics:
        """The live topics API."""
        return AsyncKafkaTopicsLiveTopics(self._cfg, self._httpx_client)

    @functools.cached_property
    def topics(self) -> AsyncKafkaTopicsTopics:
        """The topics API."""
        return AsyncKafkaTopicsTopics(self._cfg, self._httpx_client)

    async def retrieve_kafka_service_broker(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaBrokerOverview:
        """The cluster as the broker reports it. A broker that is stopped or sleeping answers 200 with
        `reachability` set and the console's own counts."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/broker",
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
        return decode_response(response, KafkaBrokerOverview)


class AsyncKafkaTopicsWithRawResponse:
    """The methods of :class:`AsyncKafkaTopics`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaTopics) -> None:
        self._resource = resource
        self.retrieve_kafka_service_broker = async_to_raw_response_wrapper(
            resource.retrieve_kafka_service_broker
        )

    @property
    def live_topics(self) -> AsyncKafkaTopicsLiveTopicsWithRawResponse:
        """The live topics API."""
        return AsyncKafkaTopicsLiveTopicsWithRawResponse(self._resource.live_topics)

    @property
    def topics(self) -> AsyncKafkaTopicsTopicsWithRawResponse:
        """The topics API."""
        return AsyncKafkaTopicsTopicsWithRawResponse(self._resource.topics)


class KafkaTopics(ApiBaseSync):
    """Kafka topics API."""

    @property
    def with_raw_response(self) -> KafkaTopicsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaTopicsWithRawResponse(self)

    @functools.cached_property
    def live_topics(self) -> KafkaTopicsLiveTopics:
        """The live topics API."""
        return KafkaTopicsLiveTopics(self._cfg, self._httpx_client)

    @functools.cached_property
    def topics(self) -> KafkaTopicsTopics:
        """The topics API."""
        return KafkaTopicsTopics(self._cfg, self._httpx_client)

    def retrieve_kafka_service_broker(
        self,
        kafka_service_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaBrokerOverview:
        """The cluster as the broker reports it. A broker that is stopped or sleeping answers 200 with
        `reachability` set and the console's own counts."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/broker",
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
        return decode_response(response, KafkaBrokerOverview)


class KafkaTopicsWithRawResponse:
    """The methods of :class:`KafkaTopics`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaTopics) -> None:
        self._resource = resource
        self.retrieve_kafka_service_broker = to_raw_response_wrapper(
            resource.retrieve_kafka_service_broker
        )

    @property
    def live_topics(self) -> KafkaTopicsLiveTopicsWithRawResponse:
        """The live topics API."""
        return KafkaTopicsLiveTopicsWithRawResponse(self._resource.live_topics)

    @property
    def topics(self) -> KafkaTopicsTopicsWithRawResponse:
        """The topics API."""
        return KafkaTopicsTopicsWithRawResponse(self._resource.topics)
