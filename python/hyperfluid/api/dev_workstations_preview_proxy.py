# this file is @generated
"""Dev workstations preview proxy API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AuthorizePreviewResponse,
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
)


class AsyncDevWorkstationsPreviewProxy(ApiBaseAsync):
    """Dev workstations preview proxy API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDevWorkstationsPreviewProxyWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsPreviewProxyWithRawResponse(self)

    async def authorize_preview(
        self,
        id: UUID,
        port: int,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AuthorizePreviewResponse:
        """`POST /api/dev/workstations/{id}/preview-authorize/{port}`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/preview-authorize/{port}",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "port": encode_path_param("port", port, "simple", False),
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
        return decode_response(response, AuthorizePreviewResponse)


class AsyncDevWorkstationsPreviewProxyWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsPreviewProxy`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsPreviewProxy) -> None:
        self.authorize_preview = async_to_raw_response_wrapper(
            resource.authorize_preview
        )


class DevWorkstationsPreviewProxy(ApiBaseSync):
    """Dev workstations preview proxy API."""

    @property
    def with_raw_response(self) -> DevWorkstationsPreviewProxyWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsPreviewProxyWithRawResponse(self)

    def authorize_preview(
        self,
        id: UUID,
        port: int,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AuthorizePreviewResponse:
        """`POST /api/dev/workstations/{id}/preview-authorize/{port}`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/preview-authorize/{port}",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                    "port": encode_path_param("port", port, "simple", False),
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
        return decode_response(response, AuthorizePreviewResponse)


class DevWorkstationsPreviewProxyWithRawResponse:
    """The methods of :class:`DevWorkstationsPreviewProxy`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsPreviewProxy) -> None:
        self.authorize_preview = to_raw_response_wrapper(resource.authorize_preview)
