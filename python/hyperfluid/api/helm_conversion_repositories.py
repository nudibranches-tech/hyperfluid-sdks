# this file is @generated
"""Helm conversion repositories API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    HelmConversionPullRequestsRequest,
    HelmConversionRepositoryResponse,
    RedTeamScmProvider,
    RedTeamScmProviderLiteral,
    RegisterHelmConversionRepositoryRequest,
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


class AsyncHelmConversionRepositories(ApiBaseAsync):
    """Helm conversion repositories API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncHelmConversionRepositoriesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncHelmConversionRepositoriesWithRawResponse(self)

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
    ) -> builtins.list[HelmConversionRepositoryResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories",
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
        return decode_response(response, list[HelmConversionRepositoryResponse])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        attestation: bool,
        clone_secret_id: UUID,
        default_ref: str,
        provider: RedTeamScmProvider | RedTeamScmProviderLiteral,
        url: str,
        write_secret_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HelmConversionRepositoryResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories`.

        :param attestation: The registrant attests the organization may convert this repository. Must be `true`; recorded in the audit log.
        :param clone_secret_id: An organization-scoped `scm_credential` secret that reads the repository.
        :param default_ref: The branch a conversion starts from and a pull request targets. A branch name, never a commit.
        :param url: The clone URL: `https://...` with no userinfo, query or fragment (`http://` only for the in-cluster forge).
        :param write_secret_id: An organization-scoped `scm_credential` secret that may push one branch and open a pull request. It is bound to this repository's URL, must reach this repository only, and is never used until the repository's pull-request consent is given."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RegisterHelmConversionRepositoryRequest(
                        attestation=attestation,
                        clone_secret_id=clone_secret_id,
                        default_ref=default_ref,
                        provider=provider,
                        url=url,
                        write_secret_id=write_secret_id,
                    ),
                    RegisterHelmConversionRepositoryRequest,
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
        return decode_response(response, HelmConversionRepositoryResponse)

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
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}",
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

    async def update_pull_requests(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        repository_id: UUID,
        *,
        allow: bool,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HelmConversionRepositoryResponse:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests",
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
                json_body=to_json_value(
                    HelmConversionPullRequestsRequest(
                        allow=allow,
                    ),
                    HelmConversionPullRequestsRequest,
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
        return decode_response(response, HelmConversionRepositoryResponse)


class AsyncHelmConversionRepositoriesWithRawResponse:
    """The methods of :class:`AsyncHelmConversionRepositories`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncHelmConversionRepositories) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.update_pull_requests = async_to_raw_response_wrapper(
            resource.update_pull_requests
        )


class HelmConversionRepositories(ApiBaseSync):
    """Helm conversion repositories API."""

    @property
    def with_raw_response(self) -> HelmConversionRepositoriesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return HelmConversionRepositoriesWithRawResponse(self)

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
    ) -> builtins.list[HelmConversionRepositoryResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories",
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
        return decode_response(response, list[HelmConversionRepositoryResponse])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        attestation: bool,
        clone_secret_id: UUID,
        default_ref: str,
        provider: RedTeamScmProvider | RedTeamScmProviderLiteral,
        url: str,
        write_secret_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HelmConversionRepositoryResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories`.

        :param attestation: The registrant attests the organization may convert this repository. Must be `true`; recorded in the audit log.
        :param clone_secret_id: An organization-scoped `scm_credential` secret that reads the repository.
        :param default_ref: The branch a conversion starts from and a pull request targets. A branch name, never a commit.
        :param url: The clone URL: `https://...` with no userinfo, query or fragment (`http://` only for the in-cluster forge).
        :param write_secret_id: An organization-scoped `scm_credential` secret that may push one branch and open a pull request. It is bound to this repository's URL, must reach this repository only, and is never used until the repository's pull-request consent is given."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RegisterHelmConversionRepositoryRequest(
                        attestation=attestation,
                        clone_secret_id=clone_secret_id,
                        default_ref=default_ref,
                        provider=provider,
                        url=url,
                        write_secret_id=write_secret_id,
                    ),
                    RegisterHelmConversionRepositoryRequest,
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
        return decode_response(response, HelmConversionRepositoryResponse)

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
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}",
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

    def update_pull_requests(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        repository_id: UUID,
        *,
        allow: bool,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HelmConversionRepositoryResponse:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/helm-conversion/repositories/{repository_id}/pull-requests",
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
                json_body=to_json_value(
                    HelmConversionPullRequestsRequest(
                        allow=allow,
                    ),
                    HelmConversionPullRequestsRequest,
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
        return decode_response(response, HelmConversionRepositoryResponse)


class HelmConversionRepositoriesWithRawResponse:
    """The methods of :class:`HelmConversionRepositories`, returning an :class:`APIResponse`."""

    def __init__(self, resource: HelmConversionRepositories) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.update_pull_requests = to_raw_response_wrapper(
            resource.update_pull_requests
        )
