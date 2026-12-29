# this file is @generated
"""Kafka messages API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    KafkaDecodeMode,
    KafkaDecodeModeLiteral,
    KafkaHeaderInput,
    KafkaMessage,
    KafkaMessagesPage,
    KafkaReadFrom,
    KafkaReadFromLiteral,
    KafkaValueEncoding,
    KafkaValueEncodingLiteral,
    ProduceKafkaMessageRequest,
    ProduceKafkaMessageResponse,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncKafkaMessagesListKafkaServiceLiveTopicMessagesPage,
    KafkaMessagesListKafkaServiceLiveTopicMessagesPage,
)
from ._pagination import (
    AsyncPaginator,
    OffsetPaging,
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

if t.TYPE_CHECKING:
    from ..models import (
        KafkaHeaderInputParam,
    )


class AsyncKafkaMessages(ApiBaseAsync):
    """Kafka messages API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaMessagesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaMessagesWithRawResponse(self)

    def list_kafka_service_live_topic_messages(
        self,
        kafka_service_id: UUID,
        topic_name: str,
        *,
        from_: KafkaReadFrom | KafkaReadFromLiteral,
        partition: int | None = None,
        offset: int | None = None,
        timestamp_ms: int | None = None,
        limit: int | None = None,
        max_bytes: int | None = None,
        decode: KafkaDecodeMode | KafkaDecodeModeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        KafkaMessage, AsyncKafkaMessagesListKafkaServiceLiveTopicMessagesPage
    ]:
        """Reads records of a topic without joining a consumer group and without committing.

        :param partition: One partition; absent reads every partition.
        :param offset: With `from=offset`.
        :param timestamp_ms: With `from=timestamp`, in milliseconds since the Unix epoch.
        :param limit: Most messages returned: 50 by default, at most 500.
        :param max_bytes: Most bytes returned: 1 MiB by default, at most 4 MiB.
        :param decode: Defaults to `auto`."""

        async def fetch(page_param: int | None) -> KafkaMessagesPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/messages",
                    path_params={
                        "kafka_service_id": encode_path_param(
                            "kafka_service_id", kafka_service_id, "simple", False
                        ),
                        "topic_name": topic_name,
                    },
                    query_params=serialize_query_params(
                        {
                            "partition": partition,
                            "from": from_,
                            "offset": page_param,
                            "timestamp_ms": timestamp_ms,
                            "limit": limit,
                            "max_bytes": max_bytes,
                            "decode": decode,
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
            return decode_response(response, KafkaMessagesPage)

        paging = OffsetPaging[KafkaMessagesPage, KafkaMessage](
            items=lambda body: body.messages,
        )
        return AsyncPaginator(
            lambda: AsyncKafkaMessagesListKafkaServiceLiveTopicMessagesPage._first(
                fetch, offset, paging
            )
        )

    async def create_kafka_service_live_topic_message(
        self,
        kafka_service_id: UUID,
        topic_name: str,
        *,
        value: str,
        value_encoding: KafkaValueEncoding | KafkaValueEncodingLiteral,
        headers: t.Sequence[KafkaHeaderInput | KafkaHeaderInputParam] | None = None,
        key: str | None | Unset = UNSET,
        partition: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProduceKafkaMessageResponse:
        """Produces one test record to a topic.

        :param key: Produced as UTF-8.
        :param partition: Absent: the broker's partitioner picks.
        :param value: At most 1 MiB once decoded."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/messages",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "topic_name": topic_name,
                },
                json_body=to_json_value(
                    ProduceKafkaMessageRequest(
                        headers=headers,
                        key=key,
                        partition=partition,
                        value=value,
                        value_encoding=value_encoding,
                    ),
                    ProduceKafkaMessageRequest,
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
        return decode_response(response, ProduceKafkaMessageResponse)


class AsyncKafkaMessagesWithRawResponse:
    """The methods of :class:`AsyncKafkaMessages`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaMessages) -> None:
        self.list_kafka_service_live_topic_messages = async_to_raw_response_wrapper(
            resource.list_kafka_service_live_topic_messages
        )
        self.create_kafka_service_live_topic_message = async_to_raw_response_wrapper(
            resource.create_kafka_service_live_topic_message
        )


class KafkaMessages(ApiBaseSync):
    """Kafka messages API."""

    @property
    def with_raw_response(self) -> KafkaMessagesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaMessagesWithRawResponse(self)

    def list_kafka_service_live_topic_messages(
        self,
        kafka_service_id: UUID,
        topic_name: str,
        *,
        from_: KafkaReadFrom | KafkaReadFromLiteral,
        partition: int | None = None,
        offset: int | None = None,
        timestamp_ms: int | None = None,
        limit: int | None = None,
        max_bytes: int | None = None,
        decode: KafkaDecodeMode | KafkaDecodeModeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaMessagesListKafkaServiceLiveTopicMessagesPage:
        """Reads records of a topic without joining a consumer group and without committing.

        :param partition: One partition; absent reads every partition.
        :param offset: With `from=offset`.
        :param timestamp_ms: With `from=timestamp`, in milliseconds since the Unix epoch.
        :param limit: Most messages returned: 50 by default, at most 500.
        :param max_bytes: Most bytes returned: 1 MiB by default, at most 4 MiB.
        :param decode: Defaults to `auto`."""

        def fetch(page_param: int | None) -> KafkaMessagesPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/messages",
                    path_params={
                        "kafka_service_id": encode_path_param(
                            "kafka_service_id", kafka_service_id, "simple", False
                        ),
                        "topic_name": topic_name,
                    },
                    query_params=serialize_query_params(
                        {
                            "partition": partition,
                            "from": from_,
                            "offset": page_param,
                            "timestamp_ms": timestamp_ms,
                            "limit": limit,
                            "max_bytes": max_bytes,
                            "decode": decode,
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
            return decode_response(response, KafkaMessagesPage)

        paging = OffsetPaging[KafkaMessagesPage, KafkaMessage](
            items=lambda body: body.messages,
        )
        return KafkaMessagesListKafkaServiceLiveTopicMessagesPage._first(
            fetch, offset, paging
        )

    def create_kafka_service_live_topic_message(
        self,
        kafka_service_id: UUID,
        topic_name: str,
        *,
        value: str,
        value_encoding: KafkaValueEncoding | KafkaValueEncodingLiteral,
        headers: t.Sequence[KafkaHeaderInput | KafkaHeaderInputParam] | None = None,
        key: str | None | Unset = UNSET,
        partition: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ProduceKafkaMessageResponse:
        """Produces one test record to a topic.

        :param key: Produced as UTF-8.
        :param partition: Absent: the broker's partitioner picks.
        :param value: At most 1 MiB once decoded."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/messages",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "topic_name": topic_name,
                },
                json_body=to_json_value(
                    ProduceKafkaMessageRequest(
                        headers=headers,
                        key=key,
                        partition=partition,
                        value=value,
                        value_encoding=value_encoding,
                    ),
                    ProduceKafkaMessageRequest,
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
        return decode_response(response, ProduceKafkaMessageResponse)


class KafkaMessagesWithRawResponse:
    """The methods of :class:`KafkaMessages`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaMessages) -> None:
        self.list_kafka_service_live_topic_messages = to_raw_response_wrapper(
            resource.list_kafka_service_live_topic_messages
        )
        self.create_kafka_service_live_topic_message = to_raw_response_wrapper(
            resource.create_kafka_service_live_topic_message
        )
