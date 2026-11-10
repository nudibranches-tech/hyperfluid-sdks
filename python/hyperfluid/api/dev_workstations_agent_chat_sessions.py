# this file is @generated
"""Dev workstations agent chat sessions API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateSessionRequest,
    CreateSessionResponse,
    PermissionReply,
    PermissionReplyLiteral,
    PermissionReplyRequest,
    SessionSummary,
    SessionWorkspaceRequest,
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
)
from .dev_workstations_agent_chat_sessions_messages import (
    AsyncDevWorkstationsAgentChatSessionsMessages,
    AsyncDevWorkstationsAgentChatSessionsMessagesWithRawResponse,
    DevWorkstationsAgentChatSessionsMessages,
    DevWorkstationsAgentChatSessionsMessagesWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        SessionWorkspaceRequestParam,
    )


class AsyncDevWorkstationsAgentChatSessions(ApiBaseAsync):
    """Dev workstations agent chat sessions API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsAgentChatSessionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsAgentChatSessionsWithRawResponse(self)

    @functools.cached_property
    def messages(self) -> AsyncDevWorkstationsAgentChatSessionsMessages:
        """The messages API."""
        return AsyncDevWorkstationsAgentChatSessionsMessages(
            self._cfg, self._httpx_client
        )

    async def list(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SessionSummary]:
        """`GET /api/dev/workstations/{id}/agent/sessions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/sessions",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, list[SessionSummary])

    async def create(
        self,
        id: UUID,
        *,
        catalog_id: str,
        workspace: SessionWorkspaceRequest
        | SessionWorkspaceRequestParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreateSessionResponse:
        """`POST /api/dev/workstations/{id}/agent/sessions`.

        :param catalog_id: Id of a `CatalogItem` returned from the catalog endpoint."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/sessions",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    CreateSessionRequest(
                        catalog_id=catalog_id,
                        workspace=workspace,
                    ),
                    CreateSessionRequest,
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
        return decode_response(response, CreateSessionResponse)

    async def delete(
        self,
        id: UUID,
        sid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/dev/workstations/{id}/agent/sessions/{sid}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "sid": sid,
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

    async def abort(
        self,
        id: UUID,
        sid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}/abort",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "sid": sid,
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

    async def compact(
        self,
        id: UUID,
        sid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}/compact",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "sid": sid,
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

    async def reply_permission(
        self,
        id: UUID,
        sid: str,
        rid: str,
        *,
        reply: PermissionReply | PermissionReplyLiteral,
        message: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply`.

        :param message: Optional human note forwarded to opencode (e.g. a reject reason)."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "sid": sid,
                    "rid": rid,
                },
                json_body=to_json_value(
                    PermissionReplyRequest(
                        message=message,
                        reply=reply,
                    ),
                    PermissionReplyRequest,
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


class AsyncDevWorkstationsAgentChatSessionsWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsAgentChatSessions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsAgentChatSessions) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.abort = async_to_raw_response_wrapper(resource.abort)
        self.compact = async_to_raw_response_wrapper(resource.compact)
        self.reply_permission = async_to_raw_response_wrapper(resource.reply_permission)

    @property
    def messages(self) -> AsyncDevWorkstationsAgentChatSessionsMessagesWithRawResponse:
        """The messages API."""
        return AsyncDevWorkstationsAgentChatSessionsMessagesWithRawResponse(
            self._resource.messages
        )


class DevWorkstationsAgentChatSessions(ApiBaseSync):
    """Dev workstations agent chat sessions API."""

    @property
    def with_raw_response(self) -> DevWorkstationsAgentChatSessionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsAgentChatSessionsWithRawResponse(self)

    @functools.cached_property
    def messages(self) -> DevWorkstationsAgentChatSessionsMessages:
        """The messages API."""
        return DevWorkstationsAgentChatSessionsMessages(self._cfg, self._httpx_client)

    def list(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[SessionSummary]:
        """`GET /api/dev/workstations/{id}/agent/sessions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/sessions",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, list[SessionSummary])

    def create(
        self,
        id: UUID,
        *,
        catalog_id: str,
        workspace: SessionWorkspaceRequest
        | SessionWorkspaceRequestParam
        | None
        | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CreateSessionResponse:
        """`POST /api/dev/workstations/{id}/agent/sessions`.

        :param catalog_id: Id of a `CatalogItem` returned from the catalog endpoint."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/sessions",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    CreateSessionRequest(
                        catalog_id=catalog_id,
                        workspace=workspace,
                    ),
                    CreateSessionRequest,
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
        return decode_response(response, CreateSessionResponse)

    def delete(
        self,
        id: UUID,
        sid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/dev/workstations/{id}/agent/sessions/{sid}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "sid": sid,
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

    def abort(
        self,
        id: UUID,
        sid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/sessions/{sid}/abort`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}/abort",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "sid": sid,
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

    def compact(
        self,
        id: UUID,
        sid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/sessions/{sid}/compact`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}/compact",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "sid": sid,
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

    def reply_permission(
        self,
        id: UUID,
        sid: str,
        rid: str,
        *,
        reply: PermissionReply | PermissionReplyLiteral,
        message: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply`.

        :param message: Optional human note forwarded to opencode (e.g. a reject reason)."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}/permissions/{rid}/reply",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "sid": sid,
                    "rid": rid,
                },
                json_body=to_json_value(
                    PermissionReplyRequest(
                        message=message,
                        reply=reply,
                    ),
                    PermissionReplyRequest,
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


class DevWorkstationsAgentChatSessionsWithRawResponse:
    """The methods of :class:`DevWorkstationsAgentChatSessions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsAgentChatSessions) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.abort = to_raw_response_wrapper(resource.abort)
        self.compact = to_raw_response_wrapper(resource.compact)
        self.reply_permission = to_raw_response_wrapper(resource.reply_permission)

    @property
    def messages(self) -> DevWorkstationsAgentChatSessionsMessagesWithRawResponse:
        """The messages API."""
        return DevWorkstationsAgentChatSessionsMessagesWithRawResponse(
            self._resource.messages
        )
