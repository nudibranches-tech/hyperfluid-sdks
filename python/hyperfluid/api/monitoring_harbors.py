# this file is @generated
"""Monitoring harbors API."""

from __future__ import annotations

import functools
import typing as t
from datetime import datetime
from uuid import UUID

from .. import models as _models
from ..models import (
    ContainerAppsUsageResponse,
    MetricsRange,
    MetricsRangeLiteral,
    VirtualMachinesUsageResponse,
    VolumesUsageResponse,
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
from .monitoring_harbors_github_runners import (
    AsyncMonitoringHarborsGithubRunners,
    AsyncMonitoringHarborsGithubRunnersWithRawResponse,
    MonitoringHarborsGithubRunners,
    MonitoringHarborsGithubRunnersWithRawResponse,
)


class AsyncMonitoringHarbors(ApiBaseAsync):
    """Monitoring harbors API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncMonitoringHarborsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncMonitoringHarborsWithRawResponse(self)

    @functools.cached_property
    def github_runners(self) -> AsyncMonitoringHarborsGithubRunners:
        """The github runners API."""
        return AsyncMonitoringHarborsGithubRunners(self._cfg, self._httpx_client)

    async def retrieve_container_apps_usage(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContainerAppsUsageResponse:
        """Resource usage of every container app of an environment.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/container-apps/usage",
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
                        "range": range,
                        "from": from_,
                        "to": to,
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
        return decode_response(response, ContainerAppsUsageResponse)

    async def retrieve_virtual_machines_usage(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachinesUsageResponse:
        """CPU and memory of every virtual machine of an environment.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/virtual-machines/usage",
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
                        "range": range,
                        "from": from_,
                        "to": to,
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
        return decode_response(response, VirtualMachinesUsageResponse)

    async def retrieve_volumes_usage(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumesUsageResponse:
        """Current fill of every volume of an environment."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/volumes/usage",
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
        return decode_response(response, VolumesUsageResponse)


class AsyncMonitoringHarborsWithRawResponse:
    """The methods of :class:`AsyncMonitoringHarbors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncMonitoringHarbors) -> None:
        self._resource = resource
        self.retrieve_container_apps_usage = async_to_raw_response_wrapper(
            resource.retrieve_container_apps_usage
        )
        self.retrieve_virtual_machines_usage = async_to_raw_response_wrapper(
            resource.retrieve_virtual_machines_usage
        )
        self.retrieve_volumes_usage = async_to_raw_response_wrapper(
            resource.retrieve_volumes_usage
        )

    @property
    def github_runners(self) -> AsyncMonitoringHarborsGithubRunnersWithRawResponse:
        """The github runners API."""
        return AsyncMonitoringHarborsGithubRunnersWithRawResponse(
            self._resource.github_runners
        )


class MonitoringHarbors(ApiBaseSync):
    """Monitoring harbors API."""

    @property
    def with_raw_response(self) -> MonitoringHarborsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return MonitoringHarborsWithRawResponse(self)

    @functools.cached_property
    def github_runners(self) -> MonitoringHarborsGithubRunners:
        """The github runners API."""
        return MonitoringHarborsGithubRunners(self._cfg, self._httpx_client)

    def retrieve_container_apps_usage(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ContainerAppsUsageResponse:
        """Resource usage of every container app of an environment.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/container-apps/usage",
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
                        "range": range,
                        "from": from_,
                        "to": to,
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
        return decode_response(response, ContainerAppsUsageResponse)

    def retrieve_virtual_machines_usage(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        range: MetricsRange | MetricsRangeLiteral | None = None,
        from_: datetime | None = None,
        to: datetime | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VirtualMachinesUsageResponse:
        """CPU and memory of every virtual machine of an environment.

        :param range: Trailing window ending now (default `1h`). Not combined with `from`/`to`.
        :param from_: Start of an explicit window, RFC 3339. Given with `to`.
        :param to: End of an explicit window, RFC 3339, after `from`. The window is fitted (read up to now, its newest 30 days, at least one step) and echoed."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/virtual-machines/usage",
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
                        "range": range,
                        "from": from_,
                        "to": to,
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
        return decode_response(response, VirtualMachinesUsageResponse)

    def retrieve_volumes_usage(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> VolumesUsageResponse:
        """Current fill of every volume of an environment."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/monitoring/harbors/{harbor_id}/volumes/usage",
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
        return decode_response(response, VolumesUsageResponse)


class MonitoringHarborsWithRawResponse:
    """The methods of :class:`MonitoringHarbors`, returning an :class:`APIResponse`."""

    def __init__(self, resource: MonitoringHarbors) -> None:
        self._resource = resource
        self.retrieve_container_apps_usage = to_raw_response_wrapper(
            resource.retrieve_container_apps_usage
        )
        self.retrieve_virtual_machines_usage = to_raw_response_wrapper(
            resource.retrieve_virtual_machines_usage
        )
        self.retrieve_volumes_usage = to_raw_response_wrapper(
            resource.retrieve_volumes_usage
        )

    @property
    def github_runners(self) -> MonitoringHarborsGithubRunnersWithRawResponse:
        """The github runners API."""
        return MonitoringHarborsGithubRunnersWithRawResponse(
            self._resource.github_runners
        )
