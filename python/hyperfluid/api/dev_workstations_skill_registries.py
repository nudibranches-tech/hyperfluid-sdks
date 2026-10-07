# this file is @generated
"""Dev workstations skill registries API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateSkillRegistryRequest,
    CreateSkillRequest,
    SkillRegistryCatalogEntry,
    SkillRegistryResponse,
    SkillResponse,
    UpdateSkillRegistryRequest,
    UpdateSkillRequest,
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


class AsyncDevWorkstationsSkillRegistries(ApiBaseAsync):
    """Dev workstations skill registries API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsSkillRegistriesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsSkillRegistriesWithRawResponse(self)

    async def list_dev_harbor_skill_registries(
        self,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SkillRegistryCatalogEntry]:
        """The registry catalog for a harbor: its own registries first, then the
        platform's stock ones. Every entry carries `scope`, `read_only`,
        `auto_attach` and a skill count — enough to render the Skills tab and the
        create wizard's picker without a second call.

        A harbor registry shadows a platform registry of the same name. The agent
        catalog dedups the other way (built-ins win), but here the two cannot
        coexist on a workstation regardless of scope: a registry is mounted at
        `/run/skills/<name>`, so attaching both would be two volumes claiming one
        path. Hiding the platform row keeps the picker from offering a pair that
        cannot both be attached, and the harbor's own authored content is the more
        specific answer of the two."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/harbors/{harbor_id}/skill-registries",
                path_params={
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
        return decode_response(response, list[SkillRegistryCatalogEntry])

    async def create_dev_harbor_skill_registry(
        self,
        harbor_id: UUID,
        *,
        name: str,
        auto_attach: bool | None = None,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        root_doc: str | None | Unset = UNSET,
        skills: list[CreateSkillRequest] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillRegistryResponse:
        """Create a registry in this harbor, optionally with its first skills.

        :param auto_attach: Pre-check this registry in the workstation create wizard.
        :param name: Slug: `[a-z0-9][a-z0-9-]*`, at most 63 characters, and never containing `--` (that pair separates registry from skill in the in-pod directory name, so it must not appear inside either half).
        :param root_doc: `REGISTRY.md` content.
        :param skills: Skills created together with the registry. A registry with only a root doc is valid, so this may be empty."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/harbors/{harbor_id}/skill-registries",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateSkillRegistryRequest(
                        auto_attach=auto_attach,
                        description=description,
                        display_name=display_name,
                        name=name,
                        root_doc=root_doc,
                        skills=skills,
                    ),
                    CreateSkillRegistryRequest,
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
        return decode_response(response, SkillRegistryResponse)

    async def retrieve_dev_harbor_skill_registry_platform(
        self,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillRegistryResponse:
        """One platform registry, by name, with every skill body. Read-only: it is a
        chart-installed CR with no row behind it, so nothing here can be edited."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/harbors/{harbor_id}/skill-registries/platform/{name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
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
        return decode_response(response, SkillRegistryResponse)

    async def retrieve_dev_harbor_skill_registry(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillRegistryResponse:
        """One harbor registry with every skill body. A registry id from another harbor
        is a 404, not a 403 — the console never confirms that someone else's id
        exists."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "registry_id": encode_path_param(
                        "registry_id", registry_id, "simple", False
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
        return decode_response(response, SkillRegistryResponse)

    async def delete_dev_harbor_skill_registry(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a registry and its projected CR.

        Workstations that still name it keep the reference: the operator skips a
        reference that resolves to nothing rather than failing the reconcile, so a
        delete can never wedge a running pod. The console shows such an attachment as
        unresolved."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "registry_id": encode_path_param(
                        "registry_id", registry_id, "simple", False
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

    async def update_dev_harbor_skill_registry(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        *,
        auto_attach: bool | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        root_doc: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillRegistryResponse:
        """Patch a registry's metadata or root doc. `name` cannot change: it is the CR
        name and the in-pod mount directory. Absent fields are untouched; an empty
        string clears a nullable one.

        :param description: Empty string clears it.
        :param display_name: Empty string clears it.
        :param root_doc: Empty string clears it."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "registry_id": encode_path_param(
                        "registry_id", registry_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateSkillRegistryRequest(
                        auto_attach=auto_attach,
                        description=description,
                        display_name=display_name,
                        root_doc=root_doc,
                    ),
                    UpdateSkillRegistryRequest,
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
        return decode_response(response, SkillRegistryResponse)

    async def create_dev_harbor_skill_registry_skill(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        *,
        content: str,
        name: str,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillResponse:
        """Add a skill to a harbor registry. The body is markdown **without** front
        matter — the operator composes it when rendering the file into the pod.

        :param content: Markdown body, without YAML front matter.
        :param description: One-line summary. The operator puts it in the rendered front matter, so it is what an agent reads when deciding whether to load the skill.
        :param name: Slug, same rules as a registry name."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "registry_id": encode_path_param(
                        "registry_id", registry_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateSkillRequest(
                        content=content,
                        description=description,
                        name=name,
                    ),
                    CreateSkillRequest,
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
        return decode_response(response, SkillResponse)

    async def delete_dev_harbor_skill_registry_skill(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        skill_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a skill. The registry's revision is bumped and the CR re-applied, so
        the skill stops reaching attached pods on the operator's next pass."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "registry_id": encode_path_param(
                        "registry_id", registry_id, "simple", False
                    ),
                    "skill_id": encode_path_param(
                        "skill_id", skill_id, "simple", False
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

    async def update_dev_harbor_skill_registry_skill(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        skill_id: UUID,
        *,
        content: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillResponse:
        """Patch a skill's description or body. `name` is immutable.

        :param content: Replaces the body when present. Never cleared: a skill with no body is not a skill.
        :param description: Empty string clears it."""
        response = await self._request(
            ApiRequest(
                method="patch",
                path="/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "registry_id": encode_path_param(
                        "registry_id", registry_id, "simple", False
                    ),
                    "skill_id": encode_path_param(
                        "skill_id", skill_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateSkillRequest(
                        content=content,
                        description=description,
                    ),
                    UpdateSkillRequest,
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
        return decode_response(response, SkillResponse)


class AsyncDevWorkstationsSkillRegistriesWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsSkillRegistries`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsSkillRegistries) -> None:
        self.list_dev_harbor_skill_registries = async_to_raw_response_wrapper(
            resource.list_dev_harbor_skill_registries
        )
        self.create_dev_harbor_skill_registry = async_to_raw_response_wrapper(
            resource.create_dev_harbor_skill_registry
        )
        self.retrieve_dev_harbor_skill_registry_platform = (
            async_to_raw_response_wrapper(
                resource.retrieve_dev_harbor_skill_registry_platform
            )
        )
        self.retrieve_dev_harbor_skill_registry = async_to_raw_response_wrapper(
            resource.retrieve_dev_harbor_skill_registry
        )
        self.delete_dev_harbor_skill_registry = async_to_raw_response_wrapper(
            resource.delete_dev_harbor_skill_registry
        )
        self.update_dev_harbor_skill_registry = async_to_raw_response_wrapper(
            resource.update_dev_harbor_skill_registry
        )
        self.create_dev_harbor_skill_registry_skill = async_to_raw_response_wrapper(
            resource.create_dev_harbor_skill_registry_skill
        )
        self.delete_dev_harbor_skill_registry_skill = async_to_raw_response_wrapper(
            resource.delete_dev_harbor_skill_registry_skill
        )
        self.update_dev_harbor_skill_registry_skill = async_to_raw_response_wrapper(
            resource.update_dev_harbor_skill_registry_skill
        )


class DevWorkstationsSkillRegistries(ApiBaseSync):
    """Dev workstations skill registries API."""

    @property
    def with_raw_response(self) -> DevWorkstationsSkillRegistriesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsSkillRegistriesWithRawResponse(self)

    def list_dev_harbor_skill_registries(
        self,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[SkillRegistryCatalogEntry]:
        """The registry catalog for a harbor: its own registries first, then the
        platform's stock ones. Every entry carries `scope`, `read_only`,
        `auto_attach` and a skill count — enough to render the Skills tab and the
        create wizard's picker without a second call.

        A harbor registry shadows a platform registry of the same name. The agent
        catalog dedups the other way (built-ins win), but here the two cannot
        coexist on a workstation regardless of scope: a registry is mounted at
        `/run/skills/<name>`, so attaching both would be two volumes claiming one
        path. Hiding the platform row keeps the picker from offering a pair that
        cannot both be attached, and the harbor's own authored content is the more
        specific answer of the two."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/harbors/{harbor_id}/skill-registries",
                path_params={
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
        return decode_response(response, list[SkillRegistryCatalogEntry])

    def create_dev_harbor_skill_registry(
        self,
        harbor_id: UUID,
        *,
        name: str,
        auto_attach: bool | None = None,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        root_doc: str | None | Unset = UNSET,
        skills: list[CreateSkillRequest] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillRegistryResponse:
        """Create a registry in this harbor, optionally with its first skills.

        :param auto_attach: Pre-check this registry in the workstation create wizard.
        :param name: Slug: `[a-z0-9][a-z0-9-]*`, at most 63 characters, and never containing `--` (that pair separates registry from skill in the in-pod directory name, so it must not appear inside either half).
        :param root_doc: `REGISTRY.md` content.
        :param skills: Skills created together with the registry. A registry with only a root doc is valid, so this may be empty."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/harbors/{harbor_id}/skill-registries",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateSkillRegistryRequest(
                        auto_attach=auto_attach,
                        description=description,
                        display_name=display_name,
                        name=name,
                        root_doc=root_doc,
                        skills=skills,
                    ),
                    CreateSkillRegistryRequest,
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
        return decode_response(response, SkillRegistryResponse)

    def retrieve_dev_harbor_skill_registry_platform(
        self,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillRegistryResponse:
        """One platform registry, by name, with every skill body. Read-only: it is a
        chart-installed CR with no row behind it, so nothing here can be edited."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/harbors/{harbor_id}/skill-registries/platform/{name}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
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
        return decode_response(response, SkillRegistryResponse)

    def retrieve_dev_harbor_skill_registry(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillRegistryResponse:
        """One harbor registry with every skill body. A registry id from another harbor
        is a 404, not a 403 — the console never confirms that someone else's id
        exists."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "registry_id": encode_path_param(
                        "registry_id", registry_id, "simple", False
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
        return decode_response(response, SkillRegistryResponse)

    def delete_dev_harbor_skill_registry(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a registry and its projected CR.

        Workstations that still name it keep the reference: the operator skips a
        reference that resolves to nothing rather than failing the reconcile, so a
        delete can never wedge a running pod. The console shows such an attachment as
        unresolved."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "registry_id": encode_path_param(
                        "registry_id", registry_id, "simple", False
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

    def update_dev_harbor_skill_registry(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        *,
        auto_attach: bool | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        display_name: str | None | Unset = UNSET,
        root_doc: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillRegistryResponse:
        """Patch a registry's metadata or root doc. `name` cannot change: it is the CR
        name and the in-pod mount directory. Absent fields are untouched; an empty
        string clears a nullable one.

        :param description: Empty string clears it.
        :param display_name: Empty string clears it.
        :param root_doc: Empty string clears it."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "registry_id": encode_path_param(
                        "registry_id", registry_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateSkillRegistryRequest(
                        auto_attach=auto_attach,
                        description=description,
                        display_name=display_name,
                        root_doc=root_doc,
                    ),
                    UpdateSkillRegistryRequest,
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
        return decode_response(response, SkillRegistryResponse)

    def create_dev_harbor_skill_registry_skill(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        *,
        content: str,
        name: str,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillResponse:
        """Add a skill to a harbor registry. The body is markdown **without** front
        matter — the operator composes it when rendering the file into the pod.

        :param content: Markdown body, without YAML front matter.
        :param description: One-line summary. The operator puts it in the rendered front matter, so it is what an agent reads when deciding whether to load the skill.
        :param name: Slug, same rules as a registry name."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "registry_id": encode_path_param(
                        "registry_id", registry_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateSkillRequest(
                        content=content,
                        description=description,
                        name=name,
                    ),
                    CreateSkillRequest,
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
        return decode_response(response, SkillResponse)

    def delete_dev_harbor_skill_registry_skill(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        skill_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Delete a skill. The registry's revision is bumped and the CR re-applied, so
        the skill stops reaching attached pods on the operator's next pass."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "registry_id": encode_path_param(
                        "registry_id", registry_id, "simple", False
                    ),
                    "skill_id": encode_path_param(
                        "skill_id", skill_id, "simple", False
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

    def update_dev_harbor_skill_registry_skill(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        skill_id: UUID,
        *,
        content: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillResponse:
        """Patch a skill's description or body. `name` is immutable.

        :param content: Replaces the body when present. Never cleared: a skill with no body is not a skill.
        :param description: Empty string clears it."""
        response = self._request(
            ApiRequest(
                method="patch",
                path="/api/dev/harbors/{harbor_id}/skill-registries/{registry_id}/skills/{skill_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "registry_id": encode_path_param(
                        "registry_id", registry_id, "simple", False
                    ),
                    "skill_id": encode_path_param(
                        "skill_id", skill_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateSkillRequest(
                        content=content,
                        description=description,
                    ),
                    UpdateSkillRequest,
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
        return decode_response(response, SkillResponse)


class DevWorkstationsSkillRegistriesWithRawResponse:
    """The methods of :class:`DevWorkstationsSkillRegistries`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsSkillRegistries) -> None:
        self.list_dev_harbor_skill_registries = to_raw_response_wrapper(
            resource.list_dev_harbor_skill_registries
        )
        self.create_dev_harbor_skill_registry = to_raw_response_wrapper(
            resource.create_dev_harbor_skill_registry
        )
        self.retrieve_dev_harbor_skill_registry_platform = to_raw_response_wrapper(
            resource.retrieve_dev_harbor_skill_registry_platform
        )
        self.retrieve_dev_harbor_skill_registry = to_raw_response_wrapper(
            resource.retrieve_dev_harbor_skill_registry
        )
        self.delete_dev_harbor_skill_registry = to_raw_response_wrapper(
            resource.delete_dev_harbor_skill_registry
        )
        self.update_dev_harbor_skill_registry = to_raw_response_wrapper(
            resource.update_dev_harbor_skill_registry
        )
        self.create_dev_harbor_skill_registry_skill = to_raw_response_wrapper(
            resource.create_dev_harbor_skill_registry_skill
        )
        self.delete_dev_harbor_skill_registry_skill = to_raw_response_wrapper(
            resource.delete_dev_harbor_skill_registry_skill
        )
        self.update_dev_harbor_skill_registry_skill = to_raw_response_wrapper(
            resource.update_dev_harbor_skill_registry_skill
        )
