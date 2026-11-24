# this file is @generated
"""Red team API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    RedTeamEnvironmentOverview,
    RedTeamOrganizationOverview,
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
from .red_team_findings import (
    AsyncRedTeamFindings,
    AsyncRedTeamFindingsWithRawResponse,
    RedTeamFindings,
    RedTeamFindingsWithRawResponse,
)
from .red_team_repositories import (
    AsyncRedTeamRepositories,
    AsyncRedTeamRepositoriesWithRawResponse,
    RedTeamRepositories,
    RedTeamRepositoriesWithRawResponse,
)
from .red_team_runs import (
    AsyncRedTeamRuns,
    AsyncRedTeamRunsWithRawResponse,
    RedTeamRuns,
    RedTeamRunsWithRawResponse,
)
from .red_team_schedules import (
    AsyncRedTeamSchedules,
    AsyncRedTeamSchedulesWithRawResponse,
    RedTeamSchedules,
    RedTeamSchedulesWithRawResponse,
)
from .red_team_settings import (
    AsyncRedTeamSettings,
    AsyncRedTeamSettingsWithRawResponse,
    RedTeamSettings,
    RedTeamSettingsWithRawResponse,
)


class AsyncRedTeam(ApiBaseAsync):
    """Red team API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRedTeamWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRedTeamWithRawResponse(self)

    @functools.cached_property
    def findings(self) -> AsyncRedTeamFindings:
        """The findings API."""
        return AsyncRedTeamFindings(self._cfg, self._httpx_client)

    @functools.cached_property
    def repositories(self) -> AsyncRedTeamRepositories:
        """The repositories API."""
        return AsyncRedTeamRepositories(self._cfg, self._httpx_client)

    @functools.cached_property
    def runs(self) -> AsyncRedTeamRuns:
        """The runs API."""
        return AsyncRedTeamRuns(self._cfg, self._httpx_client)

    @functools.cached_property
    def schedules(self) -> AsyncRedTeamSchedules:
        """The schedules API."""
        return AsyncRedTeamSchedules(self._cfg, self._httpx_client)

    @functools.cached_property
    def settings(self) -> AsyncRedTeamSettings:
        """The settings API."""
        return AsyncRedTeamSettings(self._cfg, self._httpx_client)

    async def get_red_team_environment_overview(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamEnvironmentOverview:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview",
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
        return decode_response(response, RedTeamEnvironmentOverview)

    async def get_red_team_organization_overview(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamOrganizationOverview:
        """`GET /api/v1/organizations/{organization_id}/red-team/overview`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/red-team/overview",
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
        return decode_response(response, RedTeamOrganizationOverview)


class AsyncRedTeamWithRawResponse:
    """The methods of :class:`AsyncRedTeam`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRedTeam) -> None:
        self._resource = resource
        self.get_red_team_environment_overview = async_to_raw_response_wrapper(
            resource.get_red_team_environment_overview
        )
        self.get_red_team_organization_overview = async_to_raw_response_wrapper(
            resource.get_red_team_organization_overview
        )

    @property
    def findings(self) -> AsyncRedTeamFindingsWithRawResponse:
        """The findings API."""
        return AsyncRedTeamFindingsWithRawResponse(self._resource.findings)

    @property
    def repositories(self) -> AsyncRedTeamRepositoriesWithRawResponse:
        """The repositories API."""
        return AsyncRedTeamRepositoriesWithRawResponse(self._resource.repositories)

    @property
    def runs(self) -> AsyncRedTeamRunsWithRawResponse:
        """The runs API."""
        return AsyncRedTeamRunsWithRawResponse(self._resource.runs)

    @property
    def schedules(self) -> AsyncRedTeamSchedulesWithRawResponse:
        """The schedules API."""
        return AsyncRedTeamSchedulesWithRawResponse(self._resource.schedules)

    @property
    def settings(self) -> AsyncRedTeamSettingsWithRawResponse:
        """The settings API."""
        return AsyncRedTeamSettingsWithRawResponse(self._resource.settings)


class RedTeam(ApiBaseSync):
    """Red team API."""

    @property
    def with_raw_response(self) -> RedTeamWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RedTeamWithRawResponse(self)

    @functools.cached_property
    def findings(self) -> RedTeamFindings:
        """The findings API."""
        return RedTeamFindings(self._cfg, self._httpx_client)

    @functools.cached_property
    def repositories(self) -> RedTeamRepositories:
        """The repositories API."""
        return RedTeamRepositories(self._cfg, self._httpx_client)

    @functools.cached_property
    def runs(self) -> RedTeamRuns:
        """The runs API."""
        return RedTeamRuns(self._cfg, self._httpx_client)

    @functools.cached_property
    def schedules(self) -> RedTeamSchedules:
        """The schedules API."""
        return RedTeamSchedules(self._cfg, self._httpx_client)

    @functools.cached_property
    def settings(self) -> RedTeamSettings:
        """The settings API."""
        return RedTeamSettings(self._cfg, self._httpx_client)

    def get_red_team_environment_overview(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamEnvironmentOverview:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/overview",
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
        return decode_response(response, RedTeamEnvironmentOverview)

    def get_red_team_organization_overview(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamOrganizationOverview:
        """`GET /api/v1/organizations/{organization_id}/red-team/overview`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/red-team/overview",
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
        return decode_response(response, RedTeamOrganizationOverview)


class RedTeamWithRawResponse:
    """The methods of :class:`RedTeam`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RedTeam) -> None:
        self._resource = resource
        self.get_red_team_environment_overview = to_raw_response_wrapper(
            resource.get_red_team_environment_overview
        )
        self.get_red_team_organization_overview = to_raw_response_wrapper(
            resource.get_red_team_organization_overview
        )

    @property
    def findings(self) -> RedTeamFindingsWithRawResponse:
        """The findings API."""
        return RedTeamFindingsWithRawResponse(self._resource.findings)

    @property
    def repositories(self) -> RedTeamRepositoriesWithRawResponse:
        """The repositories API."""
        return RedTeamRepositoriesWithRawResponse(self._resource.repositories)

    @property
    def runs(self) -> RedTeamRunsWithRawResponse:
        """The runs API."""
        return RedTeamRunsWithRawResponse(self._resource.runs)

    @property
    def schedules(self) -> RedTeamSchedulesWithRawResponse:
        """The schedules API."""
        return RedTeamSchedulesWithRawResponse(self._resource.schedules)

    @property
    def settings(self) -> RedTeamSettingsWithRawResponse:
        """The settings API."""
        return RedTeamSettingsWithRawResponse(self._resource.settings)
