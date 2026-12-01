# this file is @generated
"""Code sessions files API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CodeFileContent,
    CodeFileEntry,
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


class AsyncCodeSessionsFiles(ApiBaseAsync):
    """Code sessions files API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCodeSessionsFilesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCodeSessionsFilesWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        path: str | None = None,
        repository: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeFileContent:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file`.

        :param path: Path relative to the repository (empty = its root).
        :param repository: The repository name. Absent = `/workspace` (every clone, credential files left out) for the owner; the primary clone for anyone else, or, in a scratch session, `/workspace` without its hidden paths."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "path": path,
                        "repository": repository,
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
        return decode_response(response, CodeFileContent)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        path: str | None = None,
        repository: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[CodeFileEntry]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files`.

        :param path: Path relative to the repository (empty = its root).
        :param repository: The repository name. Absent = `/workspace` (every clone, credential files left out) for the owner; the primary clone for anyone else, or, in a scratch session, `/workspace` without its hidden paths."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "path": path,
                        "repository": repository,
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
        return decode_response(response, list[CodeFileEntry])


class AsyncCodeSessionsFilesWithRawResponse:
    """The methods of :class:`AsyncCodeSessionsFiles`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCodeSessionsFiles) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.list = async_to_raw_response_wrapper(resource.list)


class CodeSessionsFiles(ApiBaseSync):
    """Code sessions files API."""

    @property
    def with_raw_response(self) -> CodeSessionsFilesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CodeSessionsFilesWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        path: str | None = None,
        repository: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeFileContent:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file`.

        :param path: Path relative to the repository (empty = its root).
        :param repository: The repository name. Absent = `/workspace` (every clone, credential files left out) for the owner; the primary clone for anyone else, or, in a scratch session, `/workspace` without its hidden paths."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/file",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "path": path,
                        "repository": repository,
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
        return decode_response(response, CodeFileContent)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        path: str | None = None,
        repository: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[CodeFileEntry]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files`.

        :param path: Path relative to the repository (empty = its root).
        :param repository: The repository name. Absent = `/workspace` (every clone, credential files left out) for the owner; the primary clone for anyone else, or, in a scratch session, `/workspace` without its hidden paths."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/files",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "session_id": encode_path_param(
                        "session_id", session_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "path": path,
                        "repository": repository,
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
        return decode_response(response, list[CodeFileEntry])


class CodeSessionsFilesWithRawResponse:
    """The methods of :class:`CodeSessionsFiles`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CodeSessionsFiles) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.list = to_raw_response_wrapper(resource.list)
