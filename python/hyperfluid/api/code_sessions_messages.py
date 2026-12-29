# this file is @generated
"""Code sessions messages API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AttachmentRef,
    CodeMessage,
    CodeSendMessageRequest,
    CodeSendMessageResponse,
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
        AttachmentRefParam,
    )


class AsyncCodeSessionsMessages(ApiBaseAsync):
    """Code sessions messages API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCodeSessionsMessagesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCodeSessionsMessagesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[CodeMessage]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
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
        return decode_response(response, list[CodeMessage])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        agent: str | None | Unset = UNSET,
        attachments: t.Sequence[AttachmentRef | AttachmentRefParam] | None = None,
        command: str | None | Unset = UNSET,
        content: str | None = None,
        effort: str | None | Unset = UNSET,
        handed_back: bool | None = None,
        model: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeSendMessageResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages`.

        :param attachments: Files of any type already uploaded to the session's sandbox (see `code_upload_attachment`), at most 8, 25 MiB each and 50 MiB together. A file the turn's model reads natively (an image to an image model) is read back and sent to it; any other stays where it is, and the prompt names its path.
        :param command: A `command`-kind slash command to run with `content` as arguments.
        :param content: The prompt, or the arguments of `command`. May be empty when attachments are present.
        :param handed_back: The composer sends again a message Stop handed back to it. Sent to an idle agent, it goes before the messages still waiting in the queue."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CodeSendMessageRequest(
                        agent=agent,
                        attachments=attachments,
                        command=command,
                        content=content,
                        effort=effort,
                        handed_back=handed_back,
                        model=model,
                    ),
                    CodeSendMessageRequest,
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
        return decode_response(response, CodeSendMessageResponse)

    async def retrieve_part_content(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        mid: str,
        pid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncBinaryResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages/{mid}/parts/{pid}/content`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages/{mid}/parts/{pid}/content",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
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


class AsyncCodeSessionsMessagesWithRawResponse:
    """The methods of :class:`AsyncCodeSessionsMessages`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCodeSessionsMessages) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve_part_content = async_to_raw_response_wrapper(
            resource.retrieve_part_content
        )


class CodeSessionsMessages(ApiBaseSync):
    """Code sessions messages API."""

    @property
    def with_raw_response(self) -> CodeSessionsMessagesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CodeSessionsMessagesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[CodeMessage]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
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
        return decode_response(response, list[CodeMessage])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        agent: str | None | Unset = UNSET,
        attachments: t.Sequence[AttachmentRef | AttachmentRefParam] | None = None,
        command: str | None | Unset = UNSET,
        content: str | None = None,
        effort: str | None | Unset = UNSET,
        handed_back: bool | None = None,
        model: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeSendMessageResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages`.

        :param attachments: Files of any type already uploaded to the session's sandbox (see `code_upload_attachment`), at most 8, 25 MiB each and 50 MiB together. A file the turn's model reads natively (an image to an image model) is read back and sent to it; any other stays where it is, and the prompt names its path.
        :param command: A `command`-kind slash command to run with `content` as arguments.
        :param content: The prompt, or the arguments of `command`. May be empty when attachments are present.
        :param handed_back: The composer sends again a message Stop handed back to it. Sent to an idle agent, it goes before the messages still waiting in the queue."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CodeSendMessageRequest(
                        agent=agent,
                        attachments=attachments,
                        command=command,
                        content=content,
                        effort=effort,
                        handed_back=handed_back,
                        model=model,
                    ),
                    CodeSendMessageRequest,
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
        return decode_response(response, CodeSendMessageResponse)

    def retrieve_part_content(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        mid: str,
        pid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BinaryResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages/{mid}/parts/{pid}/content`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/messages/{mid}/parts/{pid}/content",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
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


class CodeSessionsMessagesWithRawResponse:
    """The methods of :class:`CodeSessionsMessages`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CodeSessionsMessages) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve_part_content = to_raw_response_wrapper(
            resource.retrieve_part_content
        )
