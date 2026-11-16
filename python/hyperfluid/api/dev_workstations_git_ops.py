# this file is @generated
"""Dev workstations git ops API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    BranchList,
    CheckoutRequest,
    CommitRequest,
    CommitResponse,
    DiscardRequest,
    GitDiff,
    GitRepoStatus,
    PrRequest,
    PrResponse,
    PrSummary,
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


class AsyncDevWorkstationsGitOps(ApiBaseAsync):
    """Dev workstations git ops API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsGitOpsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsGitOpsWithRawResponse(self)

    async def list_dev_workstation_agent_git_branches(
        self,
        id: UUID,
        *,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BranchList:
        """`GET /api/dev/workstations/{id}/agent/git/branches`.

        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/git/branches",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, BranchList)

    async def agent_git_checkout_dev_workstation(
        self,
        id: UUID,
        *,
        branch: str,
        create: bool | None = None,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BranchList:
        """`POST /api/dev/workstations/{id}/agent/git/checkout`.

        :param branch: Branch to switch to (or create when `create` is true).
        :param create: Create the branch from the current HEAD instead of switching to an existing one (`git checkout -b`).
        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/git/checkout",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "repo": repo,
                    },
                ),
                json_body=to_json_value(
                    CheckoutRequest(
                        branch=branch,
                        create=create,
                    ),
                    CheckoutRequest,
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
        return decode_response(response, BranchList)

    async def agent_git_commit_dev_workstation(
        self,
        id: UUID,
        *,
        message: str,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CommitResponse:
        """`POST /api/dev/workstations/{id}/agent/git/commit`.

        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/git/commit",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "repo": repo,
                    },
                ),
                json_body=to_json_value(
                    CommitRequest(
                        message=message,
                    ),
                    CommitRequest,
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
        return decode_response(response, CommitResponse)

    async def retrieve_dev_workstation_agent_git_diff(
        self,
        id: UUID,
        *,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GitDiff:
        """`GET /api/dev/workstations/{id}/agent/git/diff`.

        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/git/diff",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, GitDiff)

    async def agent_git_discard_dev_workstation(
        self,
        id: UUID,
        *,
        path: str,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/git/discard`.

        :param path: Repo-relative path to revert (`git checkout -- <path>`).
        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/git/discard",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "repo": repo,
                    },
                ),
                json_body=to_json_value(
                    DiscardRequest(
                        path=path,
                    ),
                    DiscardRequest,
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

    async def agent_git_dev_workstation(
        self,
        id: UUID,
        *,
        title: str,
        allow_origin_mismatch: bool | None | Unset = UNSET,
        body: str | None = None,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PrResponse:
        """`POST /api/dev/workstations/{id}/agent/git/pr`.

        :param allow_origin_mismatch: Push even though the clone's `origin` is not the repository registered for this directory (a reused folder, or a deliberate repoint such as a fork). Without it such a push answers 409 `origin_mismatch`, with the real origin in `fields[1]`; resend with `true` only after the user confirmed that origin. Local commits never need it.
        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/git/pr",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "repo": repo,
                    },
                ),
                json_body=to_json_value(
                    PrRequest(
                        allow_origin_mismatch=allow_origin_mismatch,
                        body=body,
                        title=title,
                    ),
                    PrRequest,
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
        return decode_response(response, PrResponse)

    async def list_dev_workstation_agent_git_prs(
        self,
        id: UUID,
        *,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PrSummary]:
        """`GET /api/dev/workstations/{id}/agent/git/prs`.

        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/git/prs",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, list[PrSummary])

    async def list_dev_workstation_agent_git_repos(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[GitRepoStatus]:
        """`GET /api/dev/workstations/{id}/agent/git/repos`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/git/repos",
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
        return decode_response(response, list[GitRepoStatus])


class AsyncDevWorkstationsGitOpsWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsGitOps`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsGitOps) -> None:
        self.list_dev_workstation_agent_git_branches = async_to_raw_response_wrapper(
            resource.list_dev_workstation_agent_git_branches
        )
        self.agent_git_checkout_dev_workstation = async_to_raw_response_wrapper(
            resource.agent_git_checkout_dev_workstation
        )
        self.agent_git_commit_dev_workstation = async_to_raw_response_wrapper(
            resource.agent_git_commit_dev_workstation
        )
        self.retrieve_dev_workstation_agent_git_diff = async_to_raw_response_wrapper(
            resource.retrieve_dev_workstation_agent_git_diff
        )
        self.agent_git_discard_dev_workstation = async_to_raw_response_wrapper(
            resource.agent_git_discard_dev_workstation
        )
        self.agent_git_dev_workstation = async_to_raw_response_wrapper(
            resource.agent_git_dev_workstation
        )
        self.list_dev_workstation_agent_git_prs = async_to_raw_response_wrapper(
            resource.list_dev_workstation_agent_git_prs
        )
        self.list_dev_workstation_agent_git_repos = async_to_raw_response_wrapper(
            resource.list_dev_workstation_agent_git_repos
        )


class DevWorkstationsGitOps(ApiBaseSync):
    """Dev workstations git ops API."""

    @property
    def with_raw_response(self) -> DevWorkstationsGitOpsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsGitOpsWithRawResponse(self)

    def list_dev_workstation_agent_git_branches(
        self,
        id: UUID,
        *,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BranchList:
        """`GET /api/dev/workstations/{id}/agent/git/branches`.

        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/git/branches",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, BranchList)

    def agent_git_checkout_dev_workstation(
        self,
        id: UUID,
        *,
        branch: str,
        create: bool | None = None,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> BranchList:
        """`POST /api/dev/workstations/{id}/agent/git/checkout`.

        :param branch: Branch to switch to (or create when `create` is true).
        :param create: Create the branch from the current HEAD instead of switching to an existing one (`git checkout -b`).
        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/git/checkout",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "repo": repo,
                    },
                ),
                json_body=to_json_value(
                    CheckoutRequest(
                        branch=branch,
                        create=create,
                    ),
                    CheckoutRequest,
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
        return decode_response(response, BranchList)

    def agent_git_commit_dev_workstation(
        self,
        id: UUID,
        *,
        message: str,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CommitResponse:
        """`POST /api/dev/workstations/{id}/agent/git/commit`.

        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/git/commit",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "repo": repo,
                    },
                ),
                json_body=to_json_value(
                    CommitRequest(
                        message=message,
                    ),
                    CommitRequest,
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
        return decode_response(response, CommitResponse)

    def retrieve_dev_workstation_agent_git_diff(
        self,
        id: UUID,
        *,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> GitDiff:
        """`GET /api/dev/workstations/{id}/agent/git/diff`.

        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/git/diff",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, GitDiff)

    def agent_git_discard_dev_workstation(
        self,
        id: UUID,
        *,
        path: str,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/git/discard`.

        :param path: Repo-relative path to revert (`git checkout -- <path>`).
        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/git/discard",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "repo": repo,
                    },
                ),
                json_body=to_json_value(
                    DiscardRequest(
                        path=path,
                    ),
                    DiscardRequest,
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

    def agent_git_dev_workstation(
        self,
        id: UUID,
        *,
        title: str,
        allow_origin_mismatch: bool | None | Unset = UNSET,
        body: str | None = None,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PrResponse:
        """`POST /api/dev/workstations/{id}/agent/git/pr`.

        :param allow_origin_mismatch: Push even though the clone's `origin` is not the repository registered for this directory (a reused folder, or a deliberate repoint such as a fork). Without it such a push answers 409 `origin_mismatch`, with the real origin in `fields[1]`; resend with `true` only after the user confirmed that origin. Local commits never need it.
        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/git/pr",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "repo": repo,
                    },
                ),
                json_body=to_json_value(
                    PrRequest(
                        allow_origin_mismatch=allow_origin_mismatch,
                        body=body,
                        title=title,
                    ),
                    PrRequest,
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
        return decode_response(response, PrResponse)

    def list_dev_workstation_agent_git_prs(
        self,
        id: UUID,
        *,
        repo: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[PrSummary]:
        """`GET /api/dev/workstations/{id}/agent/git/prs`.

        :param repo: Clone directory under `/workspace`, as returned by `GET /api/dev/workstations/{id}/repositories`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/git/prs",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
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
        return decode_response(response, list[PrSummary])

    def list_dev_workstation_agent_git_repos(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[GitRepoStatus]:
        """`GET /api/dev/workstations/{id}/agent/git/repos`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/git/repos",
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
        return decode_response(response, list[GitRepoStatus])


class DevWorkstationsGitOpsWithRawResponse:
    """The methods of :class:`DevWorkstationsGitOps`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsGitOps) -> None:
        self.list_dev_workstation_agent_git_branches = to_raw_response_wrapper(
            resource.list_dev_workstation_agent_git_branches
        )
        self.agent_git_checkout_dev_workstation = to_raw_response_wrapper(
            resource.agent_git_checkout_dev_workstation
        )
        self.agent_git_commit_dev_workstation = to_raw_response_wrapper(
            resource.agent_git_commit_dev_workstation
        )
        self.retrieve_dev_workstation_agent_git_diff = to_raw_response_wrapper(
            resource.retrieve_dev_workstation_agent_git_diff
        )
        self.agent_git_discard_dev_workstation = to_raw_response_wrapper(
            resource.agent_git_discard_dev_workstation
        )
        self.agent_git_dev_workstation = to_raw_response_wrapper(
            resource.agent_git_dev_workstation
        )
        self.list_dev_workstation_agent_git_prs = to_raw_response_wrapper(
            resource.list_dev_workstation_agent_git_prs
        )
        self.list_dev_workstation_agent_git_repos = to_raw_response_wrapper(
            resource.list_dev_workstation_agent_git_repos
        )
