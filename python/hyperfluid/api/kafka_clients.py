# this file is @generated
"""Kafka clients API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateKafkaHfClientRequest,
    KafkaClientConnectionInfo,
    KafkaClientQuotasDto,
    KafkaHfClientResponse,
    KafkaHfClientsPage,
    KafkaRegistryAccessDto,
    KafkaRegistryAccessDtoLiteral,
    UpdateKafkaHfClientRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncKafkaClientsListKafkaServiceClientsPage,
    KafkaClientsListKafkaServiceClientsPage,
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
from .kafka_clients_secret import (
    AsyncKafkaClientsSecret,
    AsyncKafkaClientsSecretWithRawResponse,
    KafkaClientsSecret,
    KafkaClientsSecretWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        KafkaClientQuotasDtoParam,
    )


class AsyncKafkaClients(ApiBaseAsync):
    """Kafka clients API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncKafkaClientsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncKafkaClientsWithRawResponse(self)

    @functools.cached_property
    def secret(self) -> AsyncKafkaClientsSecret:
        """The secret API."""
        return AsyncKafkaClientsSecret(self._cfg, self._httpx_client)

    async def retrieve(
        self,
        client_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfClientResponse:
        """`GET /api/v1/kafka-clients/{client_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-clients/{client_id}",
                path_params={
                    "client_id": encode_path_param(
                        "client_id", client_id, "simple", False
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
        return decode_response(response, KafkaHfClientResponse)

    async def delete(
        self,
        client_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/kafka-clients/{client_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/kafka-clients/{client_id}",
                path_params={
                    "client_id": encode_path_param(
                        "client_id", client_id, "simple", False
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
        client_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        quotas: KafkaClientQuotasDto | KafkaClientQuotasDtoParam | None | Unset = UNSET,
        registry_access: KafkaRegistryAccessDto
        | KafkaRegistryAccessDtoLiteral
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfClientResponse:
        """`PATCH /api/v1/kafka-clients/{client_id}`."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/kafka-clients/{client_id}",
                path_params={
                    "client_id": encode_path_param(
                        "client_id", client_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateKafkaHfClientRequest(
                        description=description,
                        quotas=quotas,
                        registry_access=registry_access,
                    ),
                    UpdateKafkaHfClientRequest,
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
        return decode_response(response, KafkaHfClientResponse)

    async def retrieve_connection_info(
        self,
        client_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaClientConnectionInfo:
        """`GET /api/v1/kafka-clients/{client_id}/connection-info`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-clients/{client_id}/connection-info",
                path_params={
                    "client_id": encode_path_param(
                        "client_id", client_id, "simple", False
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
        return decode_response(response, KafkaClientConnectionInfo)

    def list_kafka_service_clients(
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
        KafkaHfClientResponse, AsyncKafkaClientsListKafkaServiceClientsPage
    ]:
        """`GET /api/v1/kafka-services/{kafka_service_id}/clients`: the first page, iterate it for every item.

        :param page: Zero-based page (default 0).
        :param limit: Page size, 1 to 200 (default 50).
        :param search: Case-insensitive match on the client name."""

        async def fetch(page_param: int | None) -> KafkaHfClientsPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/kafka-services/{kafka_service_id}/clients",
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
            return decode_response(response, KafkaHfClientsPage)

        paging = PagePaging[KafkaHfClientsPage, KafkaHfClientResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncKafkaClientsListKafkaServiceClientsPage._first(
                fetch, page, paging
            )
        )

    async def create_kafka_service_client(
        self,
        kafka_service_id: UUID,
        *,
        name: str,
        description: str | None | Unset = UNSET,
        quotas: KafkaClientQuotasDto | KafkaClientQuotasDtoParam | None | Unset = UNSET,
        registry_access: KafkaRegistryAccessDto
        | KafkaRegistryAccessDtoLiteral
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfClientResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/clients`.

        :param name: A DNS label of at most 40 characters that does not start with `hf-`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/clients",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateKafkaHfClientRequest(
                        description=description,
                        name=name,
                        quotas=quotas,
                        registry_access=registry_access,
                    ),
                    CreateKafkaHfClientRequest,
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
        return decode_response(response, KafkaHfClientResponse)


class AsyncKafkaClientsWithRawResponse:
    """The methods of :class:`AsyncKafkaClients`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncKafkaClients) -> None:
        self._resource = resource
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.retrieve_connection_info = async_to_raw_response_wrapper(
            resource.retrieve_connection_info
        )
        self.list_kafka_service_clients = async_to_raw_response_wrapper(
            resource.list_kafka_service_clients
        )
        self.create_kafka_service_client = async_to_raw_response_wrapper(
            resource.create_kafka_service_client
        )

    @property
    def secret(self) -> AsyncKafkaClientsSecretWithRawResponse:
        """The secret API."""
        return AsyncKafkaClientsSecretWithRawResponse(self._resource.secret)


class KafkaClients(ApiBaseSync):
    """Kafka clients API."""

    @property
    def with_raw_response(self) -> KafkaClientsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return KafkaClientsWithRawResponse(self)

    @functools.cached_property
    def secret(self) -> KafkaClientsSecret:
        """The secret API."""
        return KafkaClientsSecret(self._cfg, self._httpx_client)

    def retrieve(
        self,
        client_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfClientResponse:
        """`GET /api/v1/kafka-clients/{client_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-clients/{client_id}",
                path_params={
                    "client_id": encode_path_param(
                        "client_id", client_id, "simple", False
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
        return decode_response(response, KafkaHfClientResponse)

    def delete(
        self,
        client_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/kafka-clients/{client_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/kafka-clients/{client_id}",
                path_params={
                    "client_id": encode_path_param(
                        "client_id", client_id, "simple", False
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
        client_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        quotas: KafkaClientQuotasDto | KafkaClientQuotasDtoParam | None | Unset = UNSET,
        registry_access: KafkaRegistryAccessDto
        | KafkaRegistryAccessDtoLiteral
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfClientResponse:
        """`PATCH /api/v1/kafka-clients/{client_id}`."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/kafka-clients/{client_id}",
                path_params={
                    "client_id": encode_path_param(
                        "client_id", client_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateKafkaHfClientRequest(
                        description=description,
                        quotas=quotas,
                        registry_access=registry_access,
                    ),
                    UpdateKafkaHfClientRequest,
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
        return decode_response(response, KafkaHfClientResponse)

    def retrieve_connection_info(
        self,
        client_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaClientConnectionInfo:
        """`GET /api/v1/kafka-clients/{client_id}/connection-info`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/kafka-clients/{client_id}/connection-info",
                path_params={
                    "client_id": encode_path_param(
                        "client_id", client_id, "simple", False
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
        return decode_response(response, KafkaClientConnectionInfo)

    def list_kafka_service_clients(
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
    ) -> KafkaClientsListKafkaServiceClientsPage:
        """`GET /api/v1/kafka-services/{kafka_service_id}/clients`: the first page, iterate it for every item.

        :param page: Zero-based page (default 0).
        :param limit: Page size, 1 to 200 (default 50).
        :param search: Case-insensitive match on the client name."""

        def fetch(page_param: int | None) -> KafkaHfClientsPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/kafka-services/{kafka_service_id}/clients",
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
            return decode_response(response, KafkaHfClientsPage)

        paging = PagePaging[KafkaHfClientsPage, KafkaHfClientResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return KafkaClientsListKafkaServiceClientsPage._first(fetch, page, paging)

    def create_kafka_service_client(
        self,
        kafka_service_id: UUID,
        *,
        name: str,
        description: str | None | Unset = UNSET,
        quotas: KafkaClientQuotasDto | KafkaClientQuotasDtoParam | None | Unset = UNSET,
        registry_access: KafkaRegistryAccessDto
        | KafkaRegistryAccessDtoLiteral
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> KafkaHfClientResponse:
        """`POST /api/v1/kafka-services/{kafka_service_id}/clients`.

        :param name: A DNS label of at most 40 characters that does not start with `hf-`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/kafka-services/{kafka_service_id}/clients",
                path_params={
                    "kafka_service_id": encode_path_param(
                        "kafka_service_id", kafka_service_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateKafkaHfClientRequest(
                        description=description,
                        name=name,
                        quotas=quotas,
                        registry_access=registry_access,
                    ),
                    CreateKafkaHfClientRequest,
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
        return decode_response(response, KafkaHfClientResponse)


class KafkaClientsWithRawResponse:
    """The methods of :class:`KafkaClients`, returning an :class:`APIResponse`."""

    def __init__(self, resource: KafkaClients) -> None:
        self._resource = resource
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.retrieve_connection_info = to_raw_response_wrapper(
            resource.retrieve_connection_info
        )
        self.list_kafka_service_clients = to_raw_response_wrapper(
            resource.list_kafka_service_clients
        )
        self.create_kafka_service_client = to_raw_response_wrapper(
            resource.create_kafka_service_client
        )

    @property
    def secret(self) -> KafkaClientsSecretWithRawResponse:
        """The secret API."""
        return KafkaClientsSecretWithRawResponse(self._resource.secret)
