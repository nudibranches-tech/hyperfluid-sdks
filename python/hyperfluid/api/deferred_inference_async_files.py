# this file is @generated
"""Deferred inference async files API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    LlmAsyncFileList,
    LlmAsyncFilePurpose,
    LlmAsyncFilePurposeLiteral,
    LlmAsyncFileView,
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


class AsyncDeferredInferenceAsyncFiles(ApiBaseAsync):
    """Deferred inference async files API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDeferredInferenceAsyncFilesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDeferredInferenceAsyncFilesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        purpose: LlmAsyncFilePurpose | LlmAsyncFilePurposeLiteral | None = None,
        after: UUID | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LlmAsyncFileList:
        """Files of the organization: batch inputs, and the outputs and error files of finished batches.

        :param after: `id` of the last file of the previous page.
        :param limit: Page size, 1 to 100, default 20."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/async-files",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "purpose": purpose,
                        "after": after,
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
        return decode_response(response, LlmAsyncFileList)

    async def retrieve(
        self,
        organization_id: UUID,
        file_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LlmAsyncFileView:
        """One file's metadata. Its content is downloaded through the public `/v1/files` API."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/async-files/{file_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "file_id": encode_path_param("file_id", file_id, "simple", False),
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
        return decode_response(response, LlmAsyncFileView)


class AsyncDeferredInferenceAsyncFilesWithRawResponse:
    """The methods of :class:`AsyncDeferredInferenceAsyncFiles`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDeferredInferenceAsyncFiles) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)


class DeferredInferenceAsyncFiles(ApiBaseSync):
    """Deferred inference async files API."""

    @property
    def with_raw_response(self) -> DeferredInferenceAsyncFilesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DeferredInferenceAsyncFilesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        purpose: LlmAsyncFilePurpose | LlmAsyncFilePurposeLiteral | None = None,
        after: UUID | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LlmAsyncFileList:
        """Files of the organization: batch inputs, and the outputs and error files of finished batches.

        :param after: `id` of the last file of the previous page.
        :param limit: Page size, 1 to 100, default 20."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/async-files",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "purpose": purpose,
                        "after": after,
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
        return decode_response(response, LlmAsyncFileList)

    def retrieve(
        self,
        organization_id: UUID,
        file_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> LlmAsyncFileView:
        """One file's metadata. Its content is downloaded through the public `/v1/files` API."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/sapience/async-files/{file_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "file_id": encode_path_param("file_id", file_id, "simple", False),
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
        return decode_response(response, LlmAsyncFileView)


class DeferredInferenceAsyncFilesWithRawResponse:
    """The methods of :class:`DeferredInferenceAsyncFiles`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DeferredInferenceAsyncFiles) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
