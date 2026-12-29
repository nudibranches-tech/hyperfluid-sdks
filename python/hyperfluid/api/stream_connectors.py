# this file is @generated
"""Stream connectors API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateStreamConnectorRequest,
    StreamConnectorActionDto,
    StreamConnectorActionDtoLiteral,
    StreamConnectorActionRequest,
    StreamConnectorKindResponse,
    StreamConnectorResponse,
    StreamConnectorsPage,
    StreamConnectorStateDto,
    StreamConnectorStateDtoLiteral,
    UpdateStreamConnectorRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncStreamConnectorsListPage,
    StreamConnectorsListPage,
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


class AsyncStreamConnectors(ApiBaseAsync):
    """Stream connectors API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncStreamConnectorsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncStreamConnectorsWithRawResponse(self)

    def list(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        kafka_service_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[StreamConnectorResponse, AsyncStreamConnectorsListPage]:
        """`GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors`: the first page, iterate it for every item.

        :param kafka_service_id: Only the connectors of this Kafka cluster."""

        async def fetch(page_param: int | None) -> StreamConnectorsPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors",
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
                            "kafka_service_id": kafka_service_id,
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
            return decode_response(response, StreamConnectorsPage)

        paging = PagePaging[StreamConnectorsPage, StreamConnectorResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return AsyncPaginator(
            lambda: AsyncStreamConnectorsListPage._first(fetch, page, paging)
        )

    async def create(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        config: dict[str, t.Any],
        kafka_service_id: UUID,
        kind: str,
        name: str,
        credentials: dict[str, str] | None | Unset = UNSET,
        state: StreamConnectorStateDto
        | StreamConnectorStateDtoLiteral
        | None
        | Unset = UNSET,
        tasks_max: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StreamConnectorResponse:
        """`POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors`.

        :param config: The config of the kind: `{"<member>": {...}}`, exactly the member the kind names.
        :param credentials: Secret values (`token`, `username`, `password` as the kind allows). Never returned.
        :param kind: A kind of the catalog (`GET .../stream-connectors/catalog`). Immutable.
        :param name: A DNS label, unique in the environment.
        :param tasks_max: At most the catalog maximum of the kind. Absent: the catalog default."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateStreamConnectorRequest(
                        config=config,
                        credentials=credentials,
                        kafka_service_id=kafka_service_id,
                        kind=kind,
                        name=name,
                        state=state,
                        tasks_max=tasks_max,
                    ),
                    CreateStreamConnectorRequest,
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
        return decode_response(response, StreamConnectorResponse)

    async def list_catalog(
        self,
        org_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[StreamConnectorKindResponse]:
        """`GET /api/v1/organizations/{org_id}/stream-connectors/catalog`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{org_id}/stream-connectors/catalog",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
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
        return decode_response(response, list[StreamConnectorKindResponse])

    async def retrieve(
        self,
        connector_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StreamConnectorResponse:
        """`GET /api/v1/stream-connectors/{connector_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/stream-connectors/{connector_id}",
                path_params={
                    "connector_id": encode_path_param(
                        "connector_id", connector_id, "simple", False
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
        return decode_response(response, StreamConnectorResponse)

    async def delete(
        self,
        connector_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/stream-connectors/{connector_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/stream-connectors/{connector_id}",
                path_params={
                    "connector_id": encode_path_param(
                        "connector_id", connector_id, "simple", False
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
        connector_id: UUID,
        *,
        config: dict[str, t.Any] | None | Unset = UNSET,
        credentials: dict[str, str] | None | Unset = UNSET,
        state: StreamConnectorStateDto
        | StreamConnectorStateDtoLiteral
        | None
        | Unset = UNSET,
        tasks_max: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StreamConnectorResponse:
        """`PATCH /api/v1/stream-connectors/{connector_id}`.

        :param config: The whole new config of the connector's kind.
        :param credentials: Replaces the whole credential set; an empty object removes it.
        :param tasks_max: `null` clears the override: the catalog default applies."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/stream-connectors/{connector_id}",
                path_params={
                    "connector_id": encode_path_param(
                        "connector_id", connector_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateStreamConnectorRequest(
                        config=config,
                        credentials=credentials,
                        state=state,
                        tasks_max=tasks_max,
                    ),
                    UpdateStreamConnectorRequest,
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
        return decode_response(response, StreamConnectorResponse)

    async def create_action(
        self,
        connector_id: UUID,
        *,
        action: StreamConnectorActionDto | StreamConnectorActionDtoLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StreamConnectorResponse:
        """`POST /api/v1/stream-connectors/{connector_id}/actions`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/stream-connectors/{connector_id}/actions",
                path_params={
                    "connector_id": encode_path_param(
                        "connector_id", connector_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    StreamConnectorActionRequest(
                        action=action,
                    ),
                    StreamConnectorActionRequest,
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
        return decode_response(response, StreamConnectorResponse)


class AsyncStreamConnectorsWithRawResponse:
    """The methods of :class:`AsyncStreamConnectors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncStreamConnectors) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.list_catalog = async_to_raw_response_wrapper(resource.list_catalog)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.create_action = async_to_raw_response_wrapper(resource.create_action)


class StreamConnectors(ApiBaseSync):
    """Stream connectors API."""

    @property
    def with_raw_response(self) -> StreamConnectorsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return StreamConnectorsWithRawResponse(self)

    def list(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        page: int | None = None,
        limit: int | None = None,
        kafka_service_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StreamConnectorsListPage:
        """`GET /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors`: the first page, iterate it for every item.

        :param kafka_service_id: Only the connectors of this Kafka cluster."""

        def fetch(page_param: int | None) -> StreamConnectorsPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors",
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
                            "kafka_service_id": kafka_service_id,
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
            return decode_response(response, StreamConnectorsPage)

        paging = PagePaging[StreamConnectorsPage, StreamConnectorResponse](
            items=lambda body: body.data,
            first_page=0,
        )
        return StreamConnectorsListPage._first(fetch, page, paging)

    def create(
        self,
        org_id: UUID,
        harbor_id: UUID,
        *,
        config: dict[str, t.Any],
        kafka_service_id: UUID,
        kind: str,
        name: str,
        credentials: dict[str, str] | None | Unset = UNSET,
        state: StreamConnectorStateDto
        | StreamConnectorStateDtoLiteral
        | None
        | Unset = UNSET,
        tasks_max: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StreamConnectorResponse:
        """`POST /api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors`.

        :param config: The config of the kind: `{"<member>": {...}}`, exactly the member the kind names.
        :param credentials: Secret values (`token`, `username`, `password` as the kind allows). Never returned.
        :param kind: A kind of the catalog (`GET .../stream-connectors/catalog`). Immutable.
        :param name: A DNS label, unique in the environment.
        :param tasks_max: At most the catalog maximum of the kind. Absent: the catalog default."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{org_id}/harbors/{harbor_id}/stream-connectors",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateStreamConnectorRequest(
                        config=config,
                        credentials=credentials,
                        kafka_service_id=kafka_service_id,
                        kind=kind,
                        name=name,
                        state=state,
                        tasks_max=tasks_max,
                    ),
                    CreateStreamConnectorRequest,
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
        return decode_response(response, StreamConnectorResponse)

    def list_catalog(
        self,
        org_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[StreamConnectorKindResponse]:
        """`GET /api/v1/organizations/{org_id}/stream-connectors/catalog`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{org_id}/stream-connectors/catalog",
                path_params={
                    "org_id": encode_path_param("org_id", org_id, "simple", False),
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
        return decode_response(response, list[StreamConnectorKindResponse])

    def retrieve(
        self,
        connector_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StreamConnectorResponse:
        """`GET /api/v1/stream-connectors/{connector_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/stream-connectors/{connector_id}",
                path_params={
                    "connector_id": encode_path_param(
                        "connector_id", connector_id, "simple", False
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
        return decode_response(response, StreamConnectorResponse)

    def delete(
        self,
        connector_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/stream-connectors/{connector_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/stream-connectors/{connector_id}",
                path_params={
                    "connector_id": encode_path_param(
                        "connector_id", connector_id, "simple", False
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
        connector_id: UUID,
        *,
        config: dict[str, t.Any] | None | Unset = UNSET,
        credentials: dict[str, str] | None | Unset = UNSET,
        state: StreamConnectorStateDto
        | StreamConnectorStateDtoLiteral
        | None
        | Unset = UNSET,
        tasks_max: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StreamConnectorResponse:
        """`PATCH /api/v1/stream-connectors/{connector_id}`.

        :param config: The whole new config of the connector's kind.
        :param credentials: Replaces the whole credential set; an empty object removes it.
        :param tasks_max: `null` clears the override: the catalog default applies."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/stream-connectors/{connector_id}",
                path_params={
                    "connector_id": encode_path_param(
                        "connector_id", connector_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateStreamConnectorRequest(
                        config=config,
                        credentials=credentials,
                        state=state,
                        tasks_max=tasks_max,
                    ),
                    UpdateStreamConnectorRequest,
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
        return decode_response(response, StreamConnectorResponse)

    def create_action(
        self,
        connector_id: UUID,
        *,
        action: StreamConnectorActionDto | StreamConnectorActionDtoLiteral,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> StreamConnectorResponse:
        """`POST /api/v1/stream-connectors/{connector_id}/actions`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/stream-connectors/{connector_id}/actions",
                path_params={
                    "connector_id": encode_path_param(
                        "connector_id", connector_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    StreamConnectorActionRequest(
                        action=action,
                    ),
                    StreamConnectorActionRequest,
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
        return decode_response(response, StreamConnectorResponse)


class StreamConnectorsWithRawResponse:
    """The methods of :class:`StreamConnectors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: StreamConnectors) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.list_catalog = to_raw_response_wrapper(resource.list_catalog)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.create_action = to_raw_response_wrapper(resource.create_action)
