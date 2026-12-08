# this file is @generated
"""Dev workstations skill registries skills API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateSkillRequest,
    SkillFileDto,
    SkillResponse,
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

if t.TYPE_CHECKING:
    from ..models import (
        SkillFileDtoParam,
    )


class AsyncDevWorkstationsSkillRegistriesSkills(ApiBaseAsync):
    """Dev workstations skill registries skills API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncDevWorkstationsSkillRegistriesSkillsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsSkillRegistriesSkillsWithRawResponse(self)

    async def create(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        *,
        content: str,
        name: str,
        description: str | None | Unset = UNSET,
        files: t.Sequence[SkillFileDto | SkillFileDtoParam] | None = None,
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
        :param files: Supporting files created with the skill. Defaults to none.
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
                        files=files,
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

    async def delete(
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

    async def update(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        skill_id: UUID,
        *,
        content: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        files: t.Sequence[SkillFileDto | SkillFileDtoParam] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillResponse:
        """Patch a skill's description or body. `name` is immutable.

        :param content: Replaces the body when present. Never cleared: a skill with no body is not a skill.
        :param description: Empty string clears it.
        :param files: Absent keeps the stored supporting files. Present REPLACES the whole set (an empty list removes them all)."""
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
                        files=files,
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


class AsyncDevWorkstationsSkillRegistriesSkillsWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsSkillRegistriesSkills`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsSkillRegistriesSkills) -> None:
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update = async_to_raw_response_wrapper(resource.update)


class DevWorkstationsSkillRegistriesSkills(ApiBaseSync):
    """Dev workstations skill registries skills API."""

    @property
    def with_raw_response(self) -> DevWorkstationsSkillRegistriesSkillsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsSkillRegistriesSkillsWithRawResponse(self)

    def create(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        *,
        content: str,
        name: str,
        description: str | None | Unset = UNSET,
        files: t.Sequence[SkillFileDto | SkillFileDtoParam] | None = None,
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
        :param files: Supporting files created with the skill. Defaults to none.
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
                        files=files,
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

    def delete(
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

    def update(
        self,
        harbor_id: UUID,
        registry_id: UUID,
        skill_id: UUID,
        *,
        content: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        files: t.Sequence[SkillFileDto | SkillFileDtoParam] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> SkillResponse:
        """Patch a skill's description or body. `name` is immutable.

        :param content: Replaces the body when present. Never cleared: a skill with no body is not a skill.
        :param description: Empty string clears it.
        :param files: Absent keeps the stored supporting files. Present REPLACES the whole set (an empty list removes them all)."""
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
                        files=files,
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


class DevWorkstationsSkillRegistriesSkillsWithRawResponse:
    """The methods of :class:`DevWorkstationsSkillRegistriesSkills`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsSkillRegistriesSkills) -> None:
        self.create = to_raw_response_wrapper(resource.create)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update = to_raw_response_wrapper(resource.update)
