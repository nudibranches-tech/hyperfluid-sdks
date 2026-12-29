# this file is @generated
"""Code sessions API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AgentMode,
    AttachmentRef,
    AuthorizePreviewResponse,
    CodeAbortResponse,
    CodeChanges,
    CodeCommandOutput,
    CodeContextUsage,
    CodeHandoffInput,
    CodePermissionModeDto,
    CodePermissionModeDtoLiteral,
    CodePullRequestRequest,
    CodePullRequestResponse,
    CodeRepositoryInput,
    CodeSecretRefDto,
    CodeSessionNetwork,
    CodeSessionResources,
    CodeSessionResponse,
    CodeSessionScope,
    CodeSessionScopeLiteral,
    CodeSessionSummary,
    CodeSlashCommand,
    CodeVisibilityDto,
    CodeVisibilityDtoLiteral,
    CreateCodeSessionRequest,
    ForkCodeSessionRequest,
    PreviewPortsResponse,
    UpdateCodeSessionRequest,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    UploadContent,
)
from .code_sessions_access_asks import (
    AsyncCodeSessionsAccessAsks,
    AsyncCodeSessionsAccessAsksWithRawResponse,
    CodeSessionsAccessAsks,
    CodeSessionsAccessAsksWithRawResponse,
)
from .code_sessions_background import (
    AsyncCodeSessionsBackground,
    AsyncCodeSessionsBackgroundWithRawResponse,
    CodeSessionsBackground,
    CodeSessionsBackgroundWithRawResponse,
)
from .code_sessions_by_name import (
    AsyncCodeSessionsByName,
    AsyncCodeSessionsByNameWithRawResponse,
    CodeSessionsByName,
    CodeSessionsByNameWithRawResponse,
)
from .code_sessions_files import (
    AsyncCodeSessionsFiles,
    AsyncCodeSessionsFilesWithRawResponse,
    CodeSessionsFiles,
    CodeSessionsFilesWithRawResponse,
)
from .code_sessions_messages import (
    AsyncCodeSessionsMessages,
    AsyncCodeSessionsMessagesWithRawResponse,
    CodeSessionsMessages,
    CodeSessionsMessagesWithRawResponse,
)
from .code_sessions_permissions import (
    AsyncCodeSessionsPermissions,
    AsyncCodeSessionsPermissionsWithRawResponse,
    CodeSessionsPermissions,
    CodeSessionsPermissionsWithRawResponse,
)
from .code_sessions_questions import (
    AsyncCodeSessionsQuestions,
    AsyncCodeSessionsQuestionsWithRawResponse,
    CodeSessionsQuestions,
    CodeSessionsQuestionsWithRawResponse,
)
from .code_sessions_queue import (
    AsyncCodeSessionsQueue,
    AsyncCodeSessionsQueueWithRawResponse,
    CodeSessionsQueue,
    CodeSessionsQueueWithRawResponse,
)
from .code_sessions_subagents import (
    AsyncCodeSessionsSubagents,
    AsyncCodeSessionsSubagentsWithRawResponse,
    CodeSessionsSubagents,
    CodeSessionsSubagentsWithRawResponse,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)

if t.TYPE_CHECKING:
    from ..models import (
        CodeHandoffInputParam,
        CodeRepositoryInputParam,
        CodeSecretRefDtoParam,
    )


class AsyncCodeSessions(ApiBaseAsync):
    """Code sessions API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCodeSessionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCodeSessionsWithRawResponse(self)

    @functools.cached_property
    def access_asks(self) -> AsyncCodeSessionsAccessAsks:
        """The access asks API."""
        return AsyncCodeSessionsAccessAsks(self._cfg, self._httpx_client)

    @functools.cached_property
    def background(self) -> AsyncCodeSessionsBackground:
        """The background API."""
        return AsyncCodeSessionsBackground(self._cfg, self._httpx_client)

    @functools.cached_property
    def by_name(self) -> AsyncCodeSessionsByName:
        """The by name API."""
        return AsyncCodeSessionsByName(self._cfg, self._httpx_client)

    @functools.cached_property
    def files(self) -> AsyncCodeSessionsFiles:
        """The files API."""
        return AsyncCodeSessionsFiles(self._cfg, self._httpx_client)

    @functools.cached_property
    def messages(self) -> AsyncCodeSessionsMessages:
        """The messages API."""
        return AsyncCodeSessionsMessages(self._cfg, self._httpx_client)

    @functools.cached_property
    def permissions(self) -> AsyncCodeSessionsPermissions:
        """The permissions API."""
        return AsyncCodeSessionsPermissions(self._cfg, self._httpx_client)

    @functools.cached_property
    def questions(self) -> AsyncCodeSessionsQuestions:
        """The questions API."""
        return AsyncCodeSessionsQuestions(self._cfg, self._httpx_client)

    @functools.cached_property
    def queue(self) -> AsyncCodeSessionsQueue:
        """The queue API."""
        return AsyncCodeSessionsQueue(self._cfg, self._httpx_client)

    @functools.cached_property
    def subagents(self) -> AsyncCodeSessionsSubagents:
        """The subagents API."""
        return AsyncCodeSessionsSubagents(self._cfg, self._httpx_client)

    async def code_list_organization_sessions(
        self,
        organization_id: UUID,
        *,
        scope: CodeSessionScope | CodeSessionScopeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[CodeSessionSummary]:
        """`GET /api/v1/organizations/{organization_id}/code/sessions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/code/sessions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "scope": scope,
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
        return decode_response(response, list[CodeSessionSummary])

    async def code_list_sessions(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        scope: CodeSessionScope | CodeSessionScopeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[CodeSessionSummary]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "scope": scope,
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
        return decode_response(response, list[CodeSessionSummary])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        agent: str | None | Unset = UNSET,
        effort: str | None | Unset = UNSET,
        handoff: CodeHandoffInput | CodeHandoffInputParam | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        permission_mode: CodePermissionModeDto
        | CodePermissionModeDtoLiteral
        | None
        | Unset = UNSET,
        profile: str | None | Unset = UNSET,
        prompt: str | None = None,
        prompt_follows: bool | None = None,
        repositories: t.Sequence[CodeRepositoryInput | CodeRepositoryInputParam]
        | None = None,
        visibility: CodeVisibilityDto | CodeVisibilityDtoLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeSessionResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions`.

        :param agent: opencode agent (`build`, `plan`…).
        :param effort: One of the model's `efforts`.
        :param model: `<provider>/<model>` from the models list.
        :param profile: Sandbox profile name; absent = the built-in Default.
        :param prompt: The first prompt; it also names the session and its working branch. Empty with `handoff`, which brings its own, or with `prompt_follows`.
        :param prompt_follows: The first prompt carries files, which can only be uploaded to a session that exists: `prompt` still names the session, but is not queued or recorded here, and the caller sends it (with the files' references) to the new session once they are uploaded.
        :param repositories: At most 10, on any hosts; empty = a scratch sandbox with an empty workspace. The first is the primary one."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateCodeSessionRequest(
                        agent=agent,
                        effort=effort,
                        handoff=handoff,
                        model=model,
                        permission_mode=permission_mode,
                        profile=profile,
                        prompt=prompt,
                        prompt_follows=prompt_follows,
                        repositories=repositories,
                        visibility=visibility,
                    ),
                    CreateCodeSessionRequest,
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
        return decode_response(response, CodeSessionResponse)

    async def retrieve(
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
    ) -> CodeSessionResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}",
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
        return decode_response(response, CodeSessionResponse)

    async def delete(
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
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}",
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

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        add_repositories: t.Sequence[CodeRepositoryInput | CodeRepositoryInputParam]
        | None = None,
        permission_mode: CodePermissionModeDto
        | CodePermissionModeDtoLiteral
        | None
        | Unset = UNSET,
        suspended: bool | None | Unset = UNSET,
        title: str | None | Unset = UNSET,
        visibility: CodeVisibilityDto | CodeVisibilityDtoLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeSessionResponse:
        """`PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}`.

        :param add_repositories: Repositories to add, validated as on create (10 in all at most, each with a credential serving its host). The sandbox clones them when it next starts, between turns; `repositories[].cloned` reports it.
        :param suspended: `true` puts the sandbox to sleep, `false` wakes it.
        :param title: A rename: the title opencode generates never replaces it."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}",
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
                    UpdateCodeSessionRequest(
                        add_repositories=add_repositories,
                        permission_mode=permission_mode,
                        suspended=suspended,
                        title=title,
                        visibility=visibility,
                    ),
                    UpdateCodeSessionRequest,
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
        return decode_response(response, CodeSessionResponse)

    async def abort(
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
    ) -> CodeAbortResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort",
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
        return decode_response(response, CodeAbortResponse)

    async def list_agents(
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
    ) -> list[AgentMode]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents",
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
        return decode_response(response, list[AgentMode])

    async def create_attachment(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        body: UploadContent,
        *,
        name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AttachmentRef:
        """Upload one file into the session's sandbox, to refer to it in a prompt.

        The request wakes a sleeping sandbox and waits up to two minutes for it to
        accept prompts; a sandbox still not ready is a 409 `SESSION_NOT_READY`,
        answered before the body is read, and the browser sends the file again.

        :param name: The file's name as the user knows it. Cleaned of separators, control and invisible characters and leading dots; the response gives the name kept."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/attachments",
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
                query_params=serialize_query_params(
                    {
                        "name": name,
                    },
                ),
                upload_body=body,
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
        return decode_response(response, AttachmentRef)

    async def list_changes(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        repository: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeChanges:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes`.

        :param repository: The repository name; absent = the primary (first) one."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes",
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
                query_params=serialize_query_params(
                    {
                        "repository": repository,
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
        return decode_response(response, CodeChanges)

    async def list_commands(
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
    ) -> list[CodeSlashCommand]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands",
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
        return decode_response(response, list[CodeSlashCommand])

    async def compact(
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
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact",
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

    async def retrieve_context(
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
    ) -> CodeContextUsage:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context",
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
        return decode_response(response, CodeContextUsage)

    async def fork(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        agent: str | None | Unset = UNSET,
        credentials: t.Mapping[str, CodeSecretRefDto | CodeSecretRefDtoParam]
        | None = None,
        effort: str | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        permission_mode: CodePermissionModeDto
        | CodePermissionModeDtoLiteral
        | None
        | Unset = UNSET,
        profile: str | None | Unset = UNSET,
        prompt: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeSessionResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork`.

        :param credentials: Your own credential per repository name. Required for each credentialed repository of another member's session (theirs never follows the fork) unless it is on the in-cluster forge; the owner's fork keeps the source's.
        :param profile: Sandbox profile name, one the caller may use; absent = the built-in Default, never the source's.
        :param prompt: Optional first prompt of the fork, queued until it is ready."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork",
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
                    ForkCodeSessionRequest(
                        agent=agent,
                        credentials=credentials,
                        effort=effort,
                        model=model,
                        permission_mode=permission_mode,
                        profile=profile,
                        prompt=prompt,
                    ),
                    ForkCodeSessionRequest,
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
        return decode_response(response, CodeSessionResponse)

    async def retrieve_network(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        since_secs: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeSessionNetwork:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network`.

        :param since_secs: Lookback of `blocked`, in seconds. Default 900, at most 3600."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network",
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
                query_params=serialize_query_params(
                    {
                        "since_secs": since_secs,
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
        return decode_response(response, CodeSessionNetwork)

    async def list_ports(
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
    ) -> PreviewPortsResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports",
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
        return decode_response(response, PreviewPortsResponse)

    async def update_preview_authorize(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        port: int,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AuthorizePreviewResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}",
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
                    "port": encode_path_param("port", port, "simple", False),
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
        return decode_response(response, AuthorizePreviewResponse)

    async def pull_request(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        body: str | None | Unset = UNSET,
        draft: bool | None | Unset = UNSET,
        repository: str | None | Unset = UNSET,
        title: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodePullRequestResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request`.

        :param draft: Open it as a draft (GitHub draft; `Draft:` title on GitLab, `WIP:` on Forgejo).
        :param repository: The repository name; absent = the primary (first) one.
        :param title: Defaults to the session title. Also the message of the commit that takes the uncommitted work."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request",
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
                    CodePullRequestRequest(
                        body=body,
                        draft=draft,
                        repository=repository,
                        title=title,
                    ),
                    CodePullRequestRequest,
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
        return decode_response(response, CodePullRequestResponse)

    async def list_resources(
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
    ) -> CodeSessionResources:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources",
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
        return decode_response(response, CodeSessionResources)

    async def retry(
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
    ) -> CodeSessionResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry",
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
        return decode_response(response, CodeSessionResponse)

    async def retrieve_shell_output(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        command_id: str,
        *,
        cursor: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeCommandOutput:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output`.

        :param cursor: Read what was printed since: the `cursor` of the previous read. Absent = from the start."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output",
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
                    "command_id": command_id,
                },
                query_params=serialize_query_params(
                    {
                        "cursor": cursor,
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
        return decode_response(response, CodeCommandOutput)


class AsyncCodeSessionsWithRawResponse:
    """The methods of :class:`AsyncCodeSessions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCodeSessions) -> None:
        self._resource = resource
        self.code_list_organization_sessions = async_to_raw_response_wrapper(
            resource.code_list_organization_sessions
        )
        self.code_list_sessions = async_to_raw_response_wrapper(
            resource.code_list_sessions
        )
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.abort = async_to_raw_response_wrapper(resource.abort)
        self.list_agents = async_to_raw_response_wrapper(resource.list_agents)
        self.create_attachment = async_to_raw_response_wrapper(
            resource.create_attachment
        )
        self.list_changes = async_to_raw_response_wrapper(resource.list_changes)
        self.list_commands = async_to_raw_response_wrapper(resource.list_commands)
        self.compact = async_to_raw_response_wrapper(resource.compact)
        self.retrieve_context = async_to_raw_response_wrapper(resource.retrieve_context)
        self.fork = async_to_raw_response_wrapper(resource.fork)
        self.retrieve_network = async_to_raw_response_wrapper(resource.retrieve_network)
        self.list_ports = async_to_raw_response_wrapper(resource.list_ports)
        self.update_preview_authorize = async_to_raw_response_wrapper(
            resource.update_preview_authorize
        )
        self.pull_request = async_to_raw_response_wrapper(resource.pull_request)
        self.list_resources = async_to_raw_response_wrapper(resource.list_resources)
        self.retry = async_to_raw_response_wrapper(resource.retry)
        self.retrieve_shell_output = async_to_raw_response_wrapper(
            resource.retrieve_shell_output
        )

    @property
    def access_asks(self) -> AsyncCodeSessionsAccessAsksWithRawResponse:
        """The access asks API."""
        return AsyncCodeSessionsAccessAsksWithRawResponse(self._resource.access_asks)

    @property
    def background(self) -> AsyncCodeSessionsBackgroundWithRawResponse:
        """The background API."""
        return AsyncCodeSessionsBackgroundWithRawResponse(self._resource.background)

    @property
    def by_name(self) -> AsyncCodeSessionsByNameWithRawResponse:
        """The by name API."""
        return AsyncCodeSessionsByNameWithRawResponse(self._resource.by_name)

    @property
    def files(self) -> AsyncCodeSessionsFilesWithRawResponse:
        """The files API."""
        return AsyncCodeSessionsFilesWithRawResponse(self._resource.files)

    @property
    def messages(self) -> AsyncCodeSessionsMessagesWithRawResponse:
        """The messages API."""
        return AsyncCodeSessionsMessagesWithRawResponse(self._resource.messages)

    @property
    def permissions(self) -> AsyncCodeSessionsPermissionsWithRawResponse:
        """The permissions API."""
        return AsyncCodeSessionsPermissionsWithRawResponse(self._resource.permissions)

    @property
    def questions(self) -> AsyncCodeSessionsQuestionsWithRawResponse:
        """The questions API."""
        return AsyncCodeSessionsQuestionsWithRawResponse(self._resource.questions)

    @property
    def queue(self) -> AsyncCodeSessionsQueueWithRawResponse:
        """The queue API."""
        return AsyncCodeSessionsQueueWithRawResponse(self._resource.queue)

    @property
    def subagents(self) -> AsyncCodeSessionsSubagentsWithRawResponse:
        """The subagents API."""
        return AsyncCodeSessionsSubagentsWithRawResponse(self._resource.subagents)


class CodeSessions(ApiBaseSync):
    """Code sessions API."""

    @property
    def with_raw_response(self) -> CodeSessionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CodeSessionsWithRawResponse(self)

    @functools.cached_property
    def access_asks(self) -> CodeSessionsAccessAsks:
        """The access asks API."""
        return CodeSessionsAccessAsks(self._cfg, self._httpx_client)

    @functools.cached_property
    def background(self) -> CodeSessionsBackground:
        """The background API."""
        return CodeSessionsBackground(self._cfg, self._httpx_client)

    @functools.cached_property
    def by_name(self) -> CodeSessionsByName:
        """The by name API."""
        return CodeSessionsByName(self._cfg, self._httpx_client)

    @functools.cached_property
    def files(self) -> CodeSessionsFiles:
        """The files API."""
        return CodeSessionsFiles(self._cfg, self._httpx_client)

    @functools.cached_property
    def messages(self) -> CodeSessionsMessages:
        """The messages API."""
        return CodeSessionsMessages(self._cfg, self._httpx_client)

    @functools.cached_property
    def permissions(self) -> CodeSessionsPermissions:
        """The permissions API."""
        return CodeSessionsPermissions(self._cfg, self._httpx_client)

    @functools.cached_property
    def questions(self) -> CodeSessionsQuestions:
        """The questions API."""
        return CodeSessionsQuestions(self._cfg, self._httpx_client)

    @functools.cached_property
    def queue(self) -> CodeSessionsQueue:
        """The queue API."""
        return CodeSessionsQueue(self._cfg, self._httpx_client)

    @functools.cached_property
    def subagents(self) -> CodeSessionsSubagents:
        """The subagents API."""
        return CodeSessionsSubagents(self._cfg, self._httpx_client)

    def code_list_organization_sessions(
        self,
        organization_id: UUID,
        *,
        scope: CodeSessionScope | CodeSessionScopeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[CodeSessionSummary]:
        """`GET /api/v1/organizations/{organization_id}/code/sessions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/code/sessions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "scope": scope,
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
        return decode_response(response, list[CodeSessionSummary])

    def code_list_sessions(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        scope: CodeSessionScope | CodeSessionScopeLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[CodeSessionSummary]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "scope": scope,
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
        return decode_response(response, list[CodeSessionSummary])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        agent: str | None | Unset = UNSET,
        effort: str | None | Unset = UNSET,
        handoff: CodeHandoffInput | CodeHandoffInputParam | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        permission_mode: CodePermissionModeDto
        | CodePermissionModeDtoLiteral
        | None
        | Unset = UNSET,
        profile: str | None | Unset = UNSET,
        prompt: str | None = None,
        prompt_follows: bool | None = None,
        repositories: t.Sequence[CodeRepositoryInput | CodeRepositoryInputParam]
        | None = None,
        visibility: CodeVisibilityDto | CodeVisibilityDtoLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeSessionResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions`.

        :param agent: opencode agent (`build`, `plan`…).
        :param effort: One of the model's `efforts`.
        :param model: `<provider>/<model>` from the models list.
        :param profile: Sandbox profile name; absent = the built-in Default.
        :param prompt: The first prompt; it also names the session and its working branch. Empty with `handoff`, which brings its own, or with `prompt_follows`.
        :param prompt_follows: The first prompt carries files, which can only be uploaded to a session that exists: `prompt` still names the session, but is not queued or recorded here, and the caller sends it (with the files' references) to the new session once they are uploaded.
        :param repositories: At most 10, on any hosts; empty = a scratch sandbox with an empty workspace. The first is the primary one."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateCodeSessionRequest(
                        agent=agent,
                        effort=effort,
                        handoff=handoff,
                        model=model,
                        permission_mode=permission_mode,
                        profile=profile,
                        prompt=prompt,
                        prompt_follows=prompt_follows,
                        repositories=repositories,
                        visibility=visibility,
                    ),
                    CreateCodeSessionRequest,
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
        return decode_response(response, CodeSessionResponse)

    def retrieve(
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
    ) -> CodeSessionResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}",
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
        return decode_response(response, CodeSessionResponse)

    def delete(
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
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}",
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

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        add_repositories: t.Sequence[CodeRepositoryInput | CodeRepositoryInputParam]
        | None = None,
        permission_mode: CodePermissionModeDto
        | CodePermissionModeDtoLiteral
        | None
        | Unset = UNSET,
        suspended: bool | None | Unset = UNSET,
        title: str | None | Unset = UNSET,
        visibility: CodeVisibilityDto | CodeVisibilityDtoLiteral | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeSessionResponse:
        """`PATCH /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}`.

        :param add_repositories: Repositories to add, validated as on create (10 in all at most, each with a credential serving its host). The sandbox clones them when it next starts, between turns; `repositories[].cloned` reports it.
        :param suspended: `true` puts the sandbox to sleep, `false` wakes it.
        :param title: A rename: the title opencode generates never replaces it."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}",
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
                    UpdateCodeSessionRequest(
                        add_repositories=add_repositories,
                        permission_mode=permission_mode,
                        suspended=suspended,
                        title=title,
                        visibility=visibility,
                    ),
                    UpdateCodeSessionRequest,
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
        return decode_response(response, CodeSessionResponse)

    def abort(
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
    ) -> CodeAbortResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/abort",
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
        return decode_response(response, CodeAbortResponse)

    def list_agents(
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
    ) -> list[AgentMode]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/agents",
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
        return decode_response(response, list[AgentMode])

    def create_attachment(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        body: UploadContent,
        *,
        name: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AttachmentRef:
        """Upload one file into the session's sandbox, to refer to it in a prompt.

        The request wakes a sleeping sandbox and waits up to two minutes for it to
        accept prompts; a sandbox still not ready is a 409 `SESSION_NOT_READY`,
        answered before the body is read, and the browser sends the file again.

        :param name: The file's name as the user knows it. Cleaned of separators, control and invisible characters and leading dots; the response gives the name kept."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/attachments",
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
                query_params=serialize_query_params(
                    {
                        "name": name,
                    },
                ),
                upload_body=body,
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
        return decode_response(response, AttachmentRef)

    def list_changes(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        repository: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeChanges:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes`.

        :param repository: The repository name; absent = the primary (first) one."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/changes",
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
                query_params=serialize_query_params(
                    {
                        "repository": repository,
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
        return decode_response(response, CodeChanges)

    def list_commands(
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
    ) -> list[CodeSlashCommand]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/commands",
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
        return decode_response(response, list[CodeSlashCommand])

    def compact(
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
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/compact",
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

    def retrieve_context(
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
    ) -> CodeContextUsage:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/context",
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
        return decode_response(response, CodeContextUsage)

    def fork(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        agent: str | None | Unset = UNSET,
        credentials: t.Mapping[str, CodeSecretRefDto | CodeSecretRefDtoParam]
        | None = None,
        effort: str | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        permission_mode: CodePermissionModeDto
        | CodePermissionModeDtoLiteral
        | None
        | Unset = UNSET,
        profile: str | None | Unset = UNSET,
        prompt: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeSessionResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork`.

        :param credentials: Your own credential per repository name. Required for each credentialed repository of another member's session (theirs never follows the fork) unless it is on the in-cluster forge; the owner's fork keeps the source's.
        :param profile: Sandbox profile name, one the caller may use; absent = the built-in Default, never the source's.
        :param prompt: Optional first prompt of the fork, queued until it is ready."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/fork",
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
                    ForkCodeSessionRequest(
                        agent=agent,
                        credentials=credentials,
                        effort=effort,
                        model=model,
                        permission_mode=permission_mode,
                        profile=profile,
                        prompt=prompt,
                    ),
                    ForkCodeSessionRequest,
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
        return decode_response(response, CodeSessionResponse)

    def retrieve_network(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        since_secs: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeSessionNetwork:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network`.

        :param since_secs: Lookback of `blocked`, in seconds. Default 900, at most 3600."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/network",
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
                query_params=serialize_query_params(
                    {
                        "since_secs": since_secs,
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
        return decode_response(response, CodeSessionNetwork)

    def list_ports(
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
    ) -> PreviewPortsResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/ports",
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
        return decode_response(response, PreviewPortsResponse)

    def update_preview_authorize(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        port: int,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AuthorizePreviewResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/preview-authorize/{port}",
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
                    "port": encode_path_param("port", port, "simple", False),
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
        return decode_response(response, AuthorizePreviewResponse)

    def pull_request(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        body: str | None | Unset = UNSET,
        draft: bool | None | Unset = UNSET,
        repository: str | None | Unset = UNSET,
        title: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodePullRequestResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request`.

        :param draft: Open it as a draft (GitHub draft; `Draft:` title on GitLab, `WIP:` on Forgejo).
        :param repository: The repository name; absent = the primary (first) one.
        :param title: Defaults to the session title. Also the message of the commit that takes the uncommitted work."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/pull-request",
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
                    CodePullRequestRequest(
                        body=body,
                        draft=draft,
                        repository=repository,
                        title=title,
                    ),
                    CodePullRequestRequest,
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
        return decode_response(response, CodePullRequestResponse)

    def list_resources(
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
    ) -> CodeSessionResources:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/resources",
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
        return decode_response(response, CodeSessionResources)

    def retry(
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
    ) -> CodeSessionResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/retry",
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
        return decode_response(response, CodeSessionResponse)

    def retrieve_shell_output(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        command_id: str,
        *,
        cursor: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeCommandOutput:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output`.

        :param cursor: Read what was printed since: the `cursor` of the previous read. Absent = from the start."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/shell/{command_id}/output",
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
                    "command_id": command_id,
                },
                query_params=serialize_query_params(
                    {
                        "cursor": cursor,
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
        return decode_response(response, CodeCommandOutput)


class CodeSessionsWithRawResponse:
    """The methods of :class:`CodeSessions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CodeSessions) -> None:
        self._resource = resource
        self.code_list_organization_sessions = to_raw_response_wrapper(
            resource.code_list_organization_sessions
        )
        self.code_list_sessions = to_raw_response_wrapper(resource.code_list_sessions)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
        self.abort = to_raw_response_wrapper(resource.abort)
        self.list_agents = to_raw_response_wrapper(resource.list_agents)
        self.create_attachment = to_raw_response_wrapper(resource.create_attachment)
        self.list_changes = to_raw_response_wrapper(resource.list_changes)
        self.list_commands = to_raw_response_wrapper(resource.list_commands)
        self.compact = to_raw_response_wrapper(resource.compact)
        self.retrieve_context = to_raw_response_wrapper(resource.retrieve_context)
        self.fork = to_raw_response_wrapper(resource.fork)
        self.retrieve_network = to_raw_response_wrapper(resource.retrieve_network)
        self.list_ports = to_raw_response_wrapper(resource.list_ports)
        self.update_preview_authorize = to_raw_response_wrapper(
            resource.update_preview_authorize
        )
        self.pull_request = to_raw_response_wrapper(resource.pull_request)
        self.list_resources = to_raw_response_wrapper(resource.list_resources)
        self.retry = to_raw_response_wrapper(resource.retry)
        self.retrieve_shell_output = to_raw_response_wrapper(
            resource.retrieve_shell_output
        )

    @property
    def access_asks(self) -> CodeSessionsAccessAsksWithRawResponse:
        """The access asks API."""
        return CodeSessionsAccessAsksWithRawResponse(self._resource.access_asks)

    @property
    def background(self) -> CodeSessionsBackgroundWithRawResponse:
        """The background API."""
        return CodeSessionsBackgroundWithRawResponse(self._resource.background)

    @property
    def by_name(self) -> CodeSessionsByNameWithRawResponse:
        """The by name API."""
        return CodeSessionsByNameWithRawResponse(self._resource.by_name)

    @property
    def files(self) -> CodeSessionsFilesWithRawResponse:
        """The files API."""
        return CodeSessionsFilesWithRawResponse(self._resource.files)

    @property
    def messages(self) -> CodeSessionsMessagesWithRawResponse:
        """The messages API."""
        return CodeSessionsMessagesWithRawResponse(self._resource.messages)

    @property
    def permissions(self) -> CodeSessionsPermissionsWithRawResponse:
        """The permissions API."""
        return CodeSessionsPermissionsWithRawResponse(self._resource.permissions)

    @property
    def questions(self) -> CodeSessionsQuestionsWithRawResponse:
        """The questions API."""
        return CodeSessionsQuestionsWithRawResponse(self._resource.questions)

    @property
    def queue(self) -> CodeSessionsQueueWithRawResponse:
        """The queue API."""
        return CodeSessionsQueueWithRawResponse(self._resource.queue)

    @property
    def subagents(self) -> CodeSessionsSubagentsWithRawResponse:
        """The subagents API."""
        return CodeSessionsSubagentsWithRawResponse(self._resource.subagents)
