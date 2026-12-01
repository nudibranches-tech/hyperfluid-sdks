# this file is @generated
"""Red team runs findings API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    RedTeamCodeHandoffResponse,
    RedTeamFindingResponse,
    RedTeamHandoffPromptResponse,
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


class AsyncRedTeamRunsFindings(ApiBaseAsync):
    """Red team runs findings API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRedTeamRunsFindingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRedTeamRunsFindingsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamFindingResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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
        return decode_response(response, list[RedTeamFindingResponse])

    async def retrieve_code_handoff(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        finding_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamCodeHandoffResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                    "finding_id": encode_path_param(
                        "finding_id", finding_id, "simple", False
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
        return decode_response(response, RedTeamCodeHandoffResponse)

    async def retrieve_handoff_prompt(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        finding_id: UUID,
        *,
        workstation_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamHandoffPromptResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/handoff-prompt`.

        :param workstation_id: The caller's own workstation, which must clone the audited repository."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/handoff-prompt",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                    "finding_id": encode_path_param(
                        "finding_id", finding_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "workstation_id": workstation_id,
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
        return decode_response(response, RedTeamHandoffPromptResponse)


class AsyncRedTeamRunsFindingsWithRawResponse:
    """The methods of :class:`AsyncRedTeamRunsFindings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRedTeamRunsFindings) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve_code_handoff = async_to_raw_response_wrapper(
            resource.retrieve_code_handoff
        )
        self.retrieve_handoff_prompt = async_to_raw_response_wrapper(
            resource.retrieve_handoff_prompt
        )


class RedTeamRunsFindings(ApiBaseSync):
    """Red team runs findings API."""

    @property
    def with_raw_response(self) -> RedTeamRunsFindingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RedTeamRunsFindingsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamFindingResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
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
        return decode_response(response, list[RedTeamFindingResponse])

    def retrieve_code_handoff(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        finding_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamCodeHandoffResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/code-handoff",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                    "finding_id": encode_path_param(
                        "finding_id", finding_id, "simple", False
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
        return decode_response(response, RedTeamCodeHandoffResponse)

    def retrieve_handoff_prompt(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        finding_id: UUID,
        *,
        workstation_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamHandoffPromptResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/handoff-prompt`.

        :param workstation_id: The caller's own workstation, which must clone the audited repository."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/findings/{finding_id}/handoff-prompt",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                    "finding_id": encode_path_param(
                        "finding_id", finding_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "workstation_id": workstation_id,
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
        return decode_response(response, RedTeamHandoffPromptResponse)


class RedTeamRunsFindingsWithRawResponse:
    """The methods of :class:`RedTeamRunsFindings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RedTeamRunsFindings) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve_code_handoff = to_raw_response_wrapper(
            resource.retrieve_code_handoff
        )
        self.retrieve_handoff_prompt = to_raw_response_wrapper(
            resource.retrieve_handoff_prompt
        )
