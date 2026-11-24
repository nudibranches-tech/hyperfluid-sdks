# this file is @generated
"""Red team findings API."""

from __future__ import annotations

import builtins
import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    RedTeamIdentityDetailResponse,
    RedTeamIdentityResponse,
    RedTeamOwnerValidationRequest,
    RedTeamRunResponse,
    RedTeamTriageEventResponse,
    RedTeamTriageRequest,
    RedTeamTriageState,
    RedTeamTriageStateLiteral,
    Verdict,
    VerdictLiteral,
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
    serialize_query_params,
)

if t.TYPE_CHECKING:
    pass


class AsyncRedTeamFindings(ApiBaseAsync):
    """Red team findings API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRedTeamFindingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRedTeamFindingsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        repository_id: UUID | None = None,
        verdict: Verdict | VerdictLiteral | None = None,
        triage_state: RedTeamTriageState | RedTeamTriageStateLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamIdentityResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "repository_id": repository_id,
                        "verdict": verdict,
                        "triage_state": triage_state,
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
        return decode_response(response, list[RedTeamIdentityResponse])

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        identity_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamIdentityDetailResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "identity_id": encode_path_param(
                        "identity_id", identity_id, "simple", False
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
        return decode_response(response, RedTeamIdentityDetailResponse)

    async def list_events(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        identity_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamTriageEventResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "identity_id": encode_path_param(
                        "identity_id", identity_id, "simple", False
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
        return decode_response(response, list[RedTeamTriageEventResponse])

    async def update_owner_validation(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        identity_id: UUID,
        *,
        validated: bool,
        reason: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamIdentityResponse:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "identity_id": encode_path_param(
                        "identity_id", identity_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RedTeamOwnerValidationRequest(
                        reason=reason,
                        validated=validated,
                    ),
                    RedTeamOwnerValidationRequest,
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
        return decode_response(response, RedTeamIdentityResponse)

    async def retest(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        identity_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamRunResponse:
        """Starts a re-test: a tracked, `quick` run scoped to the files the
        finding's latest record names, with the repository's prior context. Needs
        `red_team:run` (checked by the route) and `red_team:findings_read`
        (checked by the service, IDN-2)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/retest",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "identity_id": encode_path_param(
                        "identity_id", identity_id, "simple", False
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
        return decode_response(response, RedTeamRunResponse)

    async def update_triage(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        identity_id: UUID,
        *,
        state: RedTeamTriageState | RedTeamTriageStateLiteral,
        accepted_until: datetime | None | Unset = UNSET,
        reason: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamIdentityResponse:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage`.

        :param accepted_until: Required for `accepted_risk`, and only there: in the future, and at most `redTeam.maxRiskAcceptanceDays` away. The finding returns to `open` when it passes.
        :param reason: Required for `accepted_risk` and `false_positive`; at most 2,000 characters. Stored scrubbed of credential shapes."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "identity_id": encode_path_param(
                        "identity_id", identity_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RedTeamTriageRequest(
                        accepted_until=accepted_until,
                        reason=reason,
                        state=state,
                    ),
                    RedTeamTriageRequest,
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
        return decode_response(response, RedTeamIdentityResponse)


class AsyncRedTeamFindingsWithRawResponse:
    """The methods of :class:`AsyncRedTeamFindings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRedTeamFindings) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.list_events = async_to_raw_response_wrapper(resource.list_events)
        self.update_owner_validation = async_to_raw_response_wrapper(
            resource.update_owner_validation
        )
        self.retest = async_to_raw_response_wrapper(resource.retest)
        self.update_triage = async_to_raw_response_wrapper(resource.update_triage)


class RedTeamFindings(ApiBaseSync):
    """Red team findings API."""

    @property
    def with_raw_response(self) -> RedTeamFindingsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RedTeamFindingsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        repository_id: UUID | None = None,
        verdict: Verdict | VerdictLiteral | None = None,
        triage_state: RedTeamTriageState | RedTeamTriageStateLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamIdentityResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "repository_id": repository_id,
                        "verdict": verdict,
                        "triage_state": triage_state,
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
        return decode_response(response, list[RedTeamIdentityResponse])

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        identity_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamIdentityDetailResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "identity_id": encode_path_param(
                        "identity_id", identity_id, "simple", False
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
        return decode_response(response, RedTeamIdentityDetailResponse)

    def list_events(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        identity_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamTriageEventResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/events",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "identity_id": encode_path_param(
                        "identity_id", identity_id, "simple", False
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
        return decode_response(response, list[RedTeamTriageEventResponse])

    def update_owner_validation(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        identity_id: UUID,
        *,
        validated: bool,
        reason: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamIdentityResponse:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/owner-validation",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "identity_id": encode_path_param(
                        "identity_id", identity_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RedTeamOwnerValidationRequest(
                        reason=reason,
                        validated=validated,
                    ),
                    RedTeamOwnerValidationRequest,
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
        return decode_response(response, RedTeamIdentityResponse)

    def retest(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        identity_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamRunResponse:
        """Starts a re-test: a tracked, `quick` run scoped to the files the
        finding's latest record names, with the repository's prior context. Needs
        `red_team:run` (checked by the route) and `red_team:findings_read`
        (checked by the service, IDN-2)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/retest",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "identity_id": encode_path_param(
                        "identity_id", identity_id, "simple", False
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
        return decode_response(response, RedTeamRunResponse)

    def update_triage(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        identity_id: UUID,
        *,
        state: RedTeamTriageState | RedTeamTriageStateLiteral,
        accepted_until: datetime | None | Unset = UNSET,
        reason: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamIdentityResponse:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage`.

        :param accepted_until: Required for `accepted_risk`, and only there: in the future, and at most `redTeam.maxRiskAcceptanceDays` away. The finding returns to `open` when it passes.
        :param reason: Required for `accepted_risk` and `false_positive`; at most 2,000 characters. Stored scrubbed of credential shapes."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/findings/{identity_id}/triage",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "identity_id": encode_path_param(
                        "identity_id", identity_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    RedTeamTriageRequest(
                        accepted_until=accepted_until,
                        reason=reason,
                        state=state,
                    ),
                    RedTeamTriageRequest,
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
        return decode_response(response, RedTeamIdentityResponse)


class RedTeamFindingsWithRawResponse:
    """The methods of :class:`RedTeamFindings`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RedTeamFindings) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.list_events = to_raw_response_wrapper(resource.list_events)
        self.update_owner_validation = to_raw_response_wrapper(
            resource.update_owner_validation
        )
        self.retest = to_raw_response_wrapper(resource.retest)
        self.update_triage = to_raw_response_wrapper(resource.update_triage)
