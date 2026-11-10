# this file is @generated
"""Dev workstations agent chat questions API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    PendingQuestion,
    QuestionReplyRequest,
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

if t.TYPE_CHECKING:
    pass


class AsyncDevWorkstationsAgentChatQuestions(ApiBaseAsync):
    """Dev workstations agent chat questions API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncDevWorkstationsAgentChatQuestionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsAgentChatQuestionsWithRawResponse(self)

    async def list(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[PendingQuestion]:
        """`GET /api/dev/workstations/{id}/agent/questions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/questions",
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
        return decode_response(response, list[PendingQuestion])

    async def reject(
        self,
        id: UUID,
        rid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/questions/{rid}/reject`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/questions/{rid}/reject",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "rid": rid,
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

    async def reply(
        self,
        id: UUID,
        rid: str,
        *,
        answers: builtins.list[builtins.list[str]],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/questions/{rid}/reply`.

        :param answers: User answers in the order of the request's questions. Each answer is the list of selected option labels (or one custom free-text answer); a single-select question sends a one-element list."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/questions/{rid}/reply",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "rid": rid,
                },
                json_body=to_json_value(
                    QuestionReplyRequest(
                        answers=answers,
                    ),
                    QuestionReplyRequest,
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


class AsyncDevWorkstationsAgentChatQuestionsWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsAgentChatQuestions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsAgentChatQuestions) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.reject = async_to_raw_response_wrapper(resource.reject)
        self.reply = async_to_raw_response_wrapper(resource.reply)


class DevWorkstationsAgentChatQuestions(ApiBaseSync):
    """Dev workstations agent chat questions API."""

    @property
    def with_raw_response(self) -> DevWorkstationsAgentChatQuestionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsAgentChatQuestionsWithRawResponse(self)

    def list(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[PendingQuestion]:
        """`GET /api/dev/workstations/{id}/agent/questions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/questions",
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
        return decode_response(response, list[PendingQuestion])

    def reject(
        self,
        id: UUID,
        rid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/questions/{rid}/reject`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/questions/{rid}/reject",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "rid": rid,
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

    def reply(
        self,
        id: UUID,
        rid: str,
        *,
        answers: builtins.list[builtins.list[str]],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/questions/{rid}/reply`.

        :param answers: User answers in the order of the request's questions. Each answer is the list of selected option labels (or one custom free-text answer); a single-select question sends a one-element list."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/questions/{rid}/reply",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "rid": rid,
                },
                json_body=to_json_value(
                    QuestionReplyRequest(
                        answers=answers,
                    ),
                    QuestionReplyRequest,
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


class DevWorkstationsAgentChatQuestionsWithRawResponse:
    """The methods of :class:`DevWorkstationsAgentChatQuestions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsAgentChatQuestions) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.reject = to_raw_response_wrapper(resource.reject)
        self.reply = to_raw_response_wrapper(resource.reply)
