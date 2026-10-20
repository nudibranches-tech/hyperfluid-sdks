# this file is @generated
"""Ai agents sessions API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AiAgentSessionsResponse,
    AiAgentSessionTurnsResponse,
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


class AsyncAiAgentsSessions(ApiBaseAsync):
    """Ai agents sessions API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAiAgentsSessionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAiAgentsSessionsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentSessionsResponse:
        """`GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/sessions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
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
        return decode_response(response, AiAgentSessionsResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        id: UUID,
        session_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentSessionTurnsResponse:
        """`GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, AiAgentSessionTurnsResponse)

    async def delete(
        self,
        organization_id: UUID,
        id: UUID,
        session_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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


class AsyncAiAgentsSessionsWithRawResponse:
    """The methods of :class:`AsyncAiAgentsSessions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAiAgentsSessions) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class AiAgentsSessions(ApiBaseSync):
    """Ai agents sessions API."""

    @property
    def with_raw_response(self) -> AiAgentsSessionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AiAgentsSessionsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentSessionsResponse:
        """`GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/sessions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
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
        return decode_response(response, AiAgentSessionsResponse)

    def retrieve(
        self,
        organization_id: UUID,
        id: UUID,
        session_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AiAgentSessionTurnsResponse:
        """`GET /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, AiAgentSessionTurnsResponse)

    def delete(
        self,
        organization_id: UUID,
        id: UUID,
        session_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/ai-agents/{id}/sessions/{session_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "id": encode_path_param("id", id, "simple", False),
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


class AiAgentsSessionsWithRawResponse:
    """The methods of :class:`AiAgentsSessions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AiAgentsSessions) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
