# this file is @generated
"""Kafka schemas API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    KafkaTopicSchemasResponse,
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
from .kafka_schemas_schemas import (
    AsyncKafkaSchemasSchemas,
    AsyncKafkaSchemasSchemasWithRawResponse,
    KafkaSchemasSchemas,
    KafkaSchemasSchemasWithRawResponse,
)


class AsyncKafkaSchemas(ApiBaseAsync):
    """Kafka schemas API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaSchemasWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaSchemasWithRawResponse(self)

    @functools.cached_property
    def schemas(self) -> AsyncKafkaSchemasSchemas:
        """The schemas API."""
        return AsyncKafkaSchemasSchemas(self._cfg, self._httpx_client)

    async def list_kafka_service_live_topic_schemas(
        self,
        kafka_service_id: UUID,
        topic_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaTopicSchemasResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "topic_name": topic_name,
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
        return decode_response(response, KafkaTopicSchemasResponse)


class AsyncKafkaSchemasWithRawResponse:
    """The methods of :class:`AsyncKafkaSchemas`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaSchemas) -> None:
        self._resource = resource
        self.list_kafka_service_live_topic_schemas = async_to_raw_response_wrapper(
            resource.list_kafka_service_live_topic_schemas
        )

    @property
    def schemas(self) -> AsyncKafkaSchemasSchemasWithRawResponse:
        """The schemas API."""
        return AsyncKafkaSchemasSchemasWithRawResponse(self._resource.schemas)


class KafkaSchemas(ApiBaseSync):
    """Kafka schemas API."""

    @property
    def with_raw_response(self) -> KafkaSchemasWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaSchemasWithRawResponse(self)

    @functools.cached_property
    def schemas(self) -> KafkaSchemasSchemas:
        """The schemas API."""
        return KafkaSchemasSchemas(self._cfg, self._httpx_client)

    def list_kafka_service_live_topic_schemas(
        self,
        kafka_service_id: UUID,
        topic_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaTopicSchemasResponse:
        """`GET /api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/schemas",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "topic_name": topic_name,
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
        return decode_response(response, KafkaTopicSchemasResponse)


class KafkaSchemasWithRawResponse:
    """The methods of :class:`KafkaSchemas`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaSchemas) -> None:
        self._resource = resource
        self.list_kafka_service_live_topic_schemas = to_raw_response_wrapper(
            resource.list_kafka_service_live_topic_schemas
        )

    @property
    def schemas(self) -> KafkaSchemasSchemasWithRawResponse:
        """The schemas API."""
        return KafkaSchemasSchemasWithRawResponse(self._resource.schemas)
