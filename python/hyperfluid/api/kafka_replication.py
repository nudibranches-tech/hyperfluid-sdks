# this file is @generated
"""Kafka replication API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateKafkaHfReplicationRequest,
    KafkaHfReplicationResponse,
    KafkaHfReplicationsPage,
    UpdateKafkaHfReplicationRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncKafkaReplicationListPage,
    KafkaReplicationListPage,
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
    pass


class AsyncKafkaReplication(ApiBaseAsync):
    """Kafka replication API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaReplicationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaReplicationWithRawResponse(self)

    async def retrieve(
        self,
        replication_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfReplicationResponse:
        """`GET /api/v1/kafka-replications/{replication_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-replications/{replication_id}",
                path_params={
                    "replication_id": encode_path_param(
                        "replication_id", replication_id, "simple", False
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
        return decode_response(response, KafkaHfReplicationResponse)

    async def delete(
        self,
        replication_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/kafka-replications/{replication_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/kafka-replications/{replication_id}",
                path_params={
                    "replication_id": encode_path_param(
                        "replication_id", replication_id, "simple", False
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
        replication_id: UUID,
        *,
        groups_pattern: str | None | Unset = UNSET,
        replication_factor: int | None | Unset = UNSET,
        sync_group_offsets: bool | None | Unset = UNSET,
        topics_exclude_pattern: str | None | Unset = UNSET,
        topics_pattern: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfReplicationResponse:
        """`PATCH /api/v1/kafka-replications/{replication_id}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/kafka-replications/{replication_id}",
                path_params={
                    "replication_id": encode_path_param(
                        "replication_id", replication_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateKafkaHfReplicationRequest(
                        groups_pattern=groups_pattern,
                        replication_factor=replication_factor,
                        sync_group_offsets=sync_group_offsets,
                        topics_exclude_pattern=topics_exclude_pattern,
                        topics_pattern=topics_pattern,
                    ),
                    UpdateKafkaHfReplicationRequest,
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
        return decode_response(response, KafkaHfReplicationResponse)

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
    ) -> AsyncPaginator[KafkaHfReplicationResponse, AsyncKafkaReplicationListPage]:
        """`GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications`: the first page, iterate it for every item.

        :param page: Zero-based page (default 0).
        :param limit: Page size, 1 to 200 (default 50).
        :param search: Case-insensitive match on the replication name."""

        async def fetch(page_param: int | None) -> KafkaHfReplicationsPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications",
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
            return decode_response(response, KafkaHfReplicationsPage)

        paging = PagePaging[KafkaHfReplicationsPage, KafkaHfReplicationResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncKafkaReplicationListPage._first(fetch, page, paging)
        )

    async def create(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        source_kafka_service_id: UUID,
        target_kafka_service_id: UUID,
        topics_pattern: str,
        groups_pattern: str | None | Unset = UNSET,
        replication_factor: int | None | Unset = UNSET,
        sync_group_offsets: bool | None | Unset = UNSET,
        topics_exclude_pattern: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfReplicationResponse:
        """`POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications`.

        :param groups_pattern: The consumer groups to replicate, in the grammar of `topics_pattern`. Absent: none.
        :param name: A DNS label of at most 63 characters, unique in the environment.
        :param replication_factor: 1 to 10. Absent: the target's effective replication factor.
        :param source_kafka_service_id: The cluster to replicate from: of the same organization, in this environment or another (then the caller needs `kafka_hf_topic:read_messages` and `kafka_hf_access:create` on it). In `grants` authorization mode.
        :param sync_group_offsets: Absent: true.
        :param target_kafka_service_id: The cluster to replicate into: in this environment, in `grants` authorization mode.
        :param topics_exclude_pattern: A regular expression of topics to leave out; the platform's internal topics are always left out.
        :param topics_pattern: `|`-separated terms, each a name of letters, digits, `.`, `_` and `-`, optionally followed by `.*` (a prefix). Anything else is a 422 `KAFKA_REPLICATION_PATTERN_UNSUPPORTED`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateKafkaHfReplicationRequest(
                        groups_pattern=groups_pattern,
                        name=name,
                        replication_factor=replication_factor,
                        source_kafka_service_id=source_kafka_service_id,
                        sync_group_offsets=sync_group_offsets,
                        target_kafka_service_id=target_kafka_service_id,
                        topics_exclude_pattern=topics_exclude_pattern,
                        topics_pattern=topics_pattern,
                    ),
                    CreateKafkaHfReplicationRequest,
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
        return decode_response(response, KafkaHfReplicationResponse)


class AsyncKafkaReplicationWithRawResponse:
    """The methods of :class:`AsyncKafkaReplication`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaReplication) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)


class KafkaReplication(ApiBaseSync):
    """Kafka replication API."""

    @property
    def with_raw_response(self) -> KafkaReplicationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaReplicationWithRawResponse(self)

    def retrieve(
        self,
        replication_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfReplicationResponse:
        """`GET /api/v1/kafka-replications/{replication_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-replications/{replication_id}",
                path_params={
                    "replication_id": encode_path_param(
                        "replication_id", replication_id, "simple", False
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
        return decode_response(response, KafkaHfReplicationResponse)

    def delete(
        self,
        replication_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/kafka-replications/{replication_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/kafka-replications/{replication_id}",
                path_params={
                    "replication_id": encode_path_param(
                        "replication_id", replication_id, "simple", False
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
        replication_id: UUID,
        *,
        groups_pattern: str | None | Unset = UNSET,
        replication_factor: int | None | Unset = UNSET,
        sync_group_offsets: bool | None | Unset = UNSET,
        topics_exclude_pattern: str | None | Unset = UNSET,
        topics_pattern: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfReplicationResponse:
        """`PATCH /api/v1/kafka-replications/{replication_id}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/kafka-replications/{replication_id}",
                path_params={
                    "replication_id": encode_path_param(
                        "replication_id", replication_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateKafkaHfReplicationRequest(
                        groups_pattern=groups_pattern,
                        replication_factor=replication_factor,
                        sync_group_offsets=sync_group_offsets,
                        topics_exclude_pattern=topics_exclude_pattern,
                        topics_pattern=topics_pattern,
                    ),
                    UpdateKafkaHfReplicationRequest,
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
        return decode_response(response, KafkaHfReplicationResponse)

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
    ) -> KafkaReplicationListPage:
        """`GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications`: the first page, iterate it for every item.

        :param page: Zero-based page (default 0).
        :param limit: Page size, 1 to 200 (default 50).
        :param search: Case-insensitive match on the replication name."""

        def fetch(page_param: int | None) -> KafkaHfReplicationsPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications",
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
            return decode_response(response, KafkaHfReplicationsPage)

        paging = PagePaging[KafkaHfReplicationsPage, KafkaHfReplicationResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return KafkaReplicationListPage._first(fetch, page, paging)

    def create(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        source_kafka_service_id: UUID,
        target_kafka_service_id: UUID,
        topics_pattern: str,
        groups_pattern: str | None | Unset = UNSET,
        replication_factor: int | None | Unset = UNSET,
        sync_group_offsets: bool | None | Unset = UNSET,
        topics_exclude_pattern: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfReplicationResponse:
        """`POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications`.

        :param groups_pattern: The consumer groups to replicate, in the grammar of `topics_pattern`. Absent: none.
        :param name: A DNS label of at most 63 characters, unique in the environment.
        :param replication_factor: 1 to 10. Absent: the target's effective replication factor.
        :param source_kafka_service_id: The cluster to replicate from: of the same organization, in this environment or another (then the caller needs `kafka_hf_topic:read_messages` and `kafka_hf_access:create` on it). In `grants` authorization mode.
        :param sync_group_offsets: Absent: true.
        :param target_kafka_service_id: The cluster to replicate into: in this environment, in `grants` authorization mode.
        :param topics_exclude_pattern: A regular expression of topics to leave out; the platform's internal topics are always left out.
        :param topics_pattern: `|`-separated terms, each a name of letters, digits, `.`, `_` and `-`, optionally followed by `.*` (a prefix). Anything else is a 422 `KAFKA_REPLICATION_PATTERN_UNSUPPORTED`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/kafka-replications",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateKafkaHfReplicationRequest(
                        groups_pattern=groups_pattern,
                        name=name,
                        replication_factor=replication_factor,
                        source_kafka_service_id=source_kafka_service_id,
                        sync_group_offsets=sync_group_offsets,
                        target_kafka_service_id=target_kafka_service_id,
                        topics_exclude_pattern=topics_exclude_pattern,
                        topics_pattern=topics_pattern,
                    ),
                    CreateKafkaHfReplicationRequest,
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
        return decode_response(response, KafkaHfReplicationResponse)


class KafkaReplicationWithRawResponse:
    """The methods of :class:`KafkaReplication`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaReplication) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
