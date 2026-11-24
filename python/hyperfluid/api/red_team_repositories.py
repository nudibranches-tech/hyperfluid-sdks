# this file is @generated
"""Red team repositories API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    RedTeamRepositoryResponse,
    RedTeamRepositoryTrendResponse,
    RedTeamScmProvider,
    RedTeamScmProviderLiteral,
    RegisterRedTeamRepositoryRequest,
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
    pass


class AsyncRedTeamRepositories(ApiBaseAsync):
    """Red team repositories API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRedTeamRepositoriesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRedTeamRepositoriesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamRepositoryResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories",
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
        return decode_response(response, list[RedTeamRepositoryResponse])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        attestation: bool,
        provider: RedTeamScmProvider | RedTeamScmProviderLiteral,
        tracked_ref: str,
        url: str,
        scm_secret_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamRepositoryResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories`.

        :param attestation: The registrant attests the organization is authorised to audit this repository. Must be `true`; recorded in the audit log.
        :param scm_secret_id: An organization-scoped `scm_credential` secret that reads the repository. Required unless the `red_team_public_repositories` rule allows an anonymous clone; always required on the in-cluster forge.
        :param tracked_ref: The branch whose runs build the environment's findings (D9).
        :param url: The clone URL: `https://…` with no userinfo, query or fragment (`http://` only for the in-cluster forge)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RegisterRedTeamRepositoryRequest(
                        attestation=attestation,
                        provider=provider,
                        scm_secret_id=scm_secret_id,
                        tracked_ref=tracked_ref,
                        url=url,
                    ),
                    RegisterRedTeamRepositoryRequest,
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
        return decode_response(response, RedTeamRepositoryResponse)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        repository_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "repository_id": encode_path_param(
                        "repository_id", repository_id, "simple", False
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

    async def retrieve_trend(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        repository_id: UUID,
        *,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamRepositoryTrendResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend`.

        :param limit: At most 200; default 50."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "repository_id": encode_path_param(
                        "repository_id", repository_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "limit": limit,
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
        return decode_response(response, RedTeamRepositoryTrendResponse)


class AsyncRedTeamRepositoriesWithRawResponse:
    """The methods of :class:`AsyncRedTeamRepositories`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRedTeamRepositories) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.retrieve_trend = async_to_raw_response_wrapper(resource.retrieve_trend)


class RedTeamRepositories(ApiBaseSync):
    """Red team repositories API."""

    @property
    def with_raw_response(self) -> RedTeamRepositoriesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RedTeamRepositoriesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamRepositoryResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories",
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
        return decode_response(response, list[RedTeamRepositoryResponse])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        attestation: bool,
        provider: RedTeamScmProvider | RedTeamScmProviderLiteral,
        tracked_ref: str,
        url: str,
        scm_secret_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamRepositoryResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories`.

        :param attestation: The registrant attests the organization is authorised to audit this repository. Must be `true`; recorded in the audit log.
        :param scm_secret_id: An organization-scoped `scm_credential` secret that reads the repository. Required unless the `red_team_public_repositories` rule allows an anonymous clone; always required on the in-cluster forge.
        :param tracked_ref: The branch whose runs build the environment's findings (D9).
        :param url: The clone URL: `https://…` with no userinfo, query or fragment (`http://` only for the in-cluster forge)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RegisterRedTeamRepositoryRequest(
                        attestation=attestation,
                        provider=provider,
                        scm_secret_id=scm_secret_id,
                        tracked_ref=tracked_ref,
                        url=url,
                    ),
                    RegisterRedTeamRepositoryRequest,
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
        return decode_response(response, RedTeamRepositoryResponse)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        repository_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "repository_id": encode_path_param(
                        "repository_id", repository_id, "simple", False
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

    def retrieve_trend(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        repository_id: UUID,
        *,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamRepositoryTrendResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend`.

        :param limit: At most 200; default 50."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/repositories/{repository_id}/trend",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "repository_id": encode_path_param(
                        "repository_id", repository_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "limit": limit,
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
        return decode_response(response, RedTeamRepositoryTrendResponse)


class RedTeamRepositoriesWithRawResponse:
    """The methods of :class:`RedTeamRepositories`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RedTeamRepositories) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.retrieve_trend = to_raw_response_wrapper(resource.retrieve_trend)
