# this file is @generated
"""Workload security workloads API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    WorkloadDetail,
    WorkloadKind,
    WorkloadRow,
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


class AsyncWorkloadSecurityWorkloads(ApiBaseAsync):
    """Workload security workloads API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncWorkloadSecurityWorkloadsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncWorkloadSecurityWorkloadsWithRawResponse(self)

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
    ) -> builtins.list[WorkloadRow]:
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

    async def retrieve(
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


class AsyncWorkloadSecurityWorkloadsWithRawResponse:
    """The methods of :class:`AsyncWorkloadSecurityWorkloads`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncWorkloadSecurityWorkloads) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)


class WorkloadSecurityWorkloads(ApiBaseSync):
    """Workload security workloads API."""

    @property
    def with_raw_response(self) -> WorkloadSecurityWorkloadsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return WorkloadSecurityWorkloadsWithRawResponse(self)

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
    ) -> builtins.list[WorkloadRow]:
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

    def retrieve(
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


class WorkloadSecurityWorkloadsWithRawResponse:
    """The methods of :class:`WorkloadSecurityWorkloads`, returning an :class:`APIResponse`."""

    def __init__(self, resource: WorkloadSecurityWorkloads) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
