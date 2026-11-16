# this file is @generated
"""Dev workstations agent chat files API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    WorkstationFile,
    WorkstationFileFindResponse,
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


class AsyncDevWorkstationsAgentChatFiles(ApiBaseAsync):
    """Dev workstations agent chat files API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsAgentChatFilesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsAgentChatFilesWithRawResponse(self)

    async def list(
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
    ) -> builtins.list[WorkstationFile]:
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

    async def find(
        self,
        id: UUID,
        *,
        q: str,
        repo: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationFileFindResponse:
        """The quick-open fallback: the files of one clone whose path contains the
        query's characters in order (`git ls-files -co --exclude-standard`, so
        `.gitignore` is honoured).

        The browser ranks the listing it already holds and calls this only for a
        root whose listing came back truncated (D10.4). The query is data: it is
        turned into a case-insensitive subsequence pattern here, every character
        escaped, so nothing the user types is ever a regex. The permit, the origin
        check and the hardened git are the listing's.

        :param q: What the user typed: its characters must appear in this order in the path, case-insensitively (VS Code's fuzzy file match). Never a regex: 1 to 128 characters, no control character.
        :param repo: Clone directory of the repository to search, as returned by `GET /api/dev/workstations/{id}/repositories`. Absent = the primary one.
        :param limit: Most matches to return: 200 by default, 500 at most."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/files/find",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "q": q,
                        "repo": repo,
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
        return decode_response(response, WorkstationFileFindResponse)


class AsyncDevWorkstationsAgentChatFilesWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsAgentChatFiles`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsAgentChatFiles) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.find = async_to_raw_response_wrapper(resource.find)


class DevWorkstationsAgentChatFiles(ApiBaseSync):
    """Dev workstations agent chat files API."""

    @property
    def with_raw_response(self) -> DevWorkstationsAgentChatFilesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsAgentChatFilesWithRawResponse(self)

    def list(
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
    ) -> builtins.list[WorkstationFile]:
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

    def find(
        self,
        id: UUID,
        *,
        q: str,
        repo: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationFileFindResponse:
        """The quick-open fallback: the files of one clone whose path contains the
        query's characters in order (`git ls-files -co --exclude-standard`, so
        `.gitignore` is honoured).

        The browser ranks the listing it already holds and calls this only for a
        root whose listing came back truncated (D10.4). The query is data: it is
        turned into a case-insensitive subsequence pattern here, every character
        escaped, so nothing the user types is ever a regex. The permit, the origin
        check and the hardened git are the listing's.

        :param q: What the user typed: its characters must appear in this order in the path, case-insensitively (VS Code's fuzzy file match). Never a regex: 1 to 128 characters, no control character.
        :param repo: Clone directory of the repository to search, as returned by `GET /api/dev/workstations/{id}/repositories`. Absent = the primary one.
        :param limit: Most matches to return: 200 by default, 500 at most."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/files/find",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "q": q,
                        "repo": repo,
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
        return decode_response(response, WorkstationFileFindResponse)


class DevWorkstationsAgentChatFilesWithRawResponse:
    """The methods of :class:`DevWorkstationsAgentChatFiles`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsAgentChatFiles) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.find = to_raw_response_wrapper(resource.find)
