# this file is @generated
"""Workload security API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    ImageScanDetail,
    MapBadge,
    ObservedFlows,
    OrganizationWorkloadView,
    OrgRescanRequestBody,
    OrgWorkloadScanSettingsResponse,
    RescanResponse,
    RestartRow,
    SetOrgSettingsBody,
    WorkloadDetail,
    WorkloadKind,
    WorkloadRow,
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


class AsyncWorkloadSecurity(ApiBaseAsync):
    """Workload security API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncWorkloadSecurityWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncWorkloadSecurityWithRawResponse(self)

    async def list_flows(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObservedFlows:
        """The harbor-aggregate form of the per-workload observed-flow read
        (`reads::declared_network_and_observed`) — same Hubble/VictoriaMetrics
        PromQL shape (`flows::observed_flows_for_namespaces`, reusing
        `flows.rs`), summed across every namespace the harbor's workloads
        currently run in (normally one — ADR-0031), and the same `available:
        false` degradation when Hubble metrics are absent."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/flows",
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
        return decode_response(response, ObservedFlows)

    async def list_map_badges(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[MapBadge]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges",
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
        return decode_response(response, list[MapBadge])

    async def list_restarts(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        window: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[RestartRow]:
        """`restart_count`/`last_termination_*` come from the latest inventory
        snapshot; `restarts_1h`/`restarts_24h` are read from VictoriaMetrics
        (`increase(kube_pod_container_status_restarts_total{...}[window])`),
        namespace values gated through `PromIdent` (the same injection guard
        every other PromQL builder in this crate uses — see `flows.rs`'s module
        doc). `None` for both windows when VictoriaMetrics is unreachable or the
        metric is absent — degrades, never 500s.

        `?window=1h` or `?window=24h` runs only that one PromQL query, leaving the
        other window `None` in every row (one backend round trip instead of two).
        Any other value (including unset) keeps the original both-windows
        behaviour — `window` NEVER reaches the PromQL string itself (that stays a
        hardcoded `"1h"`/`"24h"` literal either way), only selects which of the
        two fixed queries to skip, so this cannot become an injection vector."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/restarts",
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
                        "window": window,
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
        return decode_response(response, list[RestartRow])

    async def list_workloads(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[WorkloadRow]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads",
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
        return decode_response(response, list[WorkloadRow])

    async def retrieve_workload(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        namespace: str,
        kind: WorkloadKind,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkloadDetail:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "namespace": namespace,
                    "kind": encode_path_param("kind", kind, "simple", False),
                    "name": name,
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
        return decode_response(response, WorkloadDetail)

    async def retrieve_image(
        self,
        organization_id: UUID,
        digest: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ImageScanDetail:
        """`GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/images/{digest}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "digest": digest,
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
        return decode_response(response, ImageScanDetail)

    async def retrieve_overview(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationWorkloadView:
        """`GET /api/v1/organizations/{organization_id}/workload-security/overview`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/overview",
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
        return decode_response(response, OrganizationWorkloadView)

    async def rescan(
        self,
        organization_id: UUID,
        body: OrgRescanRequestBody,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RescanResponse:
        """`POST /api/v1/organizations/{organization_id}/workload-security/rescan`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/workload-security/rescan",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(body, OrgRescanRequestBody),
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
        return decode_response(response, RescanResponse)

    async def list_settings(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgWorkloadScanSettingsResponse:
        """`GET /api/v1/organizations/{organization_id}/workload-security/settings`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/settings",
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
        return decode_response(response, OrgWorkloadScanSettingsResponse)

    async def update_settings(
        self,
        organization_id: UUID,
        *,
        scan_interval_hours: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgWorkloadScanSettingsResponse:
        """`PUT /api/v1/organizations/{organization_id}/workload-security/settings`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/workload-security/settings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetOrgSettingsBody(
                        scan_interval_hours=scan_interval_hours,
                    ),
                    SetOrgSettingsBody,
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
        return decode_response(response, OrgWorkloadScanSettingsResponse)


class AsyncWorkloadSecurityWithRawResponse:
    """The methods of :class:`AsyncWorkloadSecurity`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncWorkloadSecurity) -> None:
        self.list_flows = async_to_raw_response_wrapper(resource.list_flows)
        self.list_map_badges = async_to_raw_response_wrapper(resource.list_map_badges)
        self.list_restarts = async_to_raw_response_wrapper(resource.list_restarts)
        self.list_workloads = async_to_raw_response_wrapper(resource.list_workloads)
        self.retrieve_workload = async_to_raw_response_wrapper(
            resource.retrieve_workload
        )
        self.retrieve_image = async_to_raw_response_wrapper(resource.retrieve_image)
        self.retrieve_overview = async_to_raw_response_wrapper(
            resource.retrieve_overview
        )
        self.rescan = async_to_raw_response_wrapper(resource.rescan)
        self.list_settings = async_to_raw_response_wrapper(resource.list_settings)
        self.update_settings = async_to_raw_response_wrapper(resource.update_settings)


class WorkloadSecurity(ApiBaseSync):
    """Workload security API."""

    @property
    def with_raw_response(self) -> WorkloadSecurityWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return WorkloadSecurityWithRawResponse(self)

    def list_flows(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ObservedFlows:
        """The harbor-aggregate form of the per-workload observed-flow read
        (`reads::declared_network_and_observed`) — same Hubble/VictoriaMetrics
        PromQL shape (`flows::observed_flows_for_namespaces`, reusing
        `flows.rs`), summed across every namespace the harbor's workloads
        currently run in (normally one — ADR-0031), and the same `available:
        false` degradation when Hubble metrics are absent."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/flows",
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
        return decode_response(response, ObservedFlows)

    def list_map_badges(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[MapBadge]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/map-badges",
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
        return decode_response(response, list[MapBadge])

    def list_restarts(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        window: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[RestartRow]:
        """`restart_count`/`last_termination_*` come from the latest inventory
        snapshot; `restarts_1h`/`restarts_24h` are read from VictoriaMetrics
        (`increase(kube_pod_container_status_restarts_total{...}[window])`),
        namespace values gated through `PromIdent` (the same injection guard
        every other PromQL builder in this crate uses — see `flows.rs`'s module
        doc). `None` for both windows when VictoriaMetrics is unreachable or the
        metric is absent — degrades, never 500s.

        `?window=1h` or `?window=24h` runs only that one PromQL query, leaving the
        other window `None` in every row (one backend round trip instead of two).
        Any other value (including unset) keeps the original both-windows
        behaviour — `window` NEVER reaches the PromQL string itself (that stays a
        hardcoded `"1h"`/`"24h"` literal either way), only selects which of the
        two fixed queries to skip, so this cannot become an injection vector."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/restarts",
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
                        "window": window,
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
        return decode_response(response, list[RestartRow])

    def list_workloads(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[WorkloadRow]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads",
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
        return decode_response(response, list[WorkloadRow])

    def retrieve_workload(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        namespace: str,
        kind: WorkloadKind,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> WorkloadDetail:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/workload-security/workloads/{namespace}/{kind}/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "namespace": namespace,
                    "kind": encode_path_param("kind", kind, "simple", False),
                    "name": name,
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
        return decode_response(response, WorkloadDetail)

    def retrieve_image(
        self,
        organization_id: UUID,
        digest: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ImageScanDetail:
        """`GET /api/v1/organizations/{organization_id}/workload-security/images/{digest}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/images/{digest}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "digest": digest,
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
        return decode_response(response, ImageScanDetail)

    def retrieve_overview(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationWorkloadView:
        """`GET /api/v1/organizations/{organization_id}/workload-security/overview`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/overview",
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
        return decode_response(response, OrganizationWorkloadView)

    def rescan(
        self,
        organization_id: UUID,
        body: OrgRescanRequestBody,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> RescanResponse:
        """`POST /api/v1/organizations/{organization_id}/workload-security/rescan`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/workload-security/rescan",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(body, OrgRescanRequestBody),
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
        return decode_response(response, RescanResponse)

    def list_settings(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgWorkloadScanSettingsResponse:
        """`GET /api/v1/organizations/{organization_id}/workload-security/settings`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/workload-security/settings",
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
        return decode_response(response, OrgWorkloadScanSettingsResponse)

    def update_settings(
        self,
        organization_id: UUID,
        *,
        scan_interval_hours: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgWorkloadScanSettingsResponse:
        """`PUT /api/v1/organizations/{organization_id}/workload-security/settings`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/workload-security/settings",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetOrgSettingsBody(
                        scan_interval_hours=scan_interval_hours,
                    ),
                    SetOrgSettingsBody,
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
        return decode_response(response, OrgWorkloadScanSettingsResponse)


class WorkloadSecurityWithRawResponse:
    """The methods of :class:`WorkloadSecurity`, returning an :class:`APIResponse`."""

    def __init__(self, resource: WorkloadSecurity) -> None:
        self.list_flows = to_raw_response_wrapper(resource.list_flows)
        self.list_map_badges = to_raw_response_wrapper(resource.list_map_badges)
        self.list_restarts = to_raw_response_wrapper(resource.list_restarts)
        self.list_workloads = to_raw_response_wrapper(resource.list_workloads)
        self.retrieve_workload = to_raw_response_wrapper(resource.retrieve_workload)
        self.retrieve_image = to_raw_response_wrapper(resource.retrieve_image)
        self.retrieve_overview = to_raw_response_wrapper(resource.retrieve_overview)
        self.rescan = to_raw_response_wrapper(resource.rescan)
        self.list_settings = to_raw_response_wrapper(resource.list_settings)
        self.update_settings = to_raw_response_wrapper(resource.update_settings)
