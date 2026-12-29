# this file is @generated
"""Code sessions subagents API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CodeMessage,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
)


class AsyncCodeSessionsSubagents(ApiBaseAsync):
    """Code sessions subagents API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCodeSessionsSubagentsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCodeSessionsSubagentsWithRawResponse(self)

    async def abort(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        subagent_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort",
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
                    "subagent_id": subagent_id,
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

    async def list_messages(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        subagent_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[CodeMessage]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages",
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
                    "subagent_id": subagent_id,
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


class AsyncCodeSessionsSubagentsWithRawResponse:
    """The methods of :class:`AsyncCodeSessionsSubagents`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCodeSessionsSubagents) -> None:
        self.abort = async_to_raw_response_wrapper(resource.abort)
        self.list_messages = async_to_raw_response_wrapper(resource.list_messages)


class CodeSessionsSubagents(ApiBaseSync):
    """Code sessions subagents API."""

    @property
    def with_raw_response(self) -> CodeSessionsSubagentsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CodeSessionsSubagentsWithRawResponse(self)

    def abort(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        subagent_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/abort",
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
                    "subagent_id": subagent_id,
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

    def list_messages(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        subagent_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[CodeMessage]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/subagents/{subagent_id}/messages",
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
                    "subagent_id": subagent_id,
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


class CodeSessionsSubagentsWithRawResponse:
    """The methods of :class:`CodeSessionsSubagents`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CodeSessionsSubagents) -> None:
        self.abort = to_raw_response_wrapper(resource.abort)
        self.list_messages = to_raw_response_wrapper(resource.list_messages)
