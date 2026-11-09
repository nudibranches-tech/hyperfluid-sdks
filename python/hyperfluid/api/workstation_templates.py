# this file is @generated
"""Workstation templates API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateWorkstationTemplateRequest,
    UpdateWorkstationTemplateRequest,
    VettedBaseResponse,
    WorkstationTemplateResponse,
    WorkstationTemplateScopeDto,
    WorkstationTemplateScopeDtoLiteral,
    WorkstationToolDto,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
)

if t.TYPE_CHECKING:
    from ..models import (
        WorkstationToolDtoParam,
    )


class AsyncWorkstationTemplates(ApiBaseAsync):
    """Workstation templates API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncWorkstationTemplatesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncWorkstationTemplatesWithRawResponse(self)

    async def list(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[WorkstationTemplateResponse]:
        """List all workstation templates the authenticated user is entitled to see:
        platform templates (visible to all) + org-scoped templates in any of the
        user's orgs + user-scoped templates owned by the user."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/workstation-templates",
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
        return decode_response(response, list[WorkstationTemplateResponse])

    async def create(
        self,
        *,
        base_image: str,
        display_name: str,
        organization_id: UUID,
        scope: WorkstationTemplateScopeDto | WorkstationTemplateScopeDtoLiteral,
        version: str,
        description: str | None | Unset = UNSET,
        icon: str | None | Unset = UNSET,
        language: str | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        script: str | None | Unset = UNSET,
        tooling: t.Sequence[WorkstationToolDto | WorkstationToolDtoParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationTemplateResponse:
        """Create a new org- or user-scoped workstation template.
        Platform-scoped templates are managed via the Helm chart.

        :param base_image: Fully-qualified base image reference. Must be on the vetted-base allow-list (`DEV_WORKSTATION_VETTED_BASE_IMAGES` env, plus the platform default the Helm chart derives from `global.registry`).
        :param display_name: Human-facing catalog name.
        :param icon: URL of the icon shown on the catalog card.
        :param language: Facet badge for catalog filtering (e.g. `"python"`, `"rust"`).
        :param name: Desired CRD name (ASCII, slugified by the server). When absent, the server generates a name from `displayName`.
        :param organization_id: Organization the template is created in. Required for `org` and `user` scopes.
        :param script: Raw, idempotent bash setup script. When non-empty, takes precedence over the `tooling`-generated script.
        :param tooling: High-level tool declarations. Resolved into a setup script by the server when `script` is absent or empty.
        :param version: Semver string (e.g. `"1.0.0"`)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/workstation-templates",
                json_body=to_json_value(
                    CreateWorkstationTemplateRequest(
                        base_image=base_image,
                        description=description,
                        display_name=display_name,
                        icon=icon,
                        language=language,
                        name=name,
                        organization_id=organization_id,
                        scope=scope,
                        script=script,
                        tooling=tooling,
                        version=version,
                    ),
                    CreateWorkstationTemplateRequest,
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
        return decode_response(response, WorkstationTemplateResponse)

    async def list_vetted_bases(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[VettedBaseResponse]:
        """List the base images the template authoring form may offer: the images
        allowed by the `DEV_WORKSTATION_VETTED_BASE_IMAGES` environment variable
        plus the platform default, minus the ones `DEV_WORKSTATION_RETIRED_BASE_IMAGES`
        retired. A retired base stays vetted — a template already on it keeps
        working and stays editable — it is just no longer offered for a new one."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/workstation-templates/vetted-bases",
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
        return decode_response(response, list[VettedBaseResponse])

    async def retrieve(
        self,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationTemplateResponse:
        """Get a single workstation template by its CRD name."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/workstation-templates/{name}",
                path_params={
                    "name": name,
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
        return decode_response(response, WorkstationTemplateResponse)

    async def update(
        self,
        name: str,
        *,
        base_image: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        icon: str | None | Unset = UNSET,
        language: str | None | Unset = UNSET,
        script: str | None | Unset = UNSET,
        tooling: t.Sequence[WorkstationToolDto | WorkstationToolDtoParam]
        | None
        | Unset = UNSET,
        version: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationTemplateResponse:
        """Update an existing workstation template. Only the owning org/user may edit;
        platform templates are immutable via the API.

        :param script: Send an empty string `""` to clear the explicit script and fall back to the tooling-generated one. Absent = do not change the script.
        :param tooling: Replaces the tooling list. When provided (with no `script`), triggers script regeneration from the new tooling."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/workstation-templates/{name}",
                path_params={
                    "name": name,
                },
                json_body=to_json_value(
                    UpdateWorkstationTemplateRequest(
                        base_image=base_image,
                        description=description,
                        display_name=display_name,
                        icon=icon,
                        language=language,
                        script=script,
                        tooling=tooling,
                        version=version,
                    ),
                    UpdateWorkstationTemplateRequest,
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
        return decode_response(response, WorkstationTemplateResponse)

    async def delete(
        self,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a workstation template. Only the owning org/user may delete."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/workstation-templates/{name}",
                path_params={
                    "name": name,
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


class AsyncWorkstationTemplatesWithRawResponse:
    """The methods of :class:`AsyncWorkstationTemplates`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncWorkstationTemplates) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.list_vetted_bases = async_to_raw_response_wrapper(
            resource.list_vetted_bases
        )
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class WorkstationTemplates(ApiBaseSync):
    """Workstation templates API."""

    @property
    def with_raw_response(self) -> WorkstationTemplatesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return WorkstationTemplatesWithRawResponse(self)

    def list(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[WorkstationTemplateResponse]:
        """List all workstation templates the authenticated user is entitled to see:
        platform templates (visible to all) + org-scoped templates in any of the
        user's orgs + user-scoped templates owned by the user."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/workstation-templates",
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
        return decode_response(response, list[WorkstationTemplateResponse])

    def create(
        self,
        *,
        base_image: str,
        display_name: str,
        organization_id: UUID,
        scope: WorkstationTemplateScopeDto | WorkstationTemplateScopeDtoLiteral,
        version: str,
        description: str | None | Unset = UNSET,
        icon: str | None | Unset = UNSET,
        language: str | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        script: str | None | Unset = UNSET,
        tooling: t.Sequence[WorkstationToolDto | WorkstationToolDtoParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationTemplateResponse:
        """Create a new org- or user-scoped workstation template.
        Platform-scoped templates are managed via the Helm chart.

        :param base_image: Fully-qualified base image reference. Must be on the vetted-base allow-list (`DEV_WORKSTATION_VETTED_BASE_IMAGES` env, plus the platform default the Helm chart derives from `global.registry`).
        :param display_name: Human-facing catalog name.
        :param icon: URL of the icon shown on the catalog card.
        :param language: Facet badge for catalog filtering (e.g. `"python"`, `"rust"`).
        :param name: Desired CRD name (ASCII, slugified by the server). When absent, the server generates a name from `displayName`.
        :param organization_id: Organization the template is created in. Required for `org` and `user` scopes.
        :param script: Raw, idempotent bash setup script. When non-empty, takes precedence over the `tooling`-generated script.
        :param tooling: High-level tool declarations. Resolved into a setup script by the server when `script` is absent or empty.
        :param version: Semver string (e.g. `"1.0.0"`)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/workstation-templates",
                json_body=to_json_value(
                    CreateWorkstationTemplateRequest(
                        base_image=base_image,
                        description=description,
                        display_name=display_name,
                        icon=icon,
                        language=language,
                        name=name,
                        organization_id=organization_id,
                        scope=scope,
                        script=script,
                        tooling=tooling,
                        version=version,
                    ),
                    CreateWorkstationTemplateRequest,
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
        return decode_response(response, WorkstationTemplateResponse)

    def list_vetted_bases(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[VettedBaseResponse]:
        """List the base images the template authoring form may offer: the images
        allowed by the `DEV_WORKSTATION_VETTED_BASE_IMAGES` environment variable
        plus the platform default, minus the ones `DEV_WORKSTATION_RETIRED_BASE_IMAGES`
        retired. A retired base stays vetted — a template already on it keeps
        working and stays editable — it is just no longer offered for a new one."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/workstation-templates/vetted-bases",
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
        return decode_response(response, list[VettedBaseResponse])

    def retrieve(
        self,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationTemplateResponse:
        """Get a single workstation template by its CRD name."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/workstation-templates/{name}",
                path_params={
                    "name": name,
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
        return decode_response(response, WorkstationTemplateResponse)

    def update(
        self,
        name: str,
        *,
        base_image: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        icon: str | None | Unset = UNSET,
        language: str | None | Unset = UNSET,
        script: str | None | Unset = UNSET,
        tooling: t.Sequence[WorkstationToolDto | WorkstationToolDtoParam]
        | None
        | Unset = UNSET,
        version: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationTemplateResponse:
        """Update an existing workstation template. Only the owning org/user may edit;
        platform templates are immutable via the API.

        :param script: Send an empty string `""` to clear the explicit script and fall back to the tooling-generated one. Absent = do not change the script.
        :param tooling: Replaces the tooling list. When provided (with no `script`), triggers script regeneration from the new tooling."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/workstation-templates/{name}",
                path_params={
                    "name": name,
                },
                json_body=to_json_value(
                    UpdateWorkstationTemplateRequest(
                        base_image=base_image,
                        description=description,
                        display_name=display_name,
                        icon=icon,
                        language=language,
                        script=script,
                        tooling=tooling,
                        version=version,
                    ),
                    UpdateWorkstationTemplateRequest,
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
        return decode_response(response, WorkstationTemplateResponse)

    def delete(
        self,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a workstation template. Only the owning org/user may delete."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/workstation-templates/{name}",
                path_params={
                    "name": name,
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


class WorkstationTemplatesWithRawResponse:
    """The methods of :class:`WorkstationTemplates`, returning an :class:`APIResponse`."""

    def __init__(self, resource: WorkstationTemplates) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.list_vetted_bases = to_raw_response_wrapper(resource.list_vetted_bases)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
