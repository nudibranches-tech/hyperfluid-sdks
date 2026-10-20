# this file is @generated
"""Dev workstations scm API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ScmBranch,
    ScmRepository,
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


class AsyncDevWorkstationsScm(ApiBaseAsync):
    """Dev workstations scm API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsScmWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsScmWithRawResponse(self)

    async def list_dev_scm_branches(
        self,
        secret_id: UUID,
        *,
        repo: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ScmBranch]:
        """`GET /api/dev/scm/{secret_id}/branches`.

        :param repo: Full repository path as returned in `full_name`: `owner/name` on GitHub, `group/project` or `group/subgroup/project` on GitLab."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/scm/{secret_id}/branches",
                path_params={
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
                    ),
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
        return decode_response(response, list[ScmBranch])

    async def list_dev_scm_repositories(
        self,
        secret_id: UUID,
        *,
        q: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ScmRepository]:
        """`GET /api/dev/scm/{secret_id}/repositories`.

        :param q: Case-insensitive substring filter. A repository matches on its `full_name`, and on GitLab also on its display name, which the path is only a slug of (`Billing Service` lives at `acme/billing-service`).  The forge sees it: GitLab searches its whole project list server-side, and GitHub — whose listing is affiliation-scoped and has no server-side search that keeps that scope — is walked page by page until the matches are found. Without that, a needle applied only to the first 100 rows answered "no matches" for any repository outside the 100 most recently active ones, and the picker is a closed list with no way to type the path in by hand."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/scm/{secret_id}/repositories",
                path_params={
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "q": q,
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
        return decode_response(response, list[ScmRepository])

    async def list_scm_branches(
        self,
        secret_id: UUID,
        *,
        repo: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ScmBranch]:
        """`GET /api/v1/scm/{secret_id}/branches`.

        :param repo: Full repository path as returned in `full_name`: `owner/name` on GitHub, `group/project` or `group/subgroup/project` on GitLab."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/scm/{secret_id}/branches",
                path_params={
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
                    ),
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
        return decode_response(response, list[ScmBranch])

    async def list_scm_repositories(
        self,
        secret_id: UUID,
        *,
        q: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ScmRepository]:
        """`GET /api/v1/scm/{secret_id}/repositories`.

        :param q: Case-insensitive substring filter. A repository matches on its `full_name`, and on GitLab also on its display name, which the path is only a slug of (`Billing Service` lives at `acme/billing-service`).  The forge sees it: GitLab searches its whole project list server-side, and GitHub — whose listing is affiliation-scoped and has no server-side search that keeps that scope — is walked page by page until the matches are found. Without that, a needle applied only to the first 100 rows answered "no matches" for any repository outside the 100 most recently active ones, and the picker is a closed list with no way to type the path in by hand."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/scm/{secret_id}/repositories",
                path_params={
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "q": q,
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
        return decode_response(response, list[ScmRepository])


class AsyncDevWorkstationsScmWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsScm`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsScm) -> None:
        self.list_dev_scm_branches = async_to_raw_response_wrapper(
            resource.list_dev_scm_branches
        )
        self.list_dev_scm_repositories = async_to_raw_response_wrapper(
            resource.list_dev_scm_repositories
        )
        self.list_scm_branches = async_to_raw_response_wrapper(
            resource.list_scm_branches
        )
        self.list_scm_repositories = async_to_raw_response_wrapper(
            resource.list_scm_repositories
        )


class DevWorkstationsScm(ApiBaseSync):
    """Dev workstations scm API."""

    @property
    def with_raw_response(self) -> DevWorkstationsScmWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsScmWithRawResponse(self)

    def list_dev_scm_branches(
        self,
        secret_id: UUID,
        *,
        repo: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ScmBranch]:
        """`GET /api/dev/scm/{secret_id}/branches`.

        :param repo: Full repository path as returned in `full_name`: `owner/name` on GitHub, `group/project` or `group/subgroup/project` on GitLab."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/scm/{secret_id}/branches",
                path_params={
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
                    ),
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
        return decode_response(response, list[ScmBranch])

    def list_dev_scm_repositories(
        self,
        secret_id: UUID,
        *,
        q: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ScmRepository]:
        """`GET /api/dev/scm/{secret_id}/repositories`.

        :param q: Case-insensitive substring filter. A repository matches on its `full_name`, and on GitLab also on its display name, which the path is only a slug of (`Billing Service` lives at `acme/billing-service`).  The forge sees it: GitLab searches its whole project list server-side, and GitHub — whose listing is affiliation-scoped and has no server-side search that keeps that scope — is walked page by page until the matches are found. Without that, a needle applied only to the first 100 rows answered "no matches" for any repository outside the 100 most recently active ones, and the picker is a closed list with no way to type the path in by hand."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/scm/{secret_id}/repositories",
                path_params={
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "q": q,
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
        return decode_response(response, list[ScmRepository])

    def list_scm_branches(
        self,
        secret_id: UUID,
        *,
        repo: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ScmBranch]:
        """`GET /api/v1/scm/{secret_id}/branches`.

        :param repo: Full repository path as returned in `full_name`: `owner/name` on GitHub, `group/project` or `group/subgroup/project` on GitLab."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/scm/{secret_id}/branches",
                path_params={
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
                    ),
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
        return decode_response(response, list[ScmBranch])

    def list_scm_repositories(
        self,
        secret_id: UUID,
        *,
        q: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[ScmRepository]:
        """`GET /api/v1/scm/{secret_id}/repositories`.

        :param q: Case-insensitive substring filter. A repository matches on its `full_name`, and on GitLab also on its display name, which the path is only a slug of (`Billing Service` lives at `acme/billing-service`).  The forge sees it: GitLab searches its whole project list server-side, and GitHub — whose listing is affiliation-scoped and has no server-side search that keeps that scope — is walked page by page until the matches are found. Without that, a needle applied only to the first 100 rows answered "no matches" for any repository outside the 100 most recently active ones, and the picker is a closed list with no way to type the path in by hand."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/scm/{secret_id}/repositories",
                path_params={
                    "secret_id": encode_path_param(
                        "secret_id", secret_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "q": q,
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
        return decode_response(response, list[ScmRepository])


class DevWorkstationsScmWithRawResponse:
    """The methods of :class:`DevWorkstationsScm`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsScm) -> None:
        self.list_dev_scm_branches = to_raw_response_wrapper(
            resource.list_dev_scm_branches
        )
        self.list_dev_scm_repositories = to_raw_response_wrapper(
            resource.list_dev_scm_repositories
        )
        self.list_scm_branches = to_raw_response_wrapper(resource.list_scm_branches)
        self.list_scm_repositories = to_raw_response_wrapper(
            resource.list_scm_repositories
        )
