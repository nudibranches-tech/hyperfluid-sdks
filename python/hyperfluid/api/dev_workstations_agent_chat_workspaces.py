# this file is @generated
"""Dev workstations agent chat workspaces API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AgentWorkspaces,
    SessionWorkspace,
    SessionWorkspaceRequest,
    WorkspaceMode,
    WorkspaceModeLiteral,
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
    serialize_query_params,
)


class AsyncDevWorkstationsAgentChatWorkspaces(ApiBaseAsync):
    """Dev workstations agent chat workspaces API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncDevWorkstationsAgentChatWorkspacesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsAgentChatWorkspacesWithRawResponse(self)

    async def list(
        self,
        id: UUID,
        *,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AgentWorkspaces:
        """`GET /api/dev/workstations/{id}/agent/workspaces`.

        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/workspaces",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "repo": repo,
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
        return decode_response(response, AgentWorkspaces)

    async def prepare(
        self,
        id: UUID,
        *,
        mode: WorkspaceMode | WorkspaceModeLiteral,
        repo: str,
        branch: str | None | Unset = UNSET,
        create_worktree: bool | None = None,
        worktree: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SessionWorkspace:
        """`POST /api/dev/workstations/{id}/agent/workspaces/prepare`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/workspaces/prepare",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    SessionWorkspaceRequest(
                        branch=branch,
                        create_worktree=create_worktree,
                        mode=t.cast("WorkspaceMode", mode),
                        repo=repo,
                        worktree=worktree,
                    ),
                    SessionWorkspaceRequest,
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
        return decode_response(response, SessionWorkspace)


class AsyncDevWorkstationsAgentChatWorkspacesWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsAgentChatWorkspaces`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsAgentChatWorkspaces) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.prepare = async_to_raw_response_wrapper(resource.prepare)


class DevWorkstationsAgentChatWorkspaces(ApiBaseSync):
    """Dev workstations agent chat workspaces API."""

    @property
    def with_raw_response(self) -> DevWorkstationsAgentChatWorkspacesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsAgentChatWorkspacesWithRawResponse(self)

    def list(
        self,
        id: UUID,
        *,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AgentWorkspaces:
        """`GET /api/dev/workstations/{id}/agent/workspaces`.

        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/workspaces",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "repo": repo,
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
        return decode_response(response, AgentWorkspaces)

    def prepare(
        self,
        id: UUID,
        *,
        mode: WorkspaceMode | WorkspaceModeLiteral,
        repo: str,
        branch: str | None | Unset = UNSET,
        create_worktree: bool | None = None,
        worktree: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SessionWorkspace:
        """`POST /api/dev/workstations/{id}/agent/workspaces/prepare`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/workspaces/prepare",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    SessionWorkspaceRequest(
                        branch=branch,
                        create_worktree=create_worktree,
                        mode=t.cast("WorkspaceMode", mode),
                        repo=repo,
                        worktree=worktree,
                    ),
                    SessionWorkspaceRequest,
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
        return decode_response(response, SessionWorkspace)


class DevWorkstationsAgentChatWorkspacesWithRawResponse:
    """The methods of :class:`DevWorkstationsAgentChatWorkspaces`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsAgentChatWorkspaces) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.prepare = to_raw_response_wrapper(resource.prepare)
