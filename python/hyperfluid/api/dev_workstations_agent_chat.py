# this file is @generated
"""Dev workstations agent chat API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AgentMode,
    CatalogItem,
    ModelOption,
    PendingPermission,
    WorkstationFile,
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
    serialize_query_params,
)
from .dev_workstations_agent_chat_permission_policy import (
    AsyncDevWorkstationsAgentChatPermissionPolicy,
    AsyncDevWorkstationsAgentChatPermissionPolicyWithRawResponse,
    DevWorkstationsAgentChatPermissionPolicy,
    DevWorkstationsAgentChatPermissionPolicyWithRawResponse,
)
from .dev_workstations_agent_chat_questions import (
    AsyncDevWorkstationsAgentChatQuestions,
    AsyncDevWorkstationsAgentChatQuestionsWithRawResponse,
    DevWorkstationsAgentChatQuestions,
    DevWorkstationsAgentChatQuestionsWithRawResponse,
)
from .dev_workstations_agent_chat_sessions import (
    AsyncDevWorkstationsAgentChatSessions,
    AsyncDevWorkstationsAgentChatSessionsWithRawResponse,
    DevWorkstationsAgentChatSessions,
    DevWorkstationsAgentChatSessionsWithRawResponse,
)
from .dev_workstations_agent_chat_workspaces import (
    AsyncDevWorkstationsAgentChatWorkspaces,
    AsyncDevWorkstationsAgentChatWorkspacesWithRawResponse,
    DevWorkstationsAgentChatWorkspaces,
    DevWorkstationsAgentChatWorkspacesWithRawResponse,
)


class AsyncDevWorkstationsAgentChat(ApiBaseAsync):
    """Dev workstations agent chat API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsAgentChatWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsAgentChatWithRawResponse(self)

    @functools.cached_property
    def permission_policy(self) -> AsyncDevWorkstationsAgentChatPermissionPolicy:
        """The permission policy API."""
        return AsyncDevWorkstationsAgentChatPermissionPolicy(
            self._cfg, self._httpx_client
        )

    @functools.cached_property
    def questions(self) -> AsyncDevWorkstationsAgentChatQuestions:
        """The questions API."""
        return AsyncDevWorkstationsAgentChatQuestions(self._cfg, self._httpx_client)

    @functools.cached_property
    def sessions(self) -> AsyncDevWorkstationsAgentChatSessions:
        """The sessions API."""
        return AsyncDevWorkstationsAgentChatSessions(self._cfg, self._httpx_client)

    @functools.cached_property
    def workspaces(self) -> AsyncDevWorkstationsAgentChatWorkspaces:
        """The workspaces API."""
        return AsyncDevWorkstationsAgentChatWorkspaces(self._cfg, self._httpx_client)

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


class AsyncDevWorkstationsAgentChatWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsAgentChat`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsAgentChat) -> None:
        self._resource = resource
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
        self.list_dev_workstation_agent_permissions = async_to_raw_response_wrapper(
            resource.list_dev_workstation_agent_permissions
        )

    @property
    def permission_policy(
        self,
    ) -> AsyncDevWorkstationsAgentChatPermissionPolicyWithRawResponse:
        """The permission policy API."""
        return AsyncDevWorkstationsAgentChatPermissionPolicyWithRawResponse(
            self._resource.permission_policy
        )

    @property
    def questions(self) -> AsyncDevWorkstationsAgentChatQuestionsWithRawResponse:
        """The questions API."""
        return AsyncDevWorkstationsAgentChatQuestionsWithRawResponse(
            self._resource.questions
        )

    @property
    def sessions(self) -> AsyncDevWorkstationsAgentChatSessionsWithRawResponse:
        """The sessions API."""
        return AsyncDevWorkstationsAgentChatSessionsWithRawResponse(
            self._resource.sessions
        )

    @property
    def workspaces(self) -> AsyncDevWorkstationsAgentChatWorkspacesWithRawResponse:
        """The workspaces API."""
        return AsyncDevWorkstationsAgentChatWorkspacesWithRawResponse(
            self._resource.workspaces
        )


class DevWorkstationsAgentChat(ApiBaseSync):
    """Dev workstations agent chat API."""

    @property
    def with_raw_response(self) -> DevWorkstationsAgentChatWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsAgentChatWithRawResponse(self)

    @functools.cached_property
    def permission_policy(self) -> DevWorkstationsAgentChatPermissionPolicy:
        """The permission policy API."""
        return DevWorkstationsAgentChatPermissionPolicy(self._cfg, self._httpx_client)

    @functools.cached_property
    def questions(self) -> DevWorkstationsAgentChatQuestions:
        """The questions API."""
        return DevWorkstationsAgentChatQuestions(self._cfg, self._httpx_client)

    @functools.cached_property
    def sessions(self) -> DevWorkstationsAgentChatSessions:
        """The sessions API."""
        return DevWorkstationsAgentChatSessions(self._cfg, self._httpx_client)

    @functools.cached_property
    def workspaces(self) -> DevWorkstationsAgentChatWorkspaces:
        """The workspaces API."""
        return DevWorkstationsAgentChatWorkspaces(self._cfg, self._httpx_client)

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


class DevWorkstationsAgentChatWithRawResponse:
    """The methods of :class:`DevWorkstationsAgentChat`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsAgentChat) -> None:
        self._resource = resource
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
        self.list_dev_workstation_agent_permissions = to_raw_response_wrapper(
            resource.list_dev_workstation_agent_permissions
        )

    @property
    def permission_policy(
        self,
    ) -> DevWorkstationsAgentChatPermissionPolicyWithRawResponse:
        """The permission policy API."""
        return DevWorkstationsAgentChatPermissionPolicyWithRawResponse(
            self._resource.permission_policy
        )

    @property
    def questions(self) -> DevWorkstationsAgentChatQuestionsWithRawResponse:
        """The questions API."""
        return DevWorkstationsAgentChatQuestionsWithRawResponse(
            self._resource.questions
        )

    @property
    def sessions(self) -> DevWorkstationsAgentChatSessionsWithRawResponse:
        """The sessions API."""
        return DevWorkstationsAgentChatSessionsWithRawResponse(self._resource.sessions)

    @property
    def workspaces(self) -> DevWorkstationsAgentChatWorkspacesWithRawResponse:
        """The workspaces API."""
        return DevWorkstationsAgentChatWorkspacesWithRawResponse(
            self._resource.workspaces
        )
