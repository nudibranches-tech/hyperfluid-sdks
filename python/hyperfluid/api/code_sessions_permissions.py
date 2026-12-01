# this file is @generated
"""Code sessions permissions API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    PendingPermission,
    PermissionReply,
    PermissionReplyLiteral,
    PermissionReplyRequest,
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
)

if t.TYPE_CHECKING:
    pass


class AsyncCodeSessionsPermissions(ApiBaseAsync):
    """Code sessions permissions API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCodeSessionsPermissionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCodeSessionsPermissionsWithRawResponse(self)

    async def list(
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
    ) -> builtins.list[PendingPermission]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions",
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
        return decode_response(response, list[PendingPermission])

    async def reply(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        rid: str,
        *,
        reply: PermissionReply | PermissionReplyLiteral,
        message: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions/{rid}/reply`.

        :param message: Optional human note forwarded to opencode (e.g. a reject reason)."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions/{rid}/reply",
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
                    "rid": rid,
                },
                json_body=to_json_value(
                    PermissionReplyRequest(
                        message=message,
                        reply=reply,
                    ),
                    PermissionReplyRequest,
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


class AsyncCodeSessionsPermissionsWithRawResponse:
    """The methods of :class:`AsyncCodeSessionsPermissions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCodeSessionsPermissions) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.reply = async_to_raw_response_wrapper(resource.reply)


class CodeSessionsPermissions(ApiBaseSync):
    """Code sessions permissions API."""

    @property
    def with_raw_response(self) -> CodeSessionsPermissionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CodeSessionsPermissionsWithRawResponse(self)

    def list(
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
    ) -> builtins.list[PendingPermission]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions",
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
        return decode_response(response, list[PendingPermission])

    def reply(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        rid: str,
        *,
        reply: PermissionReply | PermissionReplyLiteral,
        message: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions/{rid}/reply`.

        :param message: Optional human note forwarded to opencode (e.g. a reject reason)."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/permissions/{rid}/reply",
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
                    "rid": rid,
                },
                json_body=to_json_value(
                    PermissionReplyRequest(
                        message=message,
                        reply=reply,
                    ),
                    PermissionReplyRequest,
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


class CodeSessionsPermissionsWithRawResponse:
    """The methods of :class:`CodeSessionsPermissions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CodeSessionsPermissions) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.reply = to_raw_response_wrapper(resource.reply)
