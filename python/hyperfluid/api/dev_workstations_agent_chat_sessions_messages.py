# this file is @generated
"""Dev workstations agent chat sessions messages API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    MessageAttachment,
    NormalizedMessage,
    PostMessageRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncBinaryResponse,
    BinaryResponse,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)

if t.TYPE_CHECKING:
    from ..models import (
        MessageAttachmentParam,
    )


class AsyncDevWorkstationsAgentChatSessionsMessages(ApiBaseAsync):
    """Dev workstations agent chat sessions messages API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncDevWorkstationsAgentChatSessionsMessagesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsAgentChatSessionsMessagesWithRawResponse(self)

    async def list(
        self,
        id: UUID,
        sid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[NormalizedMessage]:
        """`GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}/messages",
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
        return decode_response(response, list[NormalizedMessage])

    async def create(
        self,
        id: UUID,
        sid: str,
        *,
        content: str,
        agent: str | None | Unset = UNSET,
        attachments: t.Sequence[MessageAttachment | MessageAttachmentParam]
        | None = None,
        model: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages`.

        :param agent: opencode agent/mode to run this turn under (e.g. "build" or "plan"). Omitted → opencode uses the session default.
        :param attachments: Images attached to the turn (pasted / dropped / picked in the composer). Each becomes a `data:` URL `file` part next to the text part. `content` may be empty when at least one attachment is present.
        :param content: Raw user content; the BFF wraps it in the opencode message envelope.
        :param model: Model to run this turn on, as "providerID/modelID" (e.g. "openrouter/<provider>/<model>"). Split on the FIRST slash. Omitted → opencode uses the workstation default model."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}/messages",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "sid": sid,
                },
                json_body=to_json_value(
                    PostMessageRequest(
                        agent=agent,
                        attachments=attachments,
                        content=content,
                        model=model,
                    ),
                    PostMessageRequest,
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

    async def retrieve_part_content(
        self,
        id: UUID,
        sid: str,
        mid: str,
        pid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncBinaryResponse:
        """`GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "sid": sid,
                    "mid": mid,
                    "pid": pid,
                },
                binary=True,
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
        return AsyncBinaryResponse(response)


class AsyncDevWorkstationsAgentChatSessionsMessagesWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsAgentChatSessionsMessages`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsAgentChatSessionsMessages) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve_part_content = async_to_raw_response_wrapper(
            resource.retrieve_part_content
        )


class DevWorkstationsAgentChatSessionsMessages(ApiBaseSync):
    """Dev workstations agent chat sessions messages API."""

    @property
    def with_raw_response(
        self,
    ) -> DevWorkstationsAgentChatSessionsMessagesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsAgentChatSessionsMessagesWithRawResponse(self)

    def list(
        self,
        id: UUID,
        sid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[NormalizedMessage]:
        """`GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}/messages",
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
        return decode_response(response, list[NormalizedMessage])

    def create(
        self,
        id: UUID,
        sid: str,
        *,
        content: str,
        agent: str | None | Unset = UNSET,
        attachments: t.Sequence[MessageAttachment | MessageAttachmentParam]
        | None = None,
        model: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/sessions/{sid}/messages`.

        :param agent: opencode agent/mode to run this turn under (e.g. "build" or "plan"). Omitted → opencode uses the session default.
        :param attachments: Images attached to the turn (pasted / dropped / picked in the composer). Each becomes a `data:` URL `file` part next to the text part. `content` may be empty when at least one attachment is present.
        :param content: Raw user content; the BFF wraps it in the opencode message envelope.
        :param model: Model to run this turn on, as "providerID/modelID" (e.g. "openrouter/<provider>/<model>"). Split on the FIRST slash. Omitted → opencode uses the workstation default model."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}/messages",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "sid": sid,
                },
                json_body=to_json_value(
                    PostMessageRequest(
                        agent=agent,
                        attachments=attachments,
                        content=content,
                        model=model,
                    ),
                    PostMessageRequest,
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

    def retrieve_part_content(
        self,
        id: UUID,
        sid: str,
        mid: str,
        pid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BinaryResponse:
        """`GET /api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/sessions/{sid}/messages/{mid}/parts/{pid}/content",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "sid": sid,
                    "mid": mid,
                    "pid": pid,
                },
                binary=True,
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
        return BinaryResponse(response)


class DevWorkstationsAgentChatSessionsMessagesWithRawResponse:
    """The methods of :class:`DevWorkstationsAgentChatSessionsMessages`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsAgentChatSessionsMessages) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve_part_content = to_raw_response_wrapper(
            resource.retrieve_part_content
        )
