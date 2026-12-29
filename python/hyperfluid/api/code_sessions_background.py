# this file is @generated
"""Code sessions background API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    encode_path_param,
)


class AsyncCodeSessionsBackground(ApiBaseAsync):
    """Code sessions background API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCodeSessionsBackgroundWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCodeSessionsBackgroundWithRawResponse(self)

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background",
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

    async def abort(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        command_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort",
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
                    "command_id": command_id,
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


class AsyncCodeSessionsBackgroundWithRawResponse:
    """The methods of :class:`AsyncCodeSessionsBackground`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCodeSessionsBackground) -> None:
        self.create = async_to_raw_response_wrapper(resource.create)
        self.abort = async_to_raw_response_wrapper(resource.abort)


class CodeSessionsBackground(ApiBaseSync):
    """Code sessions background API."""

    @property
    def with_raw_response(self) -> CodeSessionsBackgroundWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CodeSessionsBackgroundWithRawResponse(self)

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background",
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

    def abort(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        command_id: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/background/{command_id}/abort",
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
                    "command_id": command_id,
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


class CodeSessionsBackgroundWithRawResponse:
    """The methods of :class:`CodeSessionsBackground`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CodeSessionsBackground) -> None:
        self.create = to_raw_response_wrapper(resource.create)
        self.abort = to_raw_response_wrapper(resource.abort)
