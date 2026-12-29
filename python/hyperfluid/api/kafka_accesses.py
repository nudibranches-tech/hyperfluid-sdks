# this file is @generated
"""Kafka accesses API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateKafkaHfAccessRequest,
    KafkaGrantDto,
    KafkaHfAccessesPage,
    KafkaHfAccessResponse,
    UpdateKafkaHfAccessRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncKafkaAccessesListKafkaServiceAccessesPage,
    KafkaAccessesListKafkaServiceAccessesPage,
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
        KafkaGrantDtoParam,
    )


class AsyncKafkaAccesses(ApiBaseAsync):
    """Kafka accesses API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaAccessesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaAccessesWithRawResponse(self)

    async def retrieve(
        self,
        access_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfAccessResponse:
        """`GET /api/v1/kafka-accesses/{access_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-accesses/{access_id}",
                path_params={
                    "access_id": encode_path_param(
                        "access_id", access_id, "simple", False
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
        return decode_response(response, KafkaHfAccessResponse)

    async def delete(
        self,
        access_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/kafka-accesses/{access_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/kafka-accesses/{access_id}",
                path_params={
                    "access_id": encode_path_param(
                        "access_id", access_id, "simple", False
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
        access_id: UUID,
        *,
        full_access: bool | None | Unset = UNSET,
        grants: t.Sequence[KafkaGrantDto | KafkaGrantDtoParam] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfAccessResponse:
        """`PATCH /api/v1/kafka-accesses/{access_id}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/kafka-accesses/{access_id}",
                path_params={
                    "access_id": encode_path_param(
                        "access_id", access_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateKafkaHfAccessRequest(
                        full_access=full_access,
                        grants=grants,
                    ),
                    UpdateKafkaHfAccessRequest,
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
        return decode_response(response, KafkaHfAccessResponse)

    def list_kafka_service_accesses(
        self,
        kafka_service_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        client_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        KafkaHfAccessResponse, AsyncKafkaAccessesListKafkaServiceAccessesPage
    ]:
        """`GET /api/v1/kafka-services/{kafka_service_id}/accesses`: the first page, iterate it for every item.

        :param page: Zero-based page (default 0).
        :param limit: Page size, 1 to 200 (default 50).
        :param search: Case-insensitive match on the access name.
        :param client_id: Only the accesses of this client."""

        async def fetch(page_param: int | None) -> KafkaHfAccessesPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/kafka-services/{kafka_service_id}/accesses",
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
                            "client_id": client_id,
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
            return decode_response(response, KafkaHfAccessesPage)

        paging = PagePaging[KafkaHfAccessesPage, KafkaHfAccessResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncKafkaAccessesListKafkaServiceAccessesPage._first(
                fetch, page, paging
            )
        )

    async def create_kafka_service_access(
        self,
        kafka_service_id: UUID,
        *,
        client_id: UUID,
        name: str,
        full_access: bool | None | Unset = UNSET,
        grants: t.Sequence[KafkaGrantDto | KafkaGrantDtoParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfAccessResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/accesses`.

        :param client_id: An application client of this Kafka service.
        :param full_access: Every operation on every non-reserved topic, group and transactional id.
        :param grants: Up to 100 grants. Platform-internal topics and groups are refused.
        :param name: A DNS label of at most 63 characters that does not start with `sys-`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/accesses",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateKafkaHfAccessRequest(
                        client_id=client_id,
                        full_access=full_access,
                        grants=grants,
                        name=name,
                    ),
                    CreateKafkaHfAccessRequest,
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
        return decode_response(response, KafkaHfAccessResponse)


class AsyncKafkaAccessesWithRawResponse:
    """The methods of :class:`AsyncKafkaAccesses`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaAccesses) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.list_kafka_service_accesses = async_to_raw_response_wrapper(
            resource.list_kafka_service_accesses
        )
        self.create_kafka_service_access = async_to_raw_response_wrapper(
            resource.create_kafka_service_access
        )


class KafkaAccesses(ApiBaseSync):
    """Kafka accesses API."""

    @property
    def with_raw_response(self) -> KafkaAccessesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaAccessesWithRawResponse(self)

    def retrieve(
        self,
        access_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfAccessResponse:
        """`GET /api/v1/kafka-accesses/{access_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-accesses/{access_id}",
                path_params={
                    "access_id": encode_path_param(
                        "access_id", access_id, "simple", False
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
        return decode_response(response, KafkaHfAccessResponse)

    def delete(
        self,
        access_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/kafka-accesses/{access_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/kafka-accesses/{access_id}",
                path_params={
                    "access_id": encode_path_param(
                        "access_id", access_id, "simple", False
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
        access_id: UUID,
        *,
        full_access: bool | None | Unset = UNSET,
        grants: t.Sequence[KafkaGrantDto | KafkaGrantDtoParam] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfAccessResponse:
        """`PATCH /api/v1/kafka-accesses/{access_id}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/kafka-accesses/{access_id}",
                path_params={
                    "access_id": encode_path_param(
                        "access_id", access_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateKafkaHfAccessRequest(
                        full_access=full_access,
                        grants=grants,
                    ),
                    UpdateKafkaHfAccessRequest,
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
        return decode_response(response, KafkaHfAccessResponse)

    def list_kafka_service_accesses(
        self,
        kafka_service_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        search: str | None = None,
        client_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaAccessesListKafkaServiceAccessesPage:
        """`GET /api/v1/kafka-services/{kafka_service_id}/accesses`: the first page, iterate it for every item.

        :param page: Zero-based page (default 0).
        :param limit: Page size, 1 to 200 (default 50).
        :param search: Case-insensitive match on the access name.
        :param client_id: Only the accesses of this client."""

        def fetch(page_param: int | None) -> KafkaHfAccessesPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/kafka-services/{kafka_service_id}/accesses",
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
                            "client_id": client_id,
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
            return decode_response(response, KafkaHfAccessesPage)

        paging = PagePaging[KafkaHfAccessesPage, KafkaHfAccessResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return KafkaAccessesListKafkaServiceAccessesPage._first(fetch, page, paging)

    def create_kafka_service_access(
        self,
        kafka_service_id: UUID,
        *,
        client_id: UUID,
        name: str,
        full_access: bool | None | Unset = UNSET,
        grants: t.Sequence[KafkaGrantDto | KafkaGrantDtoParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfAccessResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/accesses`.

        :param client_id: An application client of this Kafka service.
        :param full_access: Every operation on every non-reserved topic, group and transactional id.
        :param grants: Up to 100 grants. Platform-internal topics and groups are refused.
        :param name: A DNS label of at most 63 characters that does not start with `sys-`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/accesses",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateKafkaHfAccessRequest(
                        client_id=client_id,
                        full_access=full_access,
                        grants=grants,
                        name=name,
                    ),
                    CreateKafkaHfAccessRequest,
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
        return decode_response(response, KafkaHfAccessResponse)


class KafkaAccessesWithRawResponse:
    """The methods of :class:`KafkaAccesses`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaAccesses) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.list_kafka_service_accesses = to_raw_response_wrapper(
            resource.list_kafka_service_accesses
        )
        self.create_kafka_service_access = to_raw_response_wrapper(
            resource.create_kafka_service_access
        )
