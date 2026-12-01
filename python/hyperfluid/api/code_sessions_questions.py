# this file is @generated
"""Code sessions questions API."""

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


class AsyncCodeSessionsQuestions(ApiBaseAsync):
    """Code sessions questions API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCodeSessionsQuestionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCodeSessionsQuestionsWithRawResponse(self)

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
    ) -> builtins.list[PendingQuestion]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/questions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/questions",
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
        return decode_response(response, list[PendingQuestion])

    async def reject(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        rid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/questions/{rid}/reject`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/questions/{rid}/reject",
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
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        rid: str,
        *,
        answers: builtins.list[builtins.list[str]],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/questions/{rid}/reply`.

        :param answers: User answers in the order of the request's questions. Each answer is the list of selected option labels (or one custom free-text answer); a single-select question sends a one-element list."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/questions/{rid}/reply",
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


class AsyncCodeSessionsQuestionsWithRawResponse:
    """The methods of :class:`AsyncCodeSessionsQuestions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCodeSessionsQuestions) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.reject = async_to_raw_response_wrapper(resource.reject)
        self.reply = async_to_raw_response_wrapper(resource.reply)


class CodeSessionsQuestions(ApiBaseSync):
    """Code sessions questions API."""

    @property
    def with_raw_response(self) -> CodeSessionsQuestionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CodeSessionsQuestionsWithRawResponse(self)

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
    ) -> builtins.list[PendingQuestion]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/questions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/questions",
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
        return decode_response(response, list[PendingQuestion])

    def reject(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        rid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/questions/{rid}/reject`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/questions/{rid}/reject",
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
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        rid: str,
        *,
        answers: builtins.list[builtins.list[str]],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/questions/{rid}/reply`.

        :param answers: User answers in the order of the request's questions. Each answer is the list of selected option labels (or one custom free-text answer); a single-select question sends a one-element list."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/questions/{rid}/reply",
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


class CodeSessionsQuestionsWithRawResponse:
    """The methods of :class:`CodeSessionsQuestions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CodeSessionsQuestions) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.reject = to_raw_response_wrapper(resource.reject)
        self.reply = to_raw_response_wrapper(resource.reply)
