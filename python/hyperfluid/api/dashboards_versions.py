# this file is @generated
"""Dashboards versions API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    Dashboard,
    DashboardVersionSummary,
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


class AsyncDashboardsVersions(ApiBaseAsync):
    """Dashboards versions API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDashboardsVersionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDashboardsVersionsWithRawResponse(self)

    async def list(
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

    async def restore(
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


class AsyncDashboardsVersionsWithRawResponse:
    """The methods of :class:`AsyncDashboardsVersions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDashboardsVersions) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.restore = async_to_raw_response_wrapper(resource.restore)


class DashboardsVersions(ApiBaseSync):
    """Dashboards versions API."""

    @property
    def with_raw_response(self) -> DashboardsVersionsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DashboardsVersionsWithRawResponse(self)

    def list(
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

    def restore(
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


class DashboardsVersionsWithRawResponse:
    """The methods of :class:`DashboardsVersions`, returning an :class:`APIResponse`."""

    def __init__(self, resource: DashboardsVersions) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.restore = to_raw_response_wrapper(resource.restore)
