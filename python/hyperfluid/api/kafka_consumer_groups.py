# this file is @generated
"""Kafka consumer groups API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    KafkaConsumerGroupDetail,
    KafkaConsumerGroupsPage,
    KafkaConsumerGroupSummary,
    KafkaOffsetResetTopic,
    KafkaOffsetTarget,
    ResetKafkaConsumerGroupOffsetsRequest,
    ResetKafkaConsumerGroupOffsetsResponse,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncKafkaConsumerGroupsListKafkaServiceConsumerGroupsPage,
    KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage,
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

if t.TYPE_CHECKING:
    from ..models import (
        KafkaOffsetResetTopicParam,
        KafkaOffsetTargetParam,
    )


class AsyncKafkaConsumerGroups(ApiBaseAsync):
    """Kafka consumer groups API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaConsumerGroupsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaConsumerGroupsWithRawResponse(self)

    def list_kafka_service_consumer_groups(
        self,
        kafka_service_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        KafkaConsumerGroupSummary,
        AsyncKafkaConsumerGroupsListKafkaServiceConsumerGroupsPage,
    ]:
        """`GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups`: the first page, iterate it for every item."""

        async def fetch(page_param: int | None) -> KafkaConsumerGroupsPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/kafka-services/{kafka_service_id}/consumer-groups",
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
            return decode_response(response, KafkaConsumerGroupsPage)

        paging = PagePaging[KafkaConsumerGroupsPage, KafkaConsumerGroupSummary](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncKafkaConsumerGroupsListKafkaServiceConsumerGroupsPage._first(
                fetch, page, paging
            )
        )

    async def retrieve_kafka_service_consumer_group(
        self,
        kafka_service_id: UUID,
        group_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaConsumerGroupDetail:
        """`GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "group_id": group_id,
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
        return decode_response(response, KafkaConsumerGroupDetail)

    async def delete_kafka_service_consumer_group(
        self,
        kafka_service_id: UUID,
        group_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "group_id": group_id,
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

    async def offsets_reset_kafka_service_consumer_group(
        self,
        kafka_service_id: UUID,
        group_id: str,
        *,
        dry_run: bool,
        target: KafkaOffsetTarget | KafkaOffsetTargetParam,
        topics: t.Sequence[KafkaOffsetResetTopic | KafkaOffsetResetTopicParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResetKafkaConsumerGroupOffsetsResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset`.

        :param dry_run: Required: a reset the caller forgot to flag is never run by default."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "group_id": group_id,
                },
                json_body=to_json_value(
                    ResetKafkaConsumerGroupOffsetsRequest(
                        dry_run=dry_run,
                        target=target,
                        topics=topics,
                    ),
                    ResetKafkaConsumerGroupOffsetsRequest,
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
        return decode_response(response, ResetKafkaConsumerGroupOffsetsResponse)


class AsyncKafkaConsumerGroupsWithRawResponse:
    """The methods of :class:`AsyncKafkaConsumerGroups`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaConsumerGroups) -> None:
        self.list_kafka_service_consumer_groups = async_to_raw_response_wrapper(
            resource.list_kafka_service_consumer_groups
        )
        self.retrieve_kafka_service_consumer_group = async_to_raw_response_wrapper(
            resource.retrieve_kafka_service_consumer_group
        )
        self.delete_kafka_service_consumer_group = async_to_raw_response_wrapper(
            resource.delete_kafka_service_consumer_group
        )
        self.offsets_reset_kafka_service_consumer_group = async_to_raw_response_wrapper(
            resource.offsets_reset_kafka_service_consumer_group
        )


class KafkaConsumerGroups(ApiBaseSync):
    """Kafka consumer groups API."""

    @property
    def with_raw_response(self) -> KafkaConsumerGroupsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaConsumerGroupsWithRawResponse(self)

    def list_kafka_service_consumer_groups(
        self,
        kafka_service_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage:
        """`GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups`: the first page, iterate it for every item."""

        def fetch(page_param: int | None) -> KafkaConsumerGroupsPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/kafka-services/{kafka_service_id}/consumer-groups",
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
            return decode_response(response, KafkaConsumerGroupsPage)

        paging = PagePaging[KafkaConsumerGroupsPage, KafkaConsumerGroupSummary](
            items=lambda body: body.data,
            first_page=0,
        )
        return KafkaConsumerGroupsListKafkaServiceConsumerGroupsPage._first(
            fetch, page, paging
        )

    def retrieve_kafka_service_consumer_group(
        self,
        kafka_service_id: UUID,
        group_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaConsumerGroupDetail:
        """`GET /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "group_id": group_id,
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
        return decode_response(response, KafkaConsumerGroupDetail)

    def delete_kafka_service_consumer_group(
        self,
        kafka_service_id: UUID,
        group_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "group_id": group_id,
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

    def offsets_reset_kafka_service_consumer_group(
        self,
        kafka_service_id: UUID,
        group_id: str,
        *,
        dry_run: bool,
        target: KafkaOffsetTarget | KafkaOffsetTargetParam,
        topics: t.Sequence[KafkaOffsetResetTopic | KafkaOffsetResetTopicParam],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ResetKafkaConsumerGroupOffsetsResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset`.

        :param dry_run: Required: a reset the caller forgot to flag is never run by default."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/consumer-groups/{group_id}/offsets/reset",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                    "group_id": group_id,
                },
                json_body=to_json_value(
                    ResetKafkaConsumerGroupOffsetsRequest(
                        dry_run=dry_run,
                        target=target,
                        topics=topics,
                    ),
                    ResetKafkaConsumerGroupOffsetsRequest,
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
        return decode_response(response, ResetKafkaConsumerGroupOffsetsResponse)


class KafkaConsumerGroupsWithRawResponse:
    """The methods of :class:`KafkaConsumerGroups`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaConsumerGroups) -> None:
        self.list_kafka_service_consumer_groups = to_raw_response_wrapper(
            resource.list_kafka_service_consumer_groups
        )
        self.retrieve_kafka_service_consumer_group = to_raw_response_wrapper(
            resource.retrieve_kafka_service_consumer_group
        )
        self.delete_kafka_service_consumer_group = to_raw_response_wrapper(
            resource.delete_kafka_service_consumer_group
        )
        self.offsets_reset_kafka_service_consumer_group = to_raw_response_wrapper(
            resource.offsets_reset_kafka_service_consumer_group
        )
