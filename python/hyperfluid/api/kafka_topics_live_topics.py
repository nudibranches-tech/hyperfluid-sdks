# this file is @generated
"""Kafka topics live topics API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    KafkaHfTopicResponse,
    KafkaLiveTopic,
    KafkaLiveTopicsPage,
    KafkaTopicConfigsResponse,
)
from ..serialization import UNSET, Unset
from ._pages import (
    AsyncKafkaTopicsLiveTopicsListPage,
    KafkaTopicsLiveTopicsListPage,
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


class AsyncKafkaTopicsLiveTopics(ApiBaseAsync):
    """Kafka topics live topics API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaTopicsLiveTopicsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaTopicsLiveTopicsWithRawResponse(self)

    def list(
        self,
        kafka_service_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        include_internal: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[KafkaLiveTopic, AsyncKafkaTopicsLiveTopicsListPage]:
        """The topics on the broker merged with the console's records, with their drift. Reserved
        topics are listed only with `include_internal`. A broker that is stopped or sleeping gives
        the console's rows only, `drift: unknown`.

        :param include_internal: Lists the platform's reserved topics too (always `internal: true`)."""

        async def fetch(page_param: int | None) -> KafkaLiveTopicsPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/kafka-services/{kafka_service_id}/live-topics",
                    path_params={
                        "kafka_service_id": encode_path_param(
                            "kafka_service_id", kafka_service_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "search": search,
                            "include_internal": include_internal,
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
            return decode_response(response, KafkaLiveTopicsPage)

        paging = PagePaging[KafkaLiveTopicsPage, KafkaLiveTopic](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncKafkaTopicsLiveTopicsListPage._first(fetch, page, paging)
        )

    async def adopt(
        self,
        kafka_service_id: UUID,
        topic_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfTopicResponse:
        """Puts an unmanaged topic of the broker under management, with the partitions, replication
        factor and dynamic configs it has now. The topic is never reverted and never deleted with
        its record (`deletionPolicy: unmanage`)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/adopt",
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
        return decode_response(response, KafkaHfTopicResponse)

    async def list_configs(
        self,
        kafka_service_id: UUID,
        topic_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaTopicConfigsResponse:
        """Every config of a live topic, defaults included. Sensitive values are never returned."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/configs",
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
        return decode_response(response, KafkaTopicConfigsResponse)


class AsyncKafkaTopicsLiveTopicsWithRawResponse:
    """The methods of :class:`AsyncKafkaTopicsLiveTopics`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaTopicsLiveTopics) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.adopt = async_to_raw_response_wrapper(resource.adopt)
        self.list_configs = async_to_raw_response_wrapper(resource.list_configs)


class KafkaTopicsLiveTopics(ApiBaseSync):
    """Kafka topics live topics API."""

    @property
    def with_raw_response(self) -> KafkaTopicsLiveTopicsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaTopicsLiveTopicsWithRawResponse(self)

    def list(
        self,
        kafka_service_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        include_internal: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaTopicsLiveTopicsListPage:
        """The topics on the broker merged with the console's records, with their drift. Reserved
        topics are listed only with `include_internal`. A broker that is stopped or sleeping gives
        the console's rows only, `drift: unknown`.

        :param include_internal: Lists the platform's reserved topics too (always `internal: true`)."""

        def fetch(page_param: int | None) -> KafkaLiveTopicsPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/kafka-services/{kafka_service_id}/live-topics",
                    path_params={
                        "kafka_service_id": encode_path_param(
                            "kafka_service_id", kafka_service_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "page": page_param,
                            "limit": limit,
                            "search": search,
                            "include_internal": include_internal,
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
            return decode_response(response, KafkaLiveTopicsPage)

        paging = PagePaging[KafkaLiveTopicsPage, KafkaLiveTopic](
            items=lambda body: body.data,
            first_page=0,
        )
        return KafkaTopicsLiveTopicsListPage._first(fetch, page, paging)

    def adopt(
        self,
        kafka_service_id: UUID,
        topic_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfTopicResponse:
        """Puts an unmanaged topic of the broker under management, with the partitions, replication
        factor and dynamic configs it has now. The topic is never reverted and never deleted with
        its record (`deletionPolicy: unmanage`)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/adopt",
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
        return decode_response(response, KafkaHfTopicResponse)

    def list_configs(
        self,
        kafka_service_id: UUID,
        topic_name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaTopicConfigsResponse:
        """Every config of a live topic, defaults included. Sensitive values are never returned."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/live-topics/{topic_name}/configs",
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
        return decode_response(response, KafkaTopicConfigsResponse)


class KafkaTopicsLiveTopicsWithRawResponse:
    """The methods of :class:`KafkaTopicsLiveTopics`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaTopicsLiveTopics) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.adopt = to_raw_response_wrapper(resource.adopt)
        self.list_configs = to_raw_response_wrapper(resource.list_configs)
