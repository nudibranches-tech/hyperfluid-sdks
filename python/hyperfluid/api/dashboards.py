# this file is @generated
"""Dashboards API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CopilotGenerateRequest,
    CopilotGenerateResponse,
    CopilotRepairContext,
    CopilotTurn,
    CreateDashboardRequest,
    Dashboard,
    DashboardStatus,
    DashboardStatusLiteral,
    DashboardSummary,
    DashboardVariable,
    DashboardVersionSummary,
    DashboardWidget,
    DuplicateDashboardRequest,
    TransferDashboardRequest,
    UpdateDashboardRequest,
    WidgetHealth,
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


class AsyncDashboards(ApiBaseAsync):
    """Dashboards API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDashboardsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDashboardsWithRawResponse(self)

    async def list(
        self,
        harbor_id: UUID,
        *,
        container_app_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[DashboardSummary]:
        """`GET /api/v1/harbors/{harbor_id}/dashboards`.

        :param container_app_id: Only dashboards attached to this Container App (issue #4727)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/dashboards",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "container_app_id": container_app_id,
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
        return decode_response(response, list[DashboardSummary])

    async def create(
        self,
        harbor_id: UUID,
        *,
        name: str,
        container_app_id: UUID | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        refresh_interval_seconds: int | None | Unset = UNSET,
        variables: builtins.list[DashboardVariable] | None = None,
        widgets: builtins.list[DashboardWidget] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`POST /api/v1/harbors/{harbor_id}/dashboards`.

        :param container_app_id: Attach the dashboard to a Container App of the same organization and Harbor (issue #4727)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateDashboardRequest(
                        container_app_id=container_app_id,
                        description=description,
                        name=name,
                        refresh_interval_seconds=refresh_interval_seconds,
                        variables=variables,
                        widgets=widgets,
                    ),
                    CreateDashboardRequest,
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
        return decode_response(response, Dashboard)

    async def copilot(
        self,
        harbor_id: UUID,
        *,
        data_dock_id: UUID,
        current_widget: DashboardWidget | None | Unset = UNSET,
        existing_widget_titles: builtins.list[str] | None = None,
        history: builtins.list[CopilotTurn] | None = None,
        model: str | None | Unset = UNSET,
        prompt: str | None = None,
        repair: CopilotRepairContext | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CopilotGenerateResponse:
        """NL → widget spec. The schema grounding is fetched with the *author's* JWT
        (same trust boundary as the SQL editor); proposals are validated
        SELECT-only before they ever reach the client.

        :param data_dock_id: Data Dock whose schema grounds the generation.
        :param existing_widget_titles: Titles of widgets already on the dashboard, so the copilot avoids duplicates and builds complementary ones (issue #2955).
        :param history: Prior conversation turns for context (issue #2955). Bounded server-side.
        :param model: Model override; defaults to the platform's generation model.
        :param prompt: The user's natural-language ask ("bed occupancy by service, monthly"). May be empty when `repair` drives the request."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards/copilot",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CopilotGenerateRequest(
                        current_widget=current_widget,
                        data_dock_id=data_dock_id,
                        existing_widget_titles=existing_widget_titles,
                        history=history,
                        model=model,
                        prompt=prompt,
                        repair=repair,
                    ),
                    CopilotGenerateRequest,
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
        return decode_response(response, CopilotGenerateResponse)

    async def list_trash(
        self,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[DashboardSummary]:
        """`GET /api/v1/harbors/{harbor_id}/dashboards/trash`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/dashboards/trash",
                path_params={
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
        return decode_response(response, list[DashboardSummary])

    async def retrieve(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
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
        return decode_response(response, Dashboard)

    async def update(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        container_app_id: UUID | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        refresh_interval_seconds: int | None | Unset = UNSET,
        status: DashboardStatus | DashboardStatusLiteral | None | Unset = UNSET,
        variables: builtins.list[DashboardVariable] | None | Unset = UNSET,
        widgets: builtins.list[DashboardWidget] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`PUT /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}`.

        :param container_app_id: Attach the dashboard to a Container App (issue #4727). Omit to leave unchanged; like the refresh interval, it cannot be cleared through this request.
        :param refresh_interval_seconds: Set to `Some(None)` semantics via a sentinel is avoided — send the new interval, or omit to leave unchanged (issue #2958).
        :param variables: Full replacement of the variable list when present (issue #2948).
        :param widgets: Full replacement of the widget list when present (the spec is one document; partial widget patches are a client-side concern)."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateDashboardRequest(
                        container_app_id=container_app_id,
                        description=description,
                        name=name,
                        refresh_interval_seconds=refresh_interval_seconds,
                        status=t.cast("DashboardStatus | None | Unset", status),
                        variables=variables,
                        widgets=widgets,
                    ),
                    UpdateDashboardRequest,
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
        return decode_response(response, Dashboard)

    async def delete(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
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

    async def duplicate(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate`.

        :param name: Name for the copy; defaults to "Copy of <name>"."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DuplicateDashboardRequest(
                        name=name,
                    ),
                    DuplicateDashboardRequest,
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
        return decode_response(response, Dashboard)

    async def check_health(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[WidgetHealth]:
        """`POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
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
        return decode_response(response, list[WidgetHealth])

    async def restore(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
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
        return decode_response(response, Dashboard)

    async def transfer(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        new_owner_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer`.

        :param new_owner_id: OIDC user id of the new owner."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TransferDashboardRequest(
                        new_owner_id=new_owner_id,
                    ),
                    TransferDashboardRequest,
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
        return decode_response(response, Dashboard)

    async def list_versions(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[DashboardVersionSummary]:
        """`GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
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
        return decode_response(response, list[DashboardVersionSummary])

    async def restore_version(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        version_no: int,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
                    ),
                    "version_no": encode_path_param(
                        "version_no", version_no, "simple", False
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
        return decode_response(response, Dashboard)


class AsyncDashboardsWithRawResponse:
    """The methods of :class:`AsyncDashboards`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDashboards) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.copilot = async_to_raw_response_wrapper(resource.copilot)
        self.list_trash = async_to_raw_response_wrapper(resource.list_trash)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.update = async_to_raw_response_wrapper(resource.update)
        self.delete = async_to_raw_response_wrapper(resource.delete)
        self.duplicate = async_to_raw_response_wrapper(resource.duplicate)
        self.check_health = async_to_raw_response_wrapper(resource.check_health)
        self.restore = async_to_raw_response_wrapper(resource.restore)
        self.transfer = async_to_raw_response_wrapper(resource.transfer)
        self.list_versions = async_to_raw_response_wrapper(resource.list_versions)
        self.restore_version = async_to_raw_response_wrapper(resource.restore_version)


class Dashboards(ApiBaseSync):
    """Dashboards API."""

    @property
    def with_raw_response(self) -> DashboardsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DashboardsWithRawResponse(self)

    def list(
        self,
        harbor_id: UUID,
        *,
        container_app_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[DashboardSummary]:
        """`GET /api/v1/harbors/{harbor_id}/dashboards`.

        :param container_app_id: Only dashboards attached to this Container App (issue #4727)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/dashboards",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "container_app_id": container_app_id,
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
        return decode_response(response, list[DashboardSummary])

    def create(
        self,
        harbor_id: UUID,
        *,
        name: str,
        container_app_id: UUID | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        refresh_interval_seconds: int | None | Unset = UNSET,
        variables: builtins.list[DashboardVariable] | None = None,
        widgets: builtins.list[DashboardWidget] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`POST /api/v1/harbors/{harbor_id}/dashboards`.

        :param container_app_id: Attach the dashboard to a Container App of the same organization and Harbor (issue #4727)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateDashboardRequest(
                        container_app_id=container_app_id,
                        description=description,
                        name=name,
                        refresh_interval_seconds=refresh_interval_seconds,
                        variables=variables,
                        widgets=widgets,
                    ),
                    CreateDashboardRequest,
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
        return decode_response(response, Dashboard)

    def copilot(
        self,
        harbor_id: UUID,
        *,
        data_dock_id: UUID,
        current_widget: DashboardWidget | None | Unset = UNSET,
        existing_widget_titles: builtins.list[str] | None = None,
        history: builtins.list[CopilotTurn] | None = None,
        model: str | None | Unset = UNSET,
        prompt: str | None = None,
        repair: CopilotRepairContext | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> CopilotGenerateResponse:
        """NL → widget spec. The schema grounding is fetched with the *author's* JWT
        (same trust boundary as the SQL editor); proposals are validated
        SELECT-only before they ever reach the client.

        :param data_dock_id: Data Dock whose schema grounds the generation.
        :param existing_widget_titles: Titles of widgets already on the dashboard, so the copilot avoids duplicates and builds complementary ones (issue #2955).
        :param history: Prior conversation turns for context (issue #2955). Bounded server-side.
        :param model: Model override; defaults to the platform's generation model.
        :param prompt: The user's natural-language ask ("bed occupancy by service, monthly"). May be empty when `repair` drives the request."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards/copilot",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CopilotGenerateRequest(
                        current_widget=current_widget,
                        data_dock_id=data_dock_id,
                        existing_widget_titles=existing_widget_titles,
                        history=history,
                        model=model,
                        prompt=prompt,
                        repair=repair,
                    ),
                    CopilotGenerateRequest,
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
        return decode_response(response, CopilotGenerateResponse)

    def list_trash(
        self,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[DashboardSummary]:
        """`GET /api/v1/harbors/{harbor_id}/dashboards/trash`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/dashboards/trash",
                path_params={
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
        return decode_response(response, list[DashboardSummary])

    def retrieve(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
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
        return decode_response(response, Dashboard)

    def update(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        container_app_id: UUID | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        name: str | None | Unset = UNSET,
        refresh_interval_seconds: int | None | Unset = UNSET,
        status: DashboardStatus | DashboardStatusLiteral | None | Unset = UNSET,
        variables: builtins.list[DashboardVariable] | None | Unset = UNSET,
        widgets: builtins.list[DashboardWidget] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`PUT /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}`.

        :param container_app_id: Attach the dashboard to a Container App (issue #4727). Omit to leave unchanged; like the refresh interval, it cannot be cleared through this request.
        :param refresh_interval_seconds: Set to `Some(None)` semantics via a sentinel is avoided — send the new interval, or omit to leave unchanged (issue #2958).
        :param variables: Full replacement of the variable list when present (issue #2948).
        :param widgets: Full replacement of the widget list when present (the spec is one document; partial widget patches are a client-side concern)."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    UpdateDashboardRequest(
                        container_app_id=container_app_id,
                        description=description,
                        name=name,
                        refresh_interval_seconds=refresh_interval_seconds,
                        status=t.cast("DashboardStatus | None | Unset", status),
                        variables=variables,
                        widgets=widgets,
                    ),
                    UpdateDashboardRequest,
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
        return decode_response(response, Dashboard)

    def delete(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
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

    def duplicate(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        name: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate`.

        :param name: Name for the copy; defaults to "Copy of <name>"."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/duplicate",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DuplicateDashboardRequest(
                        name=name,
                    ),
                    DuplicateDashboardRequest,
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
        return decode_response(response, Dashboard)

    def check_health(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[WidgetHealth]:
        """`POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/health",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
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
        return decode_response(response, list[WidgetHealth])

    def restore(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/restore",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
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
        return decode_response(response, Dashboard)

    def transfer(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        new_owner_id: UUID,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer`.

        :param new_owner_id: OIDC user id of the new owner."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/transfer",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TransferDashboardRequest(
                        new_owner_id=new_owner_id,
                    ),
                    TransferDashboardRequest,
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
        return decode_response(response, Dashboard)

    def list_versions(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[DashboardVersionSummary]:
        """`GET /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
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
        return decode_response(response, list[DashboardVersionSummary])

    def restore_version(
        self,
        harbor_id: UUID,
        dashboard_id: UUID,
        version_no: int,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> Dashboard:
        """`POST /api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/harbors/{harbor_id}/dashboards/{dashboard_id}/versions/{version_no}/restore",
                path_params={
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "dashboard_id": encode_path_param(
                        "dashboard_id", dashboard_id, "simple", False
                    ),
                    "version_no": encode_path_param(
                        "version_no", version_no, "simple", False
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
        return decode_response(response, Dashboard)


class DashboardsWithRawResponse:
    """The methods of :class:`Dashboards`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Dashboards) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.copilot = to_raw_response_wrapper(resource.copilot)
        self.list_trash = to_raw_response_wrapper(resource.list_trash)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.update = to_raw_response_wrapper(resource.update)
        self.delete = to_raw_response_wrapper(resource.delete)
        self.duplicate = to_raw_response_wrapper(resource.duplicate)
        self.check_health = to_raw_response_wrapper(resource.check_health)
        self.restore = to_raw_response_wrapper(resource.restore)
        self.transfer = to_raw_response_wrapper(resource.transfer)
        self.list_versions = to_raw_response_wrapper(resource.list_versions)
        self.restore_version = to_raw_response_wrapper(resource.restore_version)
