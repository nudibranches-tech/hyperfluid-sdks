# this file is @generated
"""Dev workstations agent chat permission policy API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    PermissionPolicyView,
    PolicyPreset,
    PolicyPresetLiteral,
    ToolPermission,
    UpdatePermissionPolicyRequest,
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
    from ..models import (
        ToolPermissionParam,
    )


class AsyncDevWorkstationsAgentChatPermissionPolicy(ApiBaseAsync):
    """Dev workstations agent chat permission policy API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncDevWorkstationsAgentChatPermissionPolicyWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDevWorkstationsAgentChatPermissionPolicyWithRawResponse(self)

    async def retrieve(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PermissionPolicyView:
        """`GET /api/dev/workstations/{id}/agent/permission-policy`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/permission-policy",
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
        return decode_response(response, PermissionPolicyView)

    async def update(
        self,
        id: UUID,
        *,
        preset: PolicyPreset | PolicyPresetLiteral | None | Unset = UNSET,
        tools: t.Sequence[ToolPermission | ToolPermissionParam] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PermissionPolicyView:
        """`PUT /api/dev/workstations/{id}/agent/permission-policy`.

        :param tools: Explicit per-tool policy. Used when `preset` is absent."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/dev/workstations/{id}/agent/permission-policy",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    UpdatePermissionPolicyRequest(
                        preset=preset,
                        tools=tools,
                    ),
                    UpdatePermissionPolicyRequest,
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
        return decode_response(response, PermissionPolicyView)

    async def reset_session(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/permission-policy/reset-session`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/permission-policy/reset-session",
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


class AsyncDevWorkstationsAgentChatPermissionPolicyWithRawResponse:
    """The methods of :class:`AsyncDevWorkstationsAgentChatPermissionPolicy`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDevWorkstationsAgentChatPermissionPolicy) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.reset_session = async_to_raw_response_wrapper(resource.reset_session)


class DevWorkstationsAgentChatPermissionPolicy(ApiBaseSync):
    """Dev workstations agent chat permission policy API."""

    @property
    def with_raw_response(
        self,
    ) -> DevWorkstationsAgentChatPermissionPolicyWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DevWorkstationsAgentChatPermissionPolicyWithRawResponse(self)

    def retrieve(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PermissionPolicyView:
        """`GET /api/dev/workstations/{id}/agent/permission-policy`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/dev/workstations/{id}/agent/permission-policy",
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
        return decode_response(response, PermissionPolicyView)

    def update(
        self,
        id: UUID,
        *,
        preset: PolicyPreset | PolicyPresetLiteral | None | Unset = UNSET,
        tools: t.Sequence[ToolPermission | ToolPermissionParam] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PermissionPolicyView:
        """`PUT /api/dev/workstations/{id}/agent/permission-policy`.

        :param tools: Explicit per-tool policy. Used when `preset` is absent."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/dev/workstations/{id}/agent/permission-policy",
                path_params={
                    "id": encode_path_param("id", id, "simple", False),
                },
                json_body=to_json_value(
                    UpdatePermissionPolicyRequest(
                        preset=preset,
                        tools=tools,
                    ),
                    UpdatePermissionPolicyRequest,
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
        return decode_response(response, PermissionPolicyView)

    def reset_session(
        self,
        id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/dev/workstations/{id}/agent/permission-policy/reset-session`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/dev/workstations/{id}/agent/permission-policy/reset-session",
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


class DevWorkstationsAgentChatPermissionPolicyWithRawResponse:
    """The methods of :class:`DevWorkstationsAgentChatPermissionPolicy`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DevWorkstationsAgentChatPermissionPolicy) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.reset_session = to_raw_response_wrapper(resource.reset_session)
