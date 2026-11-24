# this file is @generated
"""Red team schedules API."""

from __future__ import annotations

import builtins
import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateRedTeamScheduleRequest,
    RedTeamProfile,
    RedTeamProfileLiteral,
    RedTeamScheduleResponse,
    UpdateRedTeamScheduleRequest,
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


class AsyncRedTeamSchedules(ApiBaseAsync):
    """Red team schedules API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRedTeamSchedulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRedTeamSchedulesWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamScheduleResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[RedTeamScheduleResponse])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        cron: str,
        profile: RedTeamProfile | RedTeamProfileLiteral,
        repository_id: UUID,
        budget: int | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        scope_paths: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamScheduleResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules`.

        :param budget: Agent invocations per run. Absent: the profile's default, resolved when each run is reconciled.
        :param cron: Five fields (minute hour day-of-month month day-of-week, Sunday 0) or `@hourly`, `@daily`, `@weekly`, `@monthly`; at most once an hour. UTC.
        :param model: The model each run requests, one the `red_team_allowed_models` rule lists (checked now and at every fire). Absent: the platform default, resolved when each run is reconciled."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateRedTeamScheduleRequest(
                        budget=budget,
                        cron=cron,
                        model=model,
                        profile=profile,
                        repository_id=repository_id,
                        scope_paths=scope_paths,
                    ),
                    CreateRedTeamScheduleRequest,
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
        return decode_response(response, RedTeamScheduleResponse)

    async def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        schedule_id: UUID,
        *,
        cron: str,
        enabled: bool,
        profile: RedTeamProfile | RedTeamProfileLiteral,
        budget: int | None | Unset = UNSET,
        expected_updated_at: datetime | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        scope_paths: builtins.list[str] | None | Unset = UNSET,
        take_ownership: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamScheduleResponse:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}`.

        :param enabled: Enabling clears the last refusal and needs the `red_team_scheduled_runs` rule.
        :param expected_updated_at: The schedule's `updated_at` as the caller read it. When given, the replace is refused with 409 if the schedule changed since (a fire disabled it or recorded a refusal, another manager edited it), so a replace built from an earlier read never silently undoes it. Absent: replace whatever is stored.
        :param model: Absent: the platform default (a replace, so absent clears a model).
        :param take_ownership: Makes the caller the owner: how a manager takes over a schedule whose owner lost the permission."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "schedule_id": encode_path_param(
                        "schedule_id", schedule_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateRedTeamScheduleRequest(
                        budget=budget,
                        cron=cron,
                        enabled=enabled,
                        expected_updated_at=expected_updated_at,
                        model=model,
                        profile=profile,
                        scope_paths=scope_paths,
                        take_ownership=take_ownership,
                    ),
                    UpdateRedTeamScheduleRequest,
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
        return decode_response(response, RedTeamScheduleResponse)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        schedule_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "schedule_id": encode_path_param(
                        "schedule_id", schedule_id, "simple", False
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


class AsyncRedTeamSchedulesWithRawResponse:
    """The methods of :class:`AsyncRedTeamSchedules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRedTeamSchedules) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class RedTeamSchedules(ApiBaseSync):
    """Red team schedules API."""

    @property
    def with_raw_response(self) -> RedTeamSchedulesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RedTeamSchedulesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamScheduleResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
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
        return decode_response(response, list[RedTeamScheduleResponse])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        cron: str,
        profile: RedTeamProfile | RedTeamProfileLiteral,
        repository_id: UUID,
        budget: int | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        scope_paths: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamScheduleResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules`.

        :param budget: Agent invocations per run. Absent: the profile's default, resolved when each run is reconciled.
        :param cron: Five fields (minute hour day-of-month month day-of-week, Sunday 0) or `@hourly`, `@daily`, `@weekly`, `@monthly`; at most once an hour. UTC.
        :param model: The model each run requests, one the `red_team_allowed_models` rule lists (checked now and at every fire). Absent: the platform default, resolved when each run is reconciled."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateRedTeamScheduleRequest(
                        budget=budget,
                        cron=cron,
                        model=model,
                        profile=profile,
                        repository_id=repository_id,
                        scope_paths=scope_paths,
                    ),
                    CreateRedTeamScheduleRequest,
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
        return decode_response(response, RedTeamScheduleResponse)

    def update(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        schedule_id: UUID,
        *,
        cron: str,
        enabled: bool,
        profile: RedTeamProfile | RedTeamProfileLiteral,
        budget: int | None | Unset = UNSET,
        expected_updated_at: datetime | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        scope_paths: builtins.list[str] | None | Unset = UNSET,
        take_ownership: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamScheduleResponse:
        """`PUT /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}`.

        :param enabled: Enabling clears the last refusal and needs the `red_team_scheduled_runs` rule.
        :param expected_updated_at: The schedule's `updated_at` as the caller read it. When given, the replace is refused with 409 if the schedule changed since (a fire disabled it or recorded a refusal, another manager edited it), so a replace built from an earlier read never silently undoes it. Absent: replace whatever is stored.
        :param model: Absent: the platform default (a replace, so absent clears a model).
        :param take_ownership: Makes the caller the owner: how a manager takes over a schedule whose owner lost the permission."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "schedule_id": encode_path_param(
                        "schedule_id", schedule_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateRedTeamScheduleRequest(
                        budget=budget,
                        cron=cron,
                        enabled=enabled,
                        expected_updated_at=expected_updated_at,
                        model=model,
                        profile=profile,
                        scope_paths=scope_paths,
                        take_ownership=take_ownership,
                    ),
                    UpdateRedTeamScheduleRequest,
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
        return decode_response(response, RedTeamScheduleResponse)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        schedule_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/schedules/{schedule_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "schedule_id": encode_path_param(
                        "schedule_id", schedule_id, "simple", False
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


class RedTeamSchedulesWithRawResponse:
    """The methods of :class:`RedTeamSchedules`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RedTeamSchedules) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
