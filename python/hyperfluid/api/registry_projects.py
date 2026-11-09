# this file is @generated
"""Registry projects API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateRegistryProjectRequestBody,
    RegistryProjectResponse,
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


class AsyncRegistryProjects(ApiBaseAsync):
    """Registry projects API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRegistryProjectsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRegistryProjectsWithRawResponse(self)

    async def list_organization_harbor_registry_projects(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[RegistryProjectResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[RegistryProjectResponse])

    async def create_organization_harbor_registry_project(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryProjectResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects`.

        :param name: The `<project>` path segment in `<harbor>/<project>/<image>`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateRegistryProjectRequestBody(
                        description=description,
                        name=name,
                    ),
                    CreateRegistryProjectRequestBody,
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
        return decode_response(response, RegistryProjectResponse)

    async def retrieve_organization_harbor_registry_project(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryProjectResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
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
        return decode_response(response, RegistryProjectResponse)

    async def delete_organization_harbor_registry_project(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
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


class AsyncRegistryProjectsWithRawResponse:
    """The methods of :class:`AsyncRegistryProjects`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRegistryProjects) -> None:
        self.list_organization_harbor_registry_projects = async_to_raw_response_wrapper(
            resource.list_organization_harbor_registry_projects
        )
        self.create_organization_harbor_registry_project = (
            async_to_raw_response_wrapper(
                resource.create_organization_harbor_registry_project
            )
        )
        self.retrieve_organization_harbor_registry_project = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_harbor_registry_project
            )
        )
        self.delete_organization_harbor_registry_project = (
            async_to_raw_response_wrapper(
                resource.delete_organization_harbor_registry_project
            )
        )


class RegistryProjects(ApiBaseSync):
    """Registry projects API."""

    @property
    def with_raw_response(self) -> RegistryProjectsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RegistryProjectsWithRawResponse(self)

    def list_organization_harbor_registry_projects(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[RegistryProjectResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[RegistryProjectResponse])

    def create_organization_harbor_registry_project(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryProjectResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects`.

        :param name: The `<project>` path segment in `<harbor>/<project>/<image>`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateRegistryProjectRequestBody(
                        description=description,
                        name=name,
                    ),
                    CreateRegistryProjectRequestBody,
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
        return decode_response(response, RegistryProjectResponse)

    def retrieve_organization_harbor_registry_project(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RegistryProjectResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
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
        return decode_response(response, RegistryProjectResponse)

    def delete_organization_harbor_registry_project(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        project_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/registry/projects/{project_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "project_id": encode_path_param(
                        "project_id", project_id, "simple", False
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


class RegistryProjectsWithRawResponse:
    """The methods of :class:`RegistryProjects`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RegistryProjects) -> None:
        self.list_organization_harbor_registry_projects = to_raw_response_wrapper(
            resource.list_organization_harbor_registry_projects
        )
        self.create_organization_harbor_registry_project = to_raw_response_wrapper(
            resource.create_organization_harbor_registry_project
        )
        self.retrieve_organization_harbor_registry_project = to_raw_response_wrapper(
            resource.retrieve_organization_harbor_registry_project
        )
        self.delete_organization_harbor_registry_project = to_raw_response_wrapper(
            resource.delete_organization_harbor_registry_project
        )
