# this file is @generated
"""Yggdrasil assist API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DraftAnswer,
    DraftEvent,
    DraftFocus,
    DraftQuestionRequest,
    DraftReply,
    DraftRequest,
    DraftSpec,
    FileSummary,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncStream,
    FileInput,
    Stream,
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
        DraftAnswerParam,
        DraftFocusParam,
        DraftSpecParam,
        FileSummaryParam,
    )


class AsyncYggdrasilAssist(ApiBaseAsync):
    """Yggdrasil assist API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilAssistWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilAssistWithRawResponse(self)

    async def create_answer(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        question: str,
        sentence: str,
        current: DraftSpec | DraftSpecParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DraftReply:
        """The Builder answers a question asked while a person talks their need through, before any product
        exists: from the need and the draft so far, in a few plain sentences. Nothing is drafted or kept.

        :param question: Their question (at most 1000 characters).
        :param sentence: What the person needs, in their words (at most 4000 characters)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/answers",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DraftQuestionRequest(
                        current=current,
                        question=question,
                        sentence=sentence,
                    ),
                    DraftQuestionRequest,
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
        return decode_response(response, DraftReply)

    async def create_draft(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        sentence: str,
        answers: t.Sequence[DraftAnswer | DraftAnswerParam] | None = None,
        current: DraftSpec | DraftSpecParam | None | Unset = UNSET,
        file: FileSummary | FileSummaryParam | None | Unset = UNSET,
        focus: DraftFocus | DraftFocusParam | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        parent_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncStream[DraftEvent]:
        """The Assistant drafts a Spec as it writes it: `capability` and `item` events, then `done` with
        the assembled draft, or `error`. The stream may be dropped by the browser at any time.

        :param answers: What the person answered to the questions of the first draft, and anything they added.
        :param name: The product's name, when they gave one.
        :param parent_id: The group the product goes in.
        :param sentence: What the person wants, in their words (at most 4000 characters)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/drafts",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DraftRequest(
                        answers=answers,
                        current=current,
                        file=file,
                        focus=focus,
                        name=name,
                        parent_id=parent_id,
                        sentence=sentence,
                    ),
                    DraftRequest,
                ),
                stream=True,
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
        return AsyncStream(response, DraftEvent)

    async def create_file(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        file: FileInput,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FileSummary:
        """Reads a file a person brings (CSV or XLSX, at most 5 MiB) into what the Assistant is told about
        it: its columns with the kind of value each holds, its row count and its first rows. The file
        is not kept; send the summary back as the `file` of a draft request.

        :param file: A CSV file or an `.xlsx` workbook, at most 5 MiB."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/files",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                multipart=[
                    ("file", file, True, None),
                ],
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
        return decode_response(response, FileSummary)


class AsyncYggdrasilAssistWithRawResponse:
    """The methods of :class:`AsyncYggdrasilAssist`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilAssist) -> None:
        self.create_answer = async_to_raw_response_wrapper(resource.create_answer)
        self.create_draft = async_to_raw_response_wrapper(resource.create_draft)
        self.create_file = async_to_raw_response_wrapper(resource.create_file)


class YggdrasilAssist(ApiBaseSync):
    """Yggdrasil assist API."""

    @property
    def with_raw_response(self) -> YggdrasilAssistWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilAssistWithRawResponse(self)

    def create_answer(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        question: str,
        sentence: str,
        current: DraftSpec | DraftSpecParam | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DraftReply:
        """The Builder answers a question asked while a person talks their need through, before any product
        exists: from the need and the draft so far, in a few plain sentences. Nothing is drafted or kept.

        :param question: Their question (at most 1000 characters).
        :param sentence: What the person needs, in their words (at most 4000 characters)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/answers",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DraftQuestionRequest(
                        current=current,
                        question=question,
                        sentence=sentence,
                    ),
                    DraftQuestionRequest,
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
        return decode_response(response, DraftReply)

    def create_draft(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        sentence: str,
        answers: t.Sequence[DraftAnswer | DraftAnswerParam] | None = None,
        current: DraftSpec | DraftSpecParam | None | Unset = UNSET,
        file: FileSummary | FileSummaryParam | None | Unset = UNSET,
        focus: DraftFocus | DraftFocusParam | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        parent_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Stream[DraftEvent]:
        """The Assistant drafts a Spec as it writes it: `capability` and `item` events, then `done` with
        the assembled draft, or `error`. The stream may be dropped by the browser at any time.

        :param answers: What the person answered to the questions of the first draft, and anything they added.
        :param name: The product's name, when they gave one.
        :param parent_id: The group the product goes in.
        :param sentence: What the person wants, in their words (at most 4000 characters)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/drafts",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DraftRequest(
                        answers=answers,
                        current=current,
                        file=file,
                        focus=focus,
                        name=name,
                        parent_id=parent_id,
                        sentence=sentence,
                    ),
                    DraftRequest,
                ),
                stream=True,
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
        return Stream(response, DraftEvent)

    def create_file(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        file: FileInput,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> FileSummary:
        """Reads a file a person brings (CSV or XLSX, at most 5 MiB) into what the Assistant is told about
        it: its columns with the kind of value each holds, its row count and its first rows. The file
        is not kept; send the summary back as the `file` of a draft request.

        :param file: A CSV file or an `.xlsx` workbook, at most 5 MiB."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/assist/files",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                multipart=[
                    ("file", file, True, None),
                ],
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
        return decode_response(response, FileSummary)


class YggdrasilAssistWithRawResponse:
    """The methods of :class:`YggdrasilAssist`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilAssist) -> None:
        self.create_answer = to_raw_response_wrapper(resource.create_answer)
        self.create_draft = to_raw_response_wrapper(resource.create_draft)
        self.create_file = to_raw_response_wrapper(resource.create_file)
