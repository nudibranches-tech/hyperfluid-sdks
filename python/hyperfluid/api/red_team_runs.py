# this file is @generated
"""Red team runs API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    RedTeamDocumentResponse,
    RedTeamFindingsExport,
    RedTeamProfile,
    RedTeamProfileLiteral,
    RedTeamRunResponse,
    RedTeamRunState,
    RedTeamRunStateLiteral,
    RedTeamValidationErrorsResponse,
    StartRedTeamRunRequest,
    WorkloadEgress,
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
from .red_team_runs_coverage import (
    AsyncRedTeamRunsCoverage,
    AsyncRedTeamRunsCoverageWithRawResponse,
    RedTeamRunsCoverage,
    RedTeamRunsCoverageWithRawResponse,
)
from .red_team_runs_findings import (
    AsyncRedTeamRunsFindings,
    AsyncRedTeamRunsFindingsWithRawResponse,
    RedTeamRunsFindings,
    RedTeamRunsFindingsWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        WorkloadEgressParam,
    )


class AsyncRedTeamRuns(ApiBaseAsync):
    """Red team runs API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRedTeamRunsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRedTeamRunsWithRawResponse(self)

    @functools.cached_property
    def coverage(self) -> AsyncRedTeamRunsCoverage:
        """The coverage API."""
        return AsyncRedTeamRunsCoverage(self._cfg, self._httpx_client)

    @functools.cached_property
    def findings(self) -> AsyncRedTeamRunsFindings:
        """The findings API."""
        return AsyncRedTeamRunsFindings(self._cfg, self._httpx_client)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        repository_id: UUID | None = None,
        status: RedTeamRunState | RedTeamRunStateLiteral | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamRunResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs`.

        :param limit: At most 200; default 50."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs",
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
                        "status": status,
                        "limit": limit,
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
        return decode_response(response, list[RedTeamRunResponse])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        profile: RedTeamProfile | RedTeamProfileLiteral,
        repository_id: UUID,
        budget: int | None | Unset = UNSET,
        diff_base: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        ref: str | None | Unset = UNSET,
        scope_paths: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamRunResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs`.

        :param budget: Agent invocations. Absent: the profile's default.
        :param model: The model the audit runs on. Absent: the environment's audit model, else the platform default. A model the `red_team_allowed_models` rule does not list is reached only while it is served in the cluster.
        :param ref: A branch, tag or commit other than the tracked ref; needs the `red_team_branch_runs` rule. Absent: the tracked ref."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    StartRedTeamRunRequest(
                        budget=budget,
                        diff_base=diff_base,
                        egress=egress,
                        model=model,
                        profile=profile,
                        ref=ref,
                        repository_id=repository_id,
                        scope_paths=scope_paths,
                    ),
                    StartRedTeamRunRequest,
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
        return decode_response(response, RedTeamRunResponse)

    async def retrieve(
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
    ) -> RedTeamRunResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}",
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
        return decode_response(response, RedTeamRunResponse)

    async def cancel(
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
    ) -> RedTeamRunResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel",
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
        return decode_response(response, RedTeamRunResponse)

    async def retrieve_document(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        kind: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamDocumentResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                    "kind": kind,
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
        return decode_response(response, RedTeamDocumentResponse)

    async def export_findings(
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
    ) -> RedTeamFindingsExport:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings",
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
        return decode_response(response, RedTeamFindingsExport)

    async def export_sarif(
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
    ) -> t.Any:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif",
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
        return decode_response(response, t.Any)

    async def list_validation_errors(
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
    ) -> RedTeamValidationErrorsResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors",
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
        return decode_response(response, RedTeamValidationErrorsResponse)


class AsyncRedTeamRunsWithRawResponse:
    """The methods of :class:`AsyncRedTeamRuns`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRedTeamRuns) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.cancel = async_to_raw_response_wrapper(resource.cancel)
        self.retrieve_document = async_to_raw_response_wrapper(
            resource.retrieve_document
        )
        self.export_findings = async_to_raw_response_wrapper(resource.export_findings)
        self.export_sarif = async_to_raw_response_wrapper(resource.export_sarif)
        self.list_validation_errors = async_to_raw_response_wrapper(
            resource.list_validation_errors
        )

    @property
    def coverage(self) -> AsyncRedTeamRunsCoverageWithRawResponse:
        """The coverage API."""
        return AsyncRedTeamRunsCoverageWithRawResponse(self._resource.coverage)

    @property
    def findings(self) -> AsyncRedTeamRunsFindingsWithRawResponse:
        """The findings API."""
        return AsyncRedTeamRunsFindingsWithRawResponse(self._resource.findings)


class RedTeamRuns(ApiBaseSync):
    """Red team runs API."""

    @property
    def with_raw_response(self) -> RedTeamRunsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RedTeamRunsWithRawResponse(self)

    @functools.cached_property
    def coverage(self) -> RedTeamRunsCoverage:
        """The coverage API."""
        return RedTeamRunsCoverage(self._cfg, self._httpx_client)

    @functools.cached_property
    def findings(self) -> RedTeamRunsFindings:
        """The findings API."""
        return RedTeamRunsFindings(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        repository_id: UUID | None = None,
        status: RedTeamRunState | RedTeamRunStateLiteral | None = None,
        limit: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[RedTeamRunResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs`.

        :param limit: At most 200; default 50."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs",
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
                        "status": status,
                        "limit": limit,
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
        return decode_response(response, list[RedTeamRunResponse])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        profile: RedTeamProfile | RedTeamProfileLiteral,
        repository_id: UUID,
        budget: int | None | Unset = UNSET,
        diff_base: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        model: str | None | Unset = UNSET,
        ref: str | None | Unset = UNSET,
        scope_paths: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamRunResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs`.

        :param budget: Agent invocations. Absent: the profile's default.
        :param model: The model the audit runs on. Absent: the environment's audit model, else the platform default. A model the `red_team_allowed_models` rule does not list is reached only while it is served in the cluster.
        :param ref: A branch, tag or commit other than the tracked ref; needs the `red_team_branch_runs` rule. Absent: the tracked ref."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    StartRedTeamRunRequest(
                        budget=budget,
                        diff_base=diff_base,
                        egress=egress,
                        model=model,
                        profile=profile,
                        ref=ref,
                        repository_id=repository_id,
                        scope_paths=scope_paths,
                    ),
                    StartRedTeamRunRequest,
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
        return decode_response(response, RedTeamRunResponse)

    def retrieve(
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
    ) -> RedTeamRunResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}",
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
        return decode_response(response, RedTeamRunResponse)

    def cancel(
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
    ) -> RedTeamRunResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/cancel",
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
        return decode_response(response, RedTeamRunResponse)

    def retrieve_document(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        run_id: UUID,
        kind: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RedTeamDocumentResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/documents/{kind}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "run_id": encode_path_param("run_id", run_id, "simple", False),
                    "kind": kind,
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
        return decode_response(response, RedTeamDocumentResponse)

    def export_findings(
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
    ) -> RedTeamFindingsExport:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/findings",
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
        return decode_response(response, RedTeamFindingsExport)

    def export_sarif(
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
    ) -> t.Any:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/export/sarif",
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
        return decode_response(response, t.Any)

    def list_validation_errors(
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
    ) -> RedTeamValidationErrorsResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/red-team/runs/{run_id}/validation-errors",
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
        return decode_response(response, RedTeamValidationErrorsResponse)


class RedTeamRunsWithRawResponse:
    """The methods of :class:`RedTeamRuns`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RedTeamRuns) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.cancel = to_raw_response_wrapper(resource.cancel)
        self.retrieve_document = to_raw_response_wrapper(resource.retrieve_document)
        self.export_findings = to_raw_response_wrapper(resource.export_findings)
        self.export_sarif = to_raw_response_wrapper(resource.export_sarif)
        self.list_validation_errors = to_raw_response_wrapper(
            resource.list_validation_errors
        )

    @property
    def coverage(self) -> RedTeamRunsCoverageWithRawResponse:
        """The coverage API."""
        return RedTeamRunsCoverageWithRawResponse(self._resource.coverage)

    @property
    def findings(self) -> RedTeamRunsFindingsWithRawResponse:
        """The findings API."""
        return RedTeamRunsFindingsWithRawResponse(self._resource.findings)
