# this file is @generated
"""Code sessions access asks API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AcknowledgeCodeAccessAsksRequest,
    ApproveCodeAccessAskRequest,
    AskedPermission,
    CodeAccessAsk,
    DenyCodeAccessAskRequest,
    FileCodeAccessAskRequest,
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
        AskedPermissionParam,
    )


class AsyncCodeSessionsAccessAsks(ApiBaseAsync):
    """Code sessions access asks API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCodeSessionsAccessAsksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCodeSessionsAccessAsksWithRawResponse(self)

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
    ) -> builtins.list[CodeAccessAsk]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks",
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
        return decode_response(response, list[CodeAccessAsk])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        permissions: t.Sequence[AskedPermission | AskedPermissionParam],
        reason: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[CodeAccessAsk]:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks`.

        :param permissions: The permissions asked for together, 1 to 10.
        :param reason: Why the agent needs them, shown to the owner. 1 to 2000 characters."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks",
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
                json_body=to_json_value(
                    FileCodeAccessAskRequest(
                        permissions=permissions,
                        reason=reason,
                    ),
                    FileCodeAccessAskRequest,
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
        return decode_response(response, list[CodeAccessAsk])

    async def acknowledge(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        resume_ids: builtins.list[UUID],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge`.

        :param resume_ids: `resume_id`s of the asks whose decisions the agent read itself."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge",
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
                json_body=to_json_value(
                    AcknowledgeCodeAccessAsksRequest(
                        resume_ids=resume_ids,
                    ),
                    AcknowledgeCodeAccessAsksRequest,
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

    async def approve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        ask_id: UUID,
        *,
        note: str | None | Unset = UNSET,
        scopes: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeAccessAsk:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/approve`.

        :param scopes: Narrower scopes than the one asked for, one grant each; absent keeps the scope asked for."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/approve",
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
                    "ask_id": encode_path_param("ask_id", ask_id, "simple", False),
                },
                json_body=to_json_value(
                    ApproveCodeAccessAskRequest(
                        note=note,
                        scopes=scopes,
                    ),
                    ApproveCodeAccessAskRequest,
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
        return decode_response(response, CodeAccessAsk)

    async def deny(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        ask_id: UUID,
        *,
        note: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeAccessAsk:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/deny`.

        :param note: Told to the agent."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/deny",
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
                    "ask_id": encode_path_param("ask_id", ask_id, "simple", False),
                },
                json_body=to_json_value(
                    DenyCodeAccessAskRequest(
                        note=note,
                    ),
                    DenyCodeAccessAskRequest,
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
        return decode_response(response, CodeAccessAsk)


class AsyncCodeSessionsAccessAsksWithRawResponse:
    """The methods of :class:`AsyncCodeSessionsAccessAsks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCodeSessionsAccessAsks) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.acknowledge = async_to_raw_response_wrapper(resource.acknowledge)
        self.approve = async_to_raw_response_wrapper(resource.approve)
        self.deny = async_to_raw_response_wrapper(resource.deny)


class CodeSessionsAccessAsks(ApiBaseSync):
    """Code sessions access asks API."""

    @property
    def with_raw_response(self) -> CodeSessionsAccessAsksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CodeSessionsAccessAsksWithRawResponse(self)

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
    ) -> builtins.list[CodeAccessAsk]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks",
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
        return decode_response(response, list[CodeAccessAsk])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        permissions: t.Sequence[AskedPermission | AskedPermissionParam],
        reason: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[CodeAccessAsk]:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks`.

        :param permissions: The permissions asked for together, 1 to 10.
        :param reason: Why the agent needs them, shown to the owner. 1 to 2000 characters."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks",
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
                json_body=to_json_value(
                    FileCodeAccessAskRequest(
                        permissions=permissions,
                        reason=reason,
                    ),
                    FileCodeAccessAskRequest,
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
        return decode_response(response, list[CodeAccessAsk])

    def acknowledge(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        *,
        resume_ids: builtins.list[UUID],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge`.

        :param resume_ids: `resume_id`s of the asks whose decisions the agent read itself."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/acknowledge",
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
                json_body=to_json_value(
                    AcknowledgeCodeAccessAsksRequest(
                        resume_ids=resume_ids,
                    ),
                    AcknowledgeCodeAccessAsksRequest,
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

    def approve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        ask_id: UUID,
        *,
        note: str | None | Unset = UNSET,
        scopes: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeAccessAsk:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/approve`.

        :param scopes: Narrower scopes than the one asked for, one grant each; absent keeps the scope asked for."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/approve",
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
                    "ask_id": encode_path_param("ask_id", ask_id, "simple", False),
                },
                json_body=to_json_value(
                    ApproveCodeAccessAskRequest(
                        note=note,
                        scopes=scopes,
                    ),
                    ApproveCodeAccessAskRequest,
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
        return decode_response(response, CodeAccessAsk)

    def deny(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        session_id: UUID,
        ask_id: UUID,
        *,
        note: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CodeAccessAsk:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/deny`.

        :param note: Told to the agent."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/code/sessions/{session_id}/access-asks/{ask_id}/deny",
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
                    "ask_id": encode_path_param("ask_id", ask_id, "simple", False),
                },
                json_body=to_json_value(
                    DenyCodeAccessAskRequest(
                        note=note,
                    ),
                    DenyCodeAccessAskRequest,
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
        return decode_response(response, CodeAccessAsk)


class CodeSessionsAccessAsksWithRawResponse:
    """The methods of :class:`CodeSessionsAccessAsks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CodeSessionsAccessAsks) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.acknowledge = to_raw_response_wrapper(resource.acknowledge)
        self.approve = to_raw_response_wrapper(resource.approve)
        self.deny = to_raw_response_wrapper(resource.deny)
