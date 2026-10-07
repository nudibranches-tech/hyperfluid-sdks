# this file is @generated
"""Airflows API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AirflowCrdSpecResponse,
    AirflowEgressRequest,
    AirflowNodeTier,
    AirflowNodeTierLiteral,
    AirflowPodResponse,
    AirflowResponse,
    CreateAirflowCrdRequestBody,
    PatchAirflowCrdRequestBody,
)
from ..serialization import UNSET, Unset, to_json_value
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


class AsyncAirflows(ApiBaseAsync):
    """Airflows API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAirflowsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAirflowsWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AirflowResponse:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}",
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
        return decode_response(response, AirflowResponse)

    async def retrieve_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AirflowCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/crd",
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
        return decode_response(response, AirflowCrdSpecResponse)

    async def delete_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/crd",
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

    async def update_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        config: dict[str, str] | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        egress: AirflowEgressRequest | None | Unset = UNSET,
        node_tier: AirflowNodeTier | AirflowNodeTierLiteral | None | Unset = UNSET,
        runtime_image: str | None | Unset = UNSET,
        sleep_mode: bool | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        task_quota_max_pods: int | None | Unset = UNSET,
        triggerer_enabled: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd`.

        :param config: Replace the `airflow.cfg` overrides. Omitted = unchanged; an empty map clears them. Platform-owned keys are refused with a 400 listing them.
        :param description: Optional description (DB-only, not stored in the CRD).
        :param runtime_image: Override the platform Airflow runtime image. Omitted = unchanged; `null` (or an empty string) clears the pin back to the platform default.
        :param sleep_mode: Sleep mode: scale all components to 0.
        :param tags: User-defined tags (DB-only, not stored in the CRD).
        :param task_quota_max_pods: Replace the task namespace's `count/pods` ceiling. Omitted = unchanged; `0` clears it back to the platform default.
        :param triggerer_enabled: Deferrable-operator (triggerer) support."""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchAirflowCrdRequestBody(
                        config=config,
                        description=description,
                        egress=egress,
                        node_tier=t.cast("AirflowNodeTier | None | Unset", node_tier),
                        runtime_image=runtime_image,
                        sleep_mode=sleep_mode,
                        tags=tags,
                        task_quota_max_pods=task_quota_max_pods,
                        triggerer_enabled=triggerer_enabled,
                    ),
                    PatchAirflowCrdRequestBody,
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

    async def list_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        tail_lines: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncEventStream:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs`.

        :param tail_lines: Number of tail lines per container to start from (default: 50)"""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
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

    async def list_pods(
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

    async def list_pod_logs(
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

    async def restart(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/restart`."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/restart",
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
    ) -> builtins.list[AirflowResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows",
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
        return decode_response(response, list[AirflowResponse])

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        config: dict[str, str] | None | Unset = UNSET,
        dag_bucket_ref: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        egress: AirflowEgressRequest | None | Unset = UNSET,
        node_tier: AirflowNodeTier | AirflowNodeTierLiteral | None = None,
        postgres_ref: str | None | Unset = UNSET,
        runtime_image: str | None | Unset = UNSET,
        sleep_mode: bool | None = None,
        tags: builtins.list[str] | None = None,
        task_quota_max_pods: int | None | Unset = UNSET,
        triggerer_enabled: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AirflowResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd`.

        :param config: `airflow.cfg` overrides as `section.key` → value (rendered as `AIRFLOW__SECTION__KEY`). Platform-owned keys — executor, auth, execution API, database, remote logging, secrets backend — are refused with a 400 listing them.
        :param dag_bucket_ref: Name of an existing bucket (in the Harbor namespace) to use for DAG delivery. When omitted, the operator provisions a dedicated HFBucket `{name}-airflow` (ADR-0021 §1).
        :param description: Optional description (DB-only, not stored in the CRD).
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param postgres_ref: Name of an existing `ManagedPostgreSQL` (in the Harbor namespace) to host Airflow's metadata DB. When omitted, the operator provisions a dedicated `ManagedPostgreSQL`.
        :param runtime_image: Override the platform Airflow runtime image. When omitted, the operator-default image is used.
        :param sleep_mode: Sleep mode: scale all components to 0 (schedules stop firing).
        :param tags: User-defined tags (DB-only, not stored in the CRD).
        :param task_quota_max_pods: `count/pods` ceiling for the environment's task namespace. Omitted or `0` leaves the platform default in charge (nothing is persisted).
        :param triggerer_enabled: Deferrable-operator (triggerer) support. Defaults to enabled (ADR-0019 §2)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateAirflowCrdRequestBody(
                        config=config,
                        dag_bucket_ref=dag_bucket_ref,
                        description=description,
                        egress=egress,
                        name=name,
                        node_tier=t.cast("AirflowNodeTier | None", node_tier),
                        postgres_ref=postgres_ref,
                        runtime_image=runtime_image,
                        sleep_mode=sleep_mode,
                        tags=tags,
                        task_quota_max_pods=task_quota_max_pods,
                        triggerer_enabled=triggerer_enabled,
                    ),
                    CreateAirflowCrdRequestBody,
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
        return decode_response(response, AirflowResponse)


class AsyncAirflowsWithRawResponse:
    """The methods of :class:`AsyncAirflows`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAirflows) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = async_to_raw_response_wrapper(resource.update_crd)
        self.list_logs = async_to_raw_response_wrapper(resource.list_logs)
        self.list_pods = async_to_raw_response_wrapper(resource.list_pods)
        self.list_pod_logs = async_to_raw_response_wrapper(resource.list_pod_logs)
        self.restart = async_to_raw_response_wrapper(resource.restart)
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)


class Airflows(ApiBaseSync):
    """Airflows API."""

    @property
    def with_raw_response(self) -> AirflowsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AirflowsWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AirflowResponse:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}",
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
        return decode_response(response, AirflowResponse)

    def retrieve_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AirflowCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/crd",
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
        return decode_response(response, AirflowCrdSpecResponse)

    def delete_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/crd",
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

    def update_crd(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        config: dict[str, str] | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        egress: AirflowEgressRequest | None | Unset = UNSET,
        node_tier: AirflowNodeTier | AirflowNodeTierLiteral | None | Unset = UNSET,
        runtime_image: str | None | Unset = UNSET,
        sleep_mode: bool | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        task_quota_max_pods: int | None | Unset = UNSET,
        triggerer_enabled: bool | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/airflows/{instance_id}/crd`.

        :param config: Replace the `airflow.cfg` overrides. Omitted = unchanged; an empty map clears them. Platform-owned keys are refused with a 400 listing them.
        :param description: Optional description (DB-only, not stored in the CRD).
        :param runtime_image: Override the platform Airflow runtime image. Omitted = unchanged; `null` (or an empty string) clears the pin back to the platform default.
        :param sleep_mode: Sleep mode: scale all components to 0.
        :param tags: User-defined tags (DB-only, not stored in the CRD).
        :param task_quota_max_pods: Replace the task namespace's `count/pods` ceiling. Omitted = unchanged; `0` clears it back to the platform default.
        :param triggerer_enabled: Deferrable-operator (triggerer) support."""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchAirflowCrdRequestBody(
                        config=config,
                        description=description,
                        egress=egress,
                        node_tier=t.cast("AirflowNodeTier | None | Unset", node_tier),
                        runtime_image=runtime_image,
                        sleep_mode=sleep_mode,
                        tags=tags,
                        task_quota_max_pods=task_quota_max_pods,
                        triggerer_enabled=triggerer_enabled,
                    ),
                    PatchAirflowCrdRequestBody,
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

    def list_logs(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        tail_lines: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EventStream:
        """`GET /api/v1/organizations/{organization_id}/airflows/{instance_id}/logs`.

        :param tail_lines: Number of tail lines per container to start from (default: 50)"""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/logs",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "tail_lines": tail_lines,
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

    def list_pods(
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

    def list_pod_logs(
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

    def restart(
        self,
        organization_id: UUID,
        instance_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`POST /api/v1/organizations/{organization_id}/airflows/{instance_id}/restart`."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/airflows/{instance_id}/restart",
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
    ) -> builtins.list[AirflowResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows",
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
        return decode_response(response, list[AirflowResponse])

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        config: dict[str, str] | None | Unset = UNSET,
        dag_bucket_ref: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        egress: AirflowEgressRequest | None | Unset = UNSET,
        node_tier: AirflowNodeTier | AirflowNodeTierLiteral | None = None,
        postgres_ref: str | None | Unset = UNSET,
        runtime_image: str | None | Unset = UNSET,
        sleep_mode: bool | None = None,
        tags: builtins.list[str] | None = None,
        task_quota_max_pods: int | None | Unset = UNSET,
        triggerer_enabled: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AirflowResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd`.

        :param config: `airflow.cfg` overrides as `section.key` → value (rendered as `AIRFLOW__SECTION__KEY`). Platform-owned keys — executor, auth, execution API, database, remote logging, secrets backend — are refused with a 400 listing them.
        :param dag_bucket_ref: Name of an existing bucket (in the Harbor namespace) to use for DAG delivery. When omitted, the operator provisions a dedicated HFBucket `{name}-airflow` (ADR-0021 §1).
        :param description: Optional description (DB-only, not stored in the CRD).
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param postgres_ref: Name of an existing `ManagedPostgreSQL` (in the Harbor namespace) to host Airflow's metadata DB. When omitted, the operator provisions a dedicated `ManagedPostgreSQL`.
        :param runtime_image: Override the platform Airflow runtime image. When omitted, the operator-default image is used.
        :param sleep_mode: Sleep mode: scale all components to 0 (schedules stop firing).
        :param tags: User-defined tags (DB-only, not stored in the CRD).
        :param task_quota_max_pods: `count/pods` ceiling for the environment's task namespace. Omitted or `0` leaves the platform default in charge (nothing is persisted).
        :param triggerer_enabled: Deferrable-operator (triggerer) support. Defaults to enabled (ADR-0019 §2)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/airflows/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateAirflowCrdRequestBody(
                        config=config,
                        dag_bucket_ref=dag_bucket_ref,
                        description=description,
                        egress=egress,
                        name=name,
                        node_tier=t.cast("AirflowNodeTier | None", node_tier),
                        postgres_ref=postgres_ref,
                        runtime_image=runtime_image,
                        sleep_mode=sleep_mode,
                        tags=tags,
                        task_quota_max_pods=task_quota_max_pods,
                        triggerer_enabled=triggerer_enabled,
                    ),
                    CreateAirflowCrdRequestBody,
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
        return decode_response(response, AirflowResponse)


class AirflowsWithRawResponse:
    """The methods of :class:`Airflows`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Airflows) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = to_raw_response_wrapper(resource.update_crd)
        self.list_logs = to_raw_response_wrapper(resource.list_logs)
        self.list_pods = to_raw_response_wrapper(resource.list_pods)
        self.list_pod_logs = to_raw_response_wrapper(resource.list_pod_logs)
        self.restart = to_raw_response_wrapper(resource.restart)
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
