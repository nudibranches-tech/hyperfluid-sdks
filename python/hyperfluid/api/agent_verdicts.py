# this file is @generated
"""Agent verdicts API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AgentVerdictDto,
    LiftAgentVerdictBody,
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


class AsyncAgentVerdicts(ApiBaseAsync):
    """Agent verdicts API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAgentVerdictsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAgentVerdictsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AgentVerdictDto]:
        """`GET /api/v1/organizations/{organization_id}/agent-verdicts`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/agent-verdicts",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, list[AgentVerdictDto])

    async def lift(
        self,
        organization_id: UUID,
        verdict_id: UUID,
        *,
        reason: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AgentVerdictDto:
        """`POST /api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift`.

        :param reason: Why the restriction is no longer needed; kept on the verdict."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "verdict_id": encode_path_param(
                        "verdict_id", verdict_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    LiftAgentVerdictBody(
                        reason=reason,
                    ),
                    LiftAgentVerdictBody,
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
        return decode_response(response, AgentVerdictDto)


class AsyncAgentVerdictsWithRawResponse:
    """The methods of :class:`AsyncAgentVerdicts`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAgentVerdicts) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.lift = async_to_raw_response_wrapper(resource.lift)


class AgentVerdicts(ApiBaseSync):
    """Agent verdicts API."""

    @property
    def with_raw_response(self) -> AgentVerdictsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AgentVerdictsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AgentVerdictDto]:
        """`GET /api/v1/organizations/{organization_id}/agent-verdicts`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/agent-verdicts",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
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
        return decode_response(response, list[AgentVerdictDto])

    def lift(
        self,
        organization_id: UUID,
        verdict_id: UUID,
        *,
        reason: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AgentVerdictDto:
        """`POST /api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift`.

        :param reason: Why the restriction is no longer needed; kept on the verdict."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/agent-verdicts/{verdict_id}/lift",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "verdict_id": encode_path_param(
                        "verdict_id", verdict_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    LiftAgentVerdictBody(
                        reason=reason,
                    ),
                    LiftAgentVerdictBody,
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
        return decode_response(response, AgentVerdictDto)


class AgentVerdictsWithRawResponse:
    """The methods of :class:`AgentVerdicts`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AgentVerdicts) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.lift = to_raw_response_wrapper(resource.lift)
