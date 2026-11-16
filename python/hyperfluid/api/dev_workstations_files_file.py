# this file is @generated
"""Dev workstations files file API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    FileContent,
    MoveWorkstationPathRequest,
    WriteFileRequest,
    WriteFileResponse,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncBinaryResponse,
    BinaryResponse,
    UploadContent,
)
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


class AsyncDevWorkstationsFilesFile(ApiBaseAsync):
    """Dev workstations files file API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsFilesFileWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsFilesFileWithRawResponse(self)

    async def retrieve(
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

    async def update(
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

    async def delete(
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

    async def download(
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
    ) -> AsyncBinaryResponse:
        """Download a file, or a folder as a `.tar.gz`.

        Buffered (the answer carries its `Content-Length`), under the same read
        confinement as a file view: a symlinked file or directory that leaves the
        clone is refused. Never served as `text/*`, so the bytes cannot run as script
        on the console's origin.

        :param path: Repo-relative path of the file or folder.
        :param repo: Clone directory `path` is relative to. Absent = the primary repository."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/file/download",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "path": path,
                        "repo": repo,
                    },
                ),
                binary=True,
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
        return AsyncBinaryResponse(response)

    async def move(
        self,
        id: UUID,
        *,
        from_: str,
        to: str,
        overwrite: bool | None = None,
        repo: str | None | Unset = UNSET,
        to_repo: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Rename or move a file or folder, inside one clone or into another.

        :param from_: Repo-relative path of the entry to move.
        :param overwrite: Replace `to` when it is a file and `from` is a file too. Otherwise anything already at `to` is a 409.
        :param repo: Clone directory `from` is relative to. Absent = the primary repository.
        :param to: Repo-relative path it should have afterwards (its new name included).
        :param to_repo: Clone directory `to` is relative to. Absent = the same clone as `from`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/file/move",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    MoveWorkstationPathRequest(
                        from_=from_,
                        overwrite=overwrite,
                        repo=repo,
                        to=to,
                        to_repo=to_repo,
                    ),
                    MoveWorkstationPathRequest,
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

    async def upload(
        self,
        id: UUID,
        body: UploadContent,
        *,
        path: str,
        repo: str | None = None,
        overwrite: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WriteFileResponse:
        """Upload one file into a clone, streamed.

        Two execs, as a write is (a kube exec fed stdin drops its stdout when stdin
        closes): the body streams into a temp file whose sha256 is computed on the
        way, then a stdin-less exec verifies it, applies the same confinement and
        conflict rules as a create or a save, and moves it into place.

        :param path: Repo-relative path the file is written to (its name included).
        :param repo: Clone directory `path` is relative to. Absent = the primary repository.
        :param overwrite: Replace the file when one is already there. Off by default: anything at `path` is then a 409."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/file/upload",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "path": path,
                        "repo": repo,
                        "overwrite": overwrite,
                    },
                ),
                upload_body=body,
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


class AsyncDevWorkstationsFilesFileWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsFilesFile`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsFilesFile) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.download = async_to_raw_response_wrapper(resource.download)
        self.move = async_to_raw_response_wrapper(resource.move)
        self.upload = async_to_raw_response_wrapper(resource.upload)


class DevWorkstationsFilesFile(ApiBaseSync):
    """Dev workstations files file API."""

    @property
    def with_raw_response(self) -> DevWorkstationsFilesFileWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsFilesFileWithRawResponse(self)

    def retrieve(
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

    def update(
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

    def delete(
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

    def download(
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
    ) -> BinaryResponse:
        """Download a file, or a folder as a `.tar.gz`.

        Buffered (the answer carries its `Content-Length`), under the same read
        confinement as a file view: a symlinked file or directory that leaves the
        clone is refused. Never served as `text/*`, so the bytes cannot run as script
        on the console's origin.

        :param path: Repo-relative path of the file or folder.
        :param repo: Clone directory `path` is relative to. Absent = the primary repository."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/file/download",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "path": path,
                        "repo": repo,
                    },
                ),
                binary=True,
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
        return BinaryResponse(response)

    def move(
        self,
        id: UUID,
        *,
        from_: str,
        to: str,
        overwrite: bool | None = None,
        repo: str | None | Unset = UNSET,
        to_repo: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Rename or move a file or folder, inside one clone or into another.

        :param from_: Repo-relative path of the entry to move.
        :param overwrite: Replace `to` when it is a file and `from` is a file too. Otherwise anything already at `to` is a 409.
        :param repo: Clone directory `from` is relative to. Absent = the primary repository.
        :param to: Repo-relative path it should have afterwards (its new name included).
        :param to_repo: Clone directory `to` is relative to. Absent = the same clone as `from`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/file/move",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    MoveWorkstationPathRequest(
                        from_=from_,
                        overwrite=overwrite,
                        repo=repo,
                        to=to,
                        to_repo=to_repo,
                    ),
                    MoveWorkstationPathRequest,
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

    def upload(
        self,
        id: UUID,
        body: UploadContent,
        *,
        path: str,
        repo: str | None = None,
        overwrite: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WriteFileResponse:
        """Upload one file into a clone, streamed.

        Two execs, as a write is (a kube exec fed stdin drops its stdout when stdin
        closes): the body streams into a temp file whose sha256 is computed on the
        way, then a stdin-less exec verifies it, applies the same confinement and
        conflict rules as a create or a save, and moves it into place.

        :param path: Repo-relative path the file is written to (its name included).
        :param repo: Clone directory `path` is relative to. Absent = the primary repository.
        :param overwrite: Replace the file when one is already there. Off by default: anything at `path` is then a 409."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/file/upload",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                query_params=serialize_query_params(
                    {
                        "path": path,
                        "repo": repo,
                        "overwrite": overwrite,
                    },
                ),
                upload_body=body,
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


class DevWorkstationsFilesFileWithRawResponse:
    """The methods of :class:`DevWorkstationsFilesFile`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsFilesFile) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.download = to_raw_response_wrapper(resource.download)
        self.move = to_raw_response_wrapper(resource.move)
        self.upload = to_raw_response_wrapper(resource.upload)
