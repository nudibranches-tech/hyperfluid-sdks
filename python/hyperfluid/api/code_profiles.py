# this file is @generated
"""Code profiles API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CodeProfileResponse,
    CodeProfileSharingDto,
    CodeProfileSharingDtoLiteral,
    CodeSandboxSizeDto,
    CodeSandboxSizeDtoLiteral,
    CodeSecretRefDto,
    CodeSecretVariableDto,
    CodeVariableDto,
    SkillRegistryRefDto,
    UpsertCodeProfileRequest,
    WorkloadEgress,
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

if t.TYPE_CHECKING:
    from ..models import (
        CodeSecretRefDtoParam,
        CodeSecretVariableDtoParam,
        CodeVariableDtoParam,
        SkillRegistryRefDtoParam,
        UpsertCodeProfileRequestParam,
        WorkloadEgressParam,
    )


class AsyncCodeProfiles(ApiBaseAsync):
    """Code profiles API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCodeProfilesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCodeProfilesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        include_managed: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[CodeProfileResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles`.

        :param include_managed: Also list the profiles a platform feature keeps in sync itself (`managed_by`); they stay out of the list, and so of the profile pickers, otherwise."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles",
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
                        "include_managed": include_managed,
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
        return decode_response(response, list[CodeProfileResponse])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        display_name: str,
        sharing: CodeProfileSharingDto | CodeProfileSharingDtoLiteral,
        description: str | None | Unset = UNSET,
        docker: bool | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        idle_timeout_minutes: int | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        openrouter_key: CodeSecretRefDto | CodeSecretRefDtoParam | None | Unset = UNSET,
        secrets: t.Sequence[CodeSecretVariableDto | CodeSecretVariableDtoParam]
        | None = None,
        service_account: str | None | Unset = UNSET,
        setup_script: str | None | Unset = UNSET,
        size: CodeSandboxSizeDto | CodeSandboxSizeDtoLiteral | None | Unset = UNSET,
        skill_registries: t.Sequence[SkillRegistryRefDto | SkillRegistryRefDtoParam]
        | None
        | Unset = UNSET,
        variables: t.Sequence[CodeVariableDto | CodeVariableDtoParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeProfileResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles`.

        :param name: DNS label (`[a-z0-9-]`, at most 63). Required on create, ignored on update.
        :param skill_registries: Absent = the platform essentials and the environment's auto-attached registries, written out explicitly on the profile."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpsertCodeProfileRequest(
                        description=description,
                        display_name=display_name,
                        docker=docker,
                        egress=egress,
                        idle_timeout_minutes=idle_timeout_minutes,
                        name=name,
                        openrouter_key=openrouter_key,
                        secrets=secrets,
                        service_account=service_account,
                        setup_script=setup_script,
                        sharing=sharing,
                        size=size,
                        skill_registries=skill_registries,
                        variables=variables,
                    ),
                    UpsertCodeProfileRequest,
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
        return decode_response(response, CodeProfileResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeProfileResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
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
        return decode_response(response, CodeProfileResponse)

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        body: UpsertCodeProfileRequest | UpsertCodeProfileRequestParam,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeProfileResponse:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(body, UpsertCodeProfileRequest),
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
        return decode_response(response, CodeProfileResponse)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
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


class AsyncCodeProfilesWithRawResponse:
    """The methods of :class:`AsyncCodeProfiles`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCodeProfiles) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class CodeProfiles(ApiBaseSync):
    """Code profiles API."""

    @property
    def with_raw_response(self) -> CodeProfilesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CodeProfilesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        include_managed: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[CodeProfileResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles`.

        :param include_managed: Also list the profiles a platform feature keeps in sync itself (`managed_by`); they stay out of the list, and so of the profile pickers, otherwise."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles",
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
                        "include_managed": include_managed,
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
        return decode_response(response, list[CodeProfileResponse])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        display_name: str,
        sharing: CodeProfileSharingDto | CodeProfileSharingDtoLiteral,
        description: str | None | Unset = UNSET,
        docker: bool | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        idle_timeout_minutes: int | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        openrouter_key: CodeSecretRefDto | CodeSecretRefDtoParam | None | Unset = UNSET,
        secrets: t.Sequence[CodeSecretVariableDto | CodeSecretVariableDtoParam]
        | None = None,
        service_account: str | None | Unset = UNSET,
        setup_script: str | None | Unset = UNSET,
        size: CodeSandboxSizeDto | CodeSandboxSizeDtoLiteral | None | Unset = UNSET,
        skill_registries: t.Sequence[SkillRegistryRefDto | SkillRegistryRefDtoParam]
        | None
        | Unset = UNSET,
        variables: t.Sequence[CodeVariableDto | CodeVariableDtoParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeProfileResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles`.

        :param name: DNS label (`[a-z0-9-]`, at most 63). Required on create, ignored on update.
        :param skill_registries: Absent = the platform essentials and the environment's auto-attached registries, written out explicitly on the profile."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpsertCodeProfileRequest(
                        description=description,
                        display_name=display_name,
                        docker=docker,
                        egress=egress,
                        idle_timeout_minutes=idle_timeout_minutes,
                        name=name,
                        openrouter_key=openrouter_key,
                        secrets=secrets,
                        service_account=service_account,
                        setup_script=setup_script,
                        sharing=sharing,
                        size=size,
                        skill_registries=skill_registries,
                        variables=variables,
                    ),
                    UpsertCodeProfileRequest,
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
        return decode_response(response, CodeProfileResponse)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeProfileResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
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
        return decode_response(response, CodeProfileResponse)

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        body: UpsertCodeProfileRequest | UpsertCodeProfileRequestParam,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeProfileResponse:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "name": name,
                },
                json_body=to_json_value(body, UpsertCodeProfileRequest),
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
        return decode_response(response, CodeProfileResponse)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/profiles/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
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


class CodeProfilesWithRawResponse:
    """The methods of :class:`CodeProfiles`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CodeProfiles) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
