# this file is @generated
"""Dev workstations files API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateFolderRequest,
    FileContent,
    WriteFileRequest,
    WriteFileResponse,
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


class AsyncDevWorkstationsFiles(ApiBaseAsync):
    """Dev workstations files API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsFilesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsFilesWithRawResponse(self)

    async def retrieve_dev_workstation_agent_file(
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
    ) -> FileContent:
        """`GET /api/dev/workstations/{id}/agent/file`.

        :param path: Repo-relative path.
        :param repo: Clone directory of the repository the path is relative to, as returned by `GET /api/dev/workstations/{id}/repositories`. Absent = the primary repository, which is what a single-repo workstation always resolves to."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/file",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "path": path,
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
        return decode_response(response, FileContent)

    async def update_dev_workstation_agent_file(
        self,
        id: UUID,
        *,
        content: str,
        path: str,
        base_hash: str | None | Unset = UNSET,
        create_only: bool | None = None,
        repo: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WriteFileResponse:
        """`PUT /api/dev/workstations/{id}/agent/file`.

        :param base_hash: Hash the client loaded. The write is rejected with 409 if the on-disk file has diverged since (the agent or terminal edited it). Omit to force-write.
        :param create_only: Create a NEW file: the write is rejected with 409 when anything already exists at `path`, so "new file" in the tree can never clobber a file the listing does not show (an ignored `.env`, say).
        :param repo: Clone directory of the repository `path` is relative to. Absent = the primary repository."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/dev/workstations/{id}/agent/file",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    WriteFileRequest(
                        base_hash=base_hash,
                        content=content,
                        create_only=create_only,
                        path=path,
                        repo=repo,
                    ),
                    WriteFileRequest,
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
        return decode_response(response, WriteFileResponse)

    async def delete_dev_workstation_agent_file(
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
        """`DELETE /api/dev/workstations/{id}/agent/file`.

        :param path: Repo-relative path.
        :param repo: Clone directory of the repository the path is relative to, as returned by `GET /api/dev/workstations/{id}/repositories`. Absent = the primary repository, which is what a single-repo workstation always resolves to."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/dev/workstations/{id}/agent/file",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "path": path,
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


class AsyncDevWorkstationsFilesWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsFiles`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsFiles) -> None:
        self.retrieve_dev_workstation_agent_file = async_to_raw_response_wrapper(
            resource.retrieve_dev_workstation_agent_file
        )
        self.update_dev_workstation_agent_file = async_to_raw_response_wrapper(
            resource.update_dev_workstation_agent_file
        )
        self.delete_dev_workstation_agent_file = async_to_raw_response_wrapper(
            resource.delete_dev_workstation_agent_file
        )
        self.create_folder = async_to_raw_response_wrapper(resource.create_folder)


class DevWorkstationsFiles(ApiBaseSync):
    """Dev workstations files API."""

    @property
    def with_raw_response(self) -> DevWorkstationsFilesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsFilesWithRawResponse(self)

    def retrieve_dev_workstation_agent_file(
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
    ) -> FileContent:
        """`GET /api/dev/workstations/{id}/agent/file`.

        :param path: Repo-relative path.
        :param repo: Clone directory of the repository the path is relative to, as returned by `GET /api/dev/workstations/{id}/repositories`. Absent = the primary repository, which is what a single-repo workstation always resolves to."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/file",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "path": path,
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
        return decode_response(response, FileContent)

    def update_dev_workstation_agent_file(
        self,
        id: UUID,
        *,
        content: str,
        path: str,
        base_hash: str | None | Unset = UNSET,
        create_only: bool | None = None,
        repo: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WriteFileResponse:
        """`PUT /api/dev/workstations/{id}/agent/file`.

        :param base_hash: Hash the client loaded. The write is rejected with 409 if the on-disk file has diverged since (the agent or terminal edited it). Omit to force-write.
        :param create_only: Create a NEW file: the write is rejected with 409 when anything already exists at `path`, so "new file" in the tree can never clobber a file the listing does not show (an ignored `.env`, say).
        :param repo: Clone directory of the repository `path` is relative to. Absent = the primary repository."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/dev/workstations/{id}/agent/file",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    WriteFileRequest(
                        base_hash=base_hash,
                        content=content,
                        create_only=create_only,
                        path=path,
                        repo=repo,
                    ),
                    WriteFileRequest,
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
        return decode_response(response, WriteFileResponse)

    def delete_dev_workstation_agent_file(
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
        """`DELETE /api/dev/workstations/{id}/agent/file`.

        :param path: Repo-relative path.
        :param repo: Clone directory of the repository the path is relative to, as returned by `GET /api/dev/workstations/{id}/repositories`. Absent = the primary repository, which is what a single-repo workstation always resolves to."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/dev/workstations/{id}/agent/file",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "path": path,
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


class DevWorkstationsFilesWithRawResponse:
    """The methods of :class:`DevWorkstationsFiles`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsFiles) -> None:
        self.retrieve_dev_workstation_agent_file = to_raw_response_wrapper(
            resource.retrieve_dev_workstation_agent_file
        )
        self.update_dev_workstation_agent_file = to_raw_response_wrapper(
            resource.update_dev_workstation_agent_file
        )
        self.delete_dev_workstation_agent_file = to_raw_response_wrapper(
            resource.delete_dev_workstation_agent_file
        )
        self.create_folder = to_raw_response_wrapper(resource.create_folder)
