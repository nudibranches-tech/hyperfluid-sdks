# this file is @generated
"""Dev workstations agent chat API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AgentMode,
    AgentWorkspaces,
    CatalogItem,
    CreateSessionRequest,
    CreateSessionResponse,
    MessageAttachment,
    ModelOption,
    NormalizedMessage,
    PendingPermission,
    PendingQuestion,
    PermissionPolicyView,
    PermissionReply,
    PermissionReplyLiteral,
    PermissionReplyRequest,
    PolicyPreset,
    PolicyPresetLiteral,
    PostMessageRequest,
    QuestionReplyRequest,
    SessionSummary,
    SessionWorkspace,
    SessionWorkspaceRequest,
    ToolPermission,
    UpdatePermissionPolicyRequest,
    WorkspaceMode,
    WorkspaceModeLiteral,
    WorkstationFile,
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


class AsyncDevWorkstationsAgentChat(ApiBaseAsync):
    """Dev workstations agent chat API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsAgentChatWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsAgentChatWithRawResponse(self)

    async def list_dev_workstation_agent_catalog(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[CatalogItem]:
        """`GET /api/dev/workstations/{id}/agent/catalog`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/catalog",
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
        return decode_response(response, list[CatalogItem])

    async def list_dev_workstation_agent_files(
        self,
        id: UUID,
        *,
        query: str | None = None,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[WorkstationFile]:
        """`GET /api/dev/workstations/{id}/agent/files`.

        :param repo: Clone directory of the repository to browse/search, as returned by `GET /api/dev/workstations/{id}/repositories`. Absent = the primary repository. Returned paths are always relative to THIS repository, so they can be handed straight to the file and git endpoints with the same `repo`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/files",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "query": query,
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
        return decode_response(response, list[WorkstationFile])

    async def list_dev_workstation_agent_models(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ModelOption]:
        """`GET /api/dev/workstations/{id}/agent/models`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/models",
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
        return decode_response(response, list[ModelOption])

    async def list_dev_workstation_agent_modes(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AgentMode]:
        """`GET /api/dev/workstations/{id}/agent/modes`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/modes",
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
        return decode_response(response, list[AgentMode])

    async def retrieve_dev_workstation_agent_permission_policy(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PermissionPolicyView:
        """`GET /api/dev/workstations/{id}/agent/permission-policy`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/permission-policy",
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
        return decode_response(response, PermissionPolicyView)

    async def update_dev_workstation_agent_permission_policy(
        self,
        id: UUID,
        *,
        preset: PolicyPreset | PolicyPresetLiteral | None | Unset = UNSET,
        tools: list[ToolPermission] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PermissionPolicyView:
        """`PUT /api/dev/workstations/{id}/agent/permission-policy`.

        :param tools: Explicit per-tool policy. Used when `preset` is absent."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/dev/workstations/{id}/agent/permission-policy",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    UpdatePermissionPolicyRequest(
                        preset=t.cast("PolicyPreset | None | Unset", preset),
                        tools=tools,
                    ),
                    UpdatePermissionPolicyRequest,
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
        return decode_response(response, PermissionPolicyView)

    async def agent_permission_policy_reset_session_dev_workstation(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/permission-policy/reset-session`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/permission-policy/reset-session",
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

    async def list_dev_workstation_agent_permissions(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PendingPermission]:
        """`GET /api/dev/workstations/{id}/agent/permissions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/permissions",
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
        return decode_response(response, list[PendingPermission])

    async def list_dev_workstation_agent_questions(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PendingQuestion]:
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

    async def reject_dev_workstation_agent_question(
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

    async def reply_dev_workstation_agent_question(
        self,
        id: UUID,
        rid: str,
        *,
        answers: list[list[str]],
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

    async def list_dev_workstation_agent_sessions(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SessionSummary]:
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

    async def create_dev_workstation_agent_session(
        self,
        id: UUID,
        *,
        catalog_id: str,
        workspace: SessionWorkspaceRequest | None | Unset = UNSET,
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

    async def delete_dev_workstation_agent_session(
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

    async def abort_dev_workstation_agent_session(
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

    async def compact_dev_workstation_agent_session(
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

    async def list_dev_workstation_agent_session_messages(
        self,
        id: UUID,
        sid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[NormalizedMessage]:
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

    async def create_dev_workstation_agent_session_message(
        self,
        id: UUID,
        sid: str,
        *,
        content: str,
        agent: str | None | Unset = UNSET,
        attachments: list[MessageAttachment] | None = None,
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
        :param model: Model to run this turn on, as "providerID/modelID" (e.g. "openrouter/anthropic/claude-3.5-sonnet"). Split on the FIRST slash. Omitted → opencode uses the workstation default model."""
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

    async def retrieve_dev_workstation_agent_session_message_part_content(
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
    ) -> bytes:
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
        return response.content

    async def reply_dev_workstation_agent_session_permission(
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
                        reply=t.cast("PermissionReply", reply),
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

    async def list_dev_workstation_agent_workspaces(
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

    async def agent_workspaces_prepare_dev_workstation(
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


class AsyncDevWorkstationsAgentChatWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsAgentChat`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsAgentChat) -> None:
        self.list_dev_workstation_agent_catalog = async_to_raw_response_wrapper(
            resource.list_dev_workstation_agent_catalog
        )
        self.list_dev_workstation_agent_files = async_to_raw_response_wrapper(
            resource.list_dev_workstation_agent_files
        )
        self.list_dev_workstation_agent_models = async_to_raw_response_wrapper(
            resource.list_dev_workstation_agent_models
        )
        self.list_dev_workstation_agent_modes = async_to_raw_response_wrapper(
            resource.list_dev_workstation_agent_modes
        )
        self.retrieve_dev_workstation_agent_permission_policy = (
            async_to_raw_response_wrapper(
                resource.retrieve_dev_workstation_agent_permission_policy
            )
        )
        self.update_dev_workstation_agent_permission_policy = (
            async_to_raw_response_wrapper(
                resource.update_dev_workstation_agent_permission_policy
            )
        )
        self.agent_permission_policy_reset_session_dev_workstation = (
            async_to_raw_response_wrapper(
                resource.agent_permission_policy_reset_session_dev_workstation
            )
        )
        self.list_dev_workstation_agent_permissions = async_to_raw_response_wrapper(
            resource.list_dev_workstation_agent_permissions
        )
        self.list_dev_workstation_agent_questions = async_to_raw_response_wrapper(
            resource.list_dev_workstation_agent_questions
        )
        self.reject_dev_workstation_agent_question = async_to_raw_response_wrapper(
            resource.reject_dev_workstation_agent_question
        )
        self.reply_dev_workstation_agent_question = async_to_raw_response_wrapper(
            resource.reply_dev_workstation_agent_question
        )
        self.list_dev_workstation_agent_sessions = async_to_raw_response_wrapper(
            resource.list_dev_workstation_agent_sessions
        )
        self.create_dev_workstation_agent_session = async_to_raw_response_wrapper(
            resource.create_dev_workstation_agent_session
        )
        self.delete_dev_workstation_agent_session = async_to_raw_response_wrapper(
            resource.delete_dev_workstation_agent_session
        )
        self.abort_dev_workstation_agent_session = async_to_raw_response_wrapper(
            resource.abort_dev_workstation_agent_session
        )
        self.compact_dev_workstation_agent_session = async_to_raw_response_wrapper(
            resource.compact_dev_workstation_agent_session
        )
        self.list_dev_workstation_agent_session_messages = (
            async_to_raw_response_wrapper(
                resource.list_dev_workstation_agent_session_messages
            )
        )
        self.create_dev_workstation_agent_session_message = (
            async_to_raw_response_wrapper(
                resource.create_dev_workstation_agent_session_message
            )
        )
        self.retrieve_dev_workstation_agent_session_message_part_content = (
            async_to_raw_response_wrapper(
                resource.retrieve_dev_workstation_agent_session_message_part_content
            )
        )
        self.reply_dev_workstation_agent_session_permission = (
            async_to_raw_response_wrapper(
                resource.reply_dev_workstation_agent_session_permission
            )
        )
        self.list_dev_workstation_agent_workspaces = async_to_raw_response_wrapper(
            resource.list_dev_workstation_agent_workspaces
        )
        self.agent_workspaces_prepare_dev_workstation = async_to_raw_response_wrapper(
            resource.agent_workspaces_prepare_dev_workstation
        )


class DevWorkstationsAgentChat(ApiBaseSync):
    """Dev workstations agent chat API."""

    @property
    def with_raw_response(self) -> DevWorkstationsAgentChatWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsAgentChatWithRawResponse(self)

    def list_dev_workstation_agent_catalog(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[CatalogItem]:
        """`GET /api/dev/workstations/{id}/agent/catalog`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/catalog",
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
        return decode_response(response, list[CatalogItem])

    def list_dev_workstation_agent_files(
        self,
        id: UUID,
        *,
        query: str | None = None,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[WorkstationFile]:
        """`GET /api/dev/workstations/{id}/agent/files`.

        :param repo: Clone directory of the repository to browse/search, as returned by `GET /api/dev/workstations/{id}/repositories`. Absent = the primary repository. Returned paths are always relative to THIS repository, so they can be handed straight to the file and git endpoints with the same `repo`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/files",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "query": query,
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
        return decode_response(response, list[WorkstationFile])

    def list_dev_workstation_agent_models(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ModelOption]:
        """`GET /api/dev/workstations/{id}/agent/models`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/models",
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
        return decode_response(response, list[ModelOption])

    def list_dev_workstation_agent_modes(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[AgentMode]:
        """`GET /api/dev/workstations/{id}/agent/modes`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/modes",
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
        return decode_response(response, list[AgentMode])

    def retrieve_dev_workstation_agent_permission_policy(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PermissionPolicyView:
        """`GET /api/dev/workstations/{id}/agent/permission-policy`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/permission-policy",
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
        return decode_response(response, PermissionPolicyView)

    def update_dev_workstation_agent_permission_policy(
        self,
        id: UUID,
        *,
        preset: PolicyPreset | PolicyPresetLiteral | None | Unset = UNSET,
        tools: list[ToolPermission] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PermissionPolicyView:
        """`PUT /api/dev/workstations/{id}/agent/permission-policy`.

        :param tools: Explicit per-tool policy. Used when `preset` is absent."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/dev/workstations/{id}/agent/permission-policy",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    UpdatePermissionPolicyRequest(
                        preset=t.cast("PolicyPreset | None | Unset", preset),
                        tools=tools,
                    ),
                    UpdatePermissionPolicyRequest,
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
        return decode_response(response, PermissionPolicyView)

    def agent_permission_policy_reset_session_dev_workstation(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/permission-policy/reset-session`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/permission-policy/reset-session",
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

    def list_dev_workstation_agent_permissions(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PendingPermission]:
        """`GET /api/dev/workstations/{id}/agent/permissions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/permissions",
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
        return decode_response(response, list[PendingPermission])

    def list_dev_workstation_agent_questions(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PendingQuestion]:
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

    def reject_dev_workstation_agent_question(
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

    def reply_dev_workstation_agent_question(
        self,
        id: UUID,
        rid: str,
        *,
        answers: list[list[str]],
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

    def list_dev_workstation_agent_sessions(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SessionSummary]:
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

    def create_dev_workstation_agent_session(
        self,
        id: UUID,
        *,
        catalog_id: str,
        workspace: SessionWorkspaceRequest | None | Unset = UNSET,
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

    def delete_dev_workstation_agent_session(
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

    def abort_dev_workstation_agent_session(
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

    def compact_dev_workstation_agent_session(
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

    def list_dev_workstation_agent_session_messages(
        self,
        id: UUID,
        sid: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[NormalizedMessage]:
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

    def create_dev_workstation_agent_session_message(
        self,
        id: UUID,
        sid: str,
        *,
        content: str,
        agent: str | None | Unset = UNSET,
        attachments: list[MessageAttachment] | None = None,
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
        :param model: Model to run this turn on, as "providerID/modelID" (e.g. "openrouter/anthropic/claude-3.5-sonnet"). Split on the FIRST slash. Omitted → opencode uses the workstation default model."""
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

    def retrieve_dev_workstation_agent_session_message_part_content(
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
    ) -> bytes:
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
        return response.content

    def reply_dev_workstation_agent_session_permission(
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
                        reply=t.cast("PermissionReply", reply),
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

    def list_dev_workstation_agent_workspaces(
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

    def agent_workspaces_prepare_dev_workstation(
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


class DevWorkstationsAgentChatWithRawResponse:
    """The methods of :class:`DevWorkstationsAgentChat`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsAgentChat) -> None:
        self.list_dev_workstation_agent_catalog = to_raw_response_wrapper(
            resource.list_dev_workstation_agent_catalog
        )
        self.list_dev_workstation_agent_files = to_raw_response_wrapper(
            resource.list_dev_workstation_agent_files
        )
        self.list_dev_workstation_agent_models = to_raw_response_wrapper(
            resource.list_dev_workstation_agent_models
        )
        self.list_dev_workstation_agent_modes = to_raw_response_wrapper(
            resource.list_dev_workstation_agent_modes
        )
        self.retrieve_dev_workstation_agent_permission_policy = to_raw_response_wrapper(
            resource.retrieve_dev_workstation_agent_permission_policy
        )
        self.update_dev_workstation_agent_permission_policy = to_raw_response_wrapper(
            resource.update_dev_workstation_agent_permission_policy
        )
        self.agent_permission_policy_reset_session_dev_workstation = (
            to_raw_response_wrapper(
                resource.agent_permission_policy_reset_session_dev_workstation
            )
        )
        self.list_dev_workstation_agent_permissions = to_raw_response_wrapper(
            resource.list_dev_workstation_agent_permissions
        )
        self.list_dev_workstation_agent_questions = to_raw_response_wrapper(
            resource.list_dev_workstation_agent_questions
        )
        self.reject_dev_workstation_agent_question = to_raw_response_wrapper(
            resource.reject_dev_workstation_agent_question
        )
        self.reply_dev_workstation_agent_question = to_raw_response_wrapper(
            resource.reply_dev_workstation_agent_question
        )
        self.list_dev_workstation_agent_sessions = to_raw_response_wrapper(
            resource.list_dev_workstation_agent_sessions
        )
        self.create_dev_workstation_agent_session = to_raw_response_wrapper(
            resource.create_dev_workstation_agent_session
        )
        self.delete_dev_workstation_agent_session = to_raw_response_wrapper(
            resource.delete_dev_workstation_agent_session
        )
        self.abort_dev_workstation_agent_session = to_raw_response_wrapper(
            resource.abort_dev_workstation_agent_session
        )
        self.compact_dev_workstation_agent_session = to_raw_response_wrapper(
            resource.compact_dev_workstation_agent_session
        )
        self.list_dev_workstation_agent_session_messages = to_raw_response_wrapper(
            resource.list_dev_workstation_agent_session_messages
        )
        self.create_dev_workstation_agent_session_message = to_raw_response_wrapper(
            resource.create_dev_workstation_agent_session_message
        )
        self.retrieve_dev_workstation_agent_session_message_part_content = (
            to_raw_response_wrapper(
                resource.retrieve_dev_workstation_agent_session_message_part_content
            )
        )
        self.reply_dev_workstation_agent_session_permission = to_raw_response_wrapper(
            resource.reply_dev_workstation_agent_session_permission
        )
        self.list_dev_workstation_agent_workspaces = to_raw_response_wrapper(
            resource.list_dev_workstation_agent_workspaces
        )
        self.agent_workspaces_prepare_dev_workstation = to_raw_response_wrapper(
            resource.agent_workspaces_prepare_dev_workstation
        )
