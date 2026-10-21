# this file is @generated
"""Airflows pods API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AirflowPodResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from ._streaming import (
    AsyncEventStream,
    EventStream,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)


class AsyncAirflowsPods(ApiBaseAsync):
    """Airflows pods API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAirflowsPodsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAirflowsPodsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AirflowPodResponse]:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/pods",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, list[AirflowPodResponse])

    async def list_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        pod_name: str,
        *,
        tail_lines: int | None = None,
        previous: bool | None = None,
        container: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncEventStream:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs`.

        :param tail_lines: Number of tail lines to start from (default: 100)
        :param previous: Read logs from the previous (last terminated) container instance so crash-loop output survives a restart (default: false)
        :param container: Container to read. Defaults to the component's own container (`airflow-scheduler` and friends, `base` on a task pod); name one explicitly to read a component pod's `dag-sync` sidecar or an init container."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "pod_name": pod_name,
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                        "previous": previous,
                        "container": container,
                    },
                ),
                stream=True,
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
        return AsyncEventStream(response)


class AsyncAirflowsPodsWithRawResponse:
    """The methods of :class:`AsyncAirflowsPods`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAirflowsPods) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)


class AirflowsPods(ApiBaseSync):
    """Airflows pods API."""

    @property
    def with_raw_response(self) -> AirflowsPodsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AirflowsPodsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AirflowPodResponse]:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/pods",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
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
        return decode_response(response, list[AirflowPodResponse])

    def list_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        pod_name: str,
        *,
        tail_lines: int | None = None,
        previous: bool | None = None,
        container: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EventStream:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs`.

        :param tail_lines: Number of tail lines to start from (default: 100)
        :param previous: Read logs from the previous (last terminated) container instance so crash-loop output survives a restart (default: false)
        :param container: Container to read. Defaults to the component's own container (`airflow-scheduler` and friends, `base` on a task pod); name one explicitly to read a component pod's `dag-sync` sidecar or an init container."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/pods/{pod_name}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                    "pod_name": pod_name,
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
                        "previous": previous,
                        "container": container,
                    },
                ),
                stream=True,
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
        return EventStream(response)


class AirflowsPodsWithRawResponse:
    """The methods of :class:`AirflowsPods`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AirflowsPods) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.list_logs = to_raw_response_wrapper(resource.list_logs)
