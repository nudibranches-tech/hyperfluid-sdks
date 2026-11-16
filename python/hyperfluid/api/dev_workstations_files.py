# this file is @generated
"""Dev workstations files API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateFolderRequest,
    WorkstationSearchResponse,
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
from .dev_workstations_files_file import (
    AsyncDevWorkstationsFilesFile,
    AsyncDevWorkstationsFilesFileWithRawResponse,
    DevWorkstationsFilesFile,
    DevWorkstationsFilesFileWithRawResponse,
)

if t.TYPE_CHECKING:
    pass


class AsyncDevWorkstationsFiles(ApiBaseAsync):
    """Dev workstations files API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsFilesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsFilesWithRawResponse(self)

    @functools.cached_property
    def file(self) -> AsyncDevWorkstationsFilesFile:
        """The file API."""
        return AsyncDevWorkstationsFilesFile(self._cfg, self._httpx_client)

    async def create_folder(
        self,
        id: UUID,
        *,
        path: str,
        repo: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/folder`.

        :param path: Repo-relative path of the folder to create; missing parents are created too.
        :param repo: Clone directory of the repository `path` is relative to. Absent = the primary repository."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/folder",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    CreateFolderRequest(
                        path=path,
                        repo=repo,
                    ),
                    CreateFolderRequest,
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

    async def search_workstation(
        self,
        id: UUID,
        *,
        q: str,
        repo: str | None = None,
        regex: bool | None = None,
        case_sensitive: bool | None = None,
        whole_word: bool | None = None,
        include: str | None = None,
        exclude: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationSearchResponse:
        """Search the text of the files of one clone.

        One read-exec permit per workstation is held for the whole search; a
        request waits up to 5 s for it before it is answered 429, so a fan-out over
        several clones queues instead of failing. The clone must still be the
        registered repository.

        :param q: The text to find: 1 to 256 characters, no line break. A plain string unless `regex` is set.
        :param repo: Clone directory of the repository to search, as returned by `GET /api/dev/workstations/{id}/repositories`. Absent = the primary one.
        :param regex: Read `q` as an extended regular expression (POSIX ERE). Back-references (`\\1`-`\\9`) are refused.
        :param case_sensitive: Match the case exactly. Off by default.
        :param whole_word: Match whole words only.
        :param include: Comma-separated globs a file must match to be searched (at most 8, 128 characters each). A glob without `/` matches at any depth, one ending in `/` the whole folder: `*.ts`, `src/`, `src/**/*.rs`.
        :param exclude: Comma-separated globs of files to leave out, same rules as `include`.
        :param limit: Most matches to return: 500 by default, 2000 at most."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/search",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "q": q,
                        "repo": repo,
                        "regex": regex,
                        "case_sensitive": case_sensitive,
                        "whole_word": whole_word,
                        "include": include,
                        "exclude": exclude,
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
        return decode_response(response, WorkstationSearchResponse)


class AsyncDevWorkstationsFilesWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsFiles`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsFiles) -> None:
        self._resource = resource
        self.create_folder = async_to_raw_response_wrapper(resource.create_folder)
        self.search_workstation = async_to_raw_response_wrapper(
            resource.search_workstation
        )

    @property
    def file(self) -> AsyncDevWorkstationsFilesFileWithRawResponse:
        """The file API."""
        return AsyncDevWorkstationsFilesFileWithRawResponse(self._resource.file)


class DevWorkstationsFiles(ApiBaseSync):
    """Dev workstations files API."""

    @property
    def with_raw_response(self) -> DevWorkstationsFilesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsFilesWithRawResponse(self)

    @functools.cached_property
    def file(self) -> DevWorkstationsFilesFile:
        """The file API."""
        return DevWorkstationsFilesFile(self._cfg, self._httpx_client)

    def create_folder(
        self,
        id: UUID,
        *,
        path: str,
        repo: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/folder`.

        :param path: Repo-relative path of the folder to create; missing parents are created too.
        :param repo: Clone directory of the repository `path` is relative to. Absent = the primary repository."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/folder",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    CreateFolderRequest(
                        path=path,
                        repo=repo,
                    ),
                    CreateFolderRequest,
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

    def search_workstation(
        self,
        id: UUID,
        *,
        q: str,
        repo: str | None = None,
        regex: bool | None = None,
        case_sensitive: bool | None = None,
        whole_word: bool | None = None,
        include: str | None = None,
        exclude: str | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkstationSearchResponse:
        """Search the text of the files of one clone.

        One read-exec permit per workstation is held for the whole search; a
        request waits up to 5 s for it before it is answered 429, so a fan-out over
        several clones queues instead of failing. The clone must still be the
        registered repository.

        :param q: The text to find: 1 to 256 characters, no line break. A plain string unless `regex` is set.
        :param repo: Clone directory of the repository to search, as returned by `GET /api/dev/workstations/{id}/repositories`. Absent = the primary one.
        :param regex: Read `q` as an extended regular expression (POSIX ERE). Back-references (`\\1`-`\\9`) are refused.
        :param case_sensitive: Match the case exactly. Off by default.
        :param whole_word: Match whole words only.
        :param include: Comma-separated globs a file must match to be searched (at most 8, 128 characters each). A glob without `/` matches at any depth, one ending in `/` the whole folder: `*.ts`, `src/`, `src/**/*.rs`.
        :param exclude: Comma-separated globs of files to leave out, same rules as `include`.
        :param limit: Most matches to return: 500 by default, 2000 at most."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/search",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "q": q,
                        "repo": repo,
                        "regex": regex,
                        "case_sensitive": case_sensitive,
                        "whole_word": whole_word,
                        "include": include,
                        "exclude": exclude,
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
        return decode_response(response, WorkstationSearchResponse)


class DevWorkstationsFilesWithRawResponse:
    """The methods of :class:`DevWorkstationsFiles`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsFiles) -> None:
        self._resource = resource
        self.create_folder = to_raw_response_wrapper(resource.create_folder)
        self.search_workstation = to_raw_response_wrapper(resource.search_workstation)

    @property
    def file(self) -> DevWorkstationsFilesFileWithRawResponse:
        """The file API."""
        return DevWorkstationsFilesFileWithRawResponse(self._resource.file)
