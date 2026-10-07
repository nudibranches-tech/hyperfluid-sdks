# this file is @generated
"""Dagsters API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateDagsterCrdRequestBody,
    DagsterCrdSpecResponse,
    DagsterResponse,
    NodeTier,
    NodeTierLiteral,
    PatchDagsterCrdRequestBody,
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


class AsyncDagsters(ApiBaseAsync):
    """Dagsters API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncDagstersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncDagstersWithRawResponse(self)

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
    ) -> DagsterResponse:
        """`GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/dagsters/{instance_id}",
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
        return decode_response(response, DagsterResponse)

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
    ) -> DagsterCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd",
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
        return decode_response(response, DagsterCrdSpecResponse)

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
        """`DELETE /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd",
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
        code_location_image: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        node_tier: NodeTier | NodeTierLiteral | None | Unset = UNSET,
        sleep_mode: bool | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        webserver_replicas: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`.

        :param code_location_image: Image of the user-code (code location) gRPC server.
        :param description: Optional description (DB-only, not stored in the CRD).
        :param sleep_mode: Sleep mode: scale webserver + daemon to 0.
        :param tags: User-defined tags (DB-only, not stored in the CRD).
        :param webserver_replicas: Number of Dagster webserver replicas (0-10)."""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchDagsterCrdRequestBody(
                        code_location_image=code_location_image,
                        description=description,
                        node_tier=t.cast("NodeTier | None | Unset", node_tier),
                        sleep_mode=sleep_mode,
                        tags=tags,
                        webserver_replicas=webserver_replicas,
                    ),
                    PatchDagsterCrdRequestBody,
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
    ) -> builtins.list[DagsterResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters",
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
        return decode_response(response, list[DagsterResponse])

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        code_location_image: str | None | Unset = UNSET,
        compute_log_bucket: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        node_tier: NodeTier | NodeTierLiteral | None = None,
        postgres_ref: str | None | Unset = UNSET,
        sleep_mode: bool | None = None,
        tags: builtins.list[str] | None = None,
        webserver_replicas: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DagsterResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters/crd`.

        :param code_location_image: Image of the user-code (code location) gRPC server. When omitted, the operator-default image is used.
        :param compute_log_bucket: Name of an existing object-storage bucket for Dagster compute logs.
        :param description: Optional description (DB-only, not stored in the CRD).
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param postgres_ref: Name of an existing `ManagedPostgreSQL` (in the Harbor namespace) to host Dagster's run/event/schedule storage. When omitted, the operator provisions a dedicated `ManagedPostgreSQL`.
        :param sleep_mode: Sleep mode: scale webserver + daemon to 0 (schedules stop firing).
        :param tags: User-defined tags (DB-only, not stored in the CRD).
        :param webserver_replicas: Number of Dagster webserver replicas (0-10)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateDagsterCrdRequestBody(
                        code_location_image=code_location_image,
                        compute_log_bucket=compute_log_bucket,
                        description=description,
                        name=name,
                        node_tier=t.cast("NodeTier | None", node_tier),
                        postgres_ref=postgres_ref,
                        sleep_mode=sleep_mode,
                        tags=tags,
                        webserver_replicas=webserver_replicas,
                    ),
                    CreateDagsterCrdRequestBody,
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
        return decode_response(response, DagsterResponse)


class AsyncDagstersWithRawResponse:
    """The methods of :class:`AsyncDagsters`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncDagsters) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = async_to_raw_response_wrapper(resource.update_crd)
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)


class Dagsters(ApiBaseSync):
    """Dagsters API."""

    @property
    def with_raw_response(self) -> DagstersWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return DagstersWithRawResponse(self)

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
    ) -> DagsterResponse:
        """`GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/dagsters/{instance_id}",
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
        return decode_response(response, DagsterResponse)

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
    ) -> DagsterCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd",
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
        return decode_response(response, DagsterCrdSpecResponse)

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
        """`DELETE /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd",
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
        code_location_image: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        node_tier: NodeTier | NodeTierLiteral | None | Unset = UNSET,
        sleep_mode: bool | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        webserver_replicas: int | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd`.

        :param code_location_image: Image of the user-code (code location) gRPC server.
        :param description: Optional description (DB-only, not stored in the CRD).
        :param sleep_mode: Sleep mode: scale webserver + daemon to 0.
        :param tags: User-defined tags (DB-only, not stored in the CRD).
        :param webserver_replicas: Number of Dagster webserver replicas (0-10)."""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/dagsters/{instance_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "instance_id": encode_path_param(
                        "instance_id", instance_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchDagsterCrdRequestBody(
                        code_location_image=code_location_image,
                        description=description,
                        node_tier=t.cast("NodeTier | None | Unset", node_tier),
                        sleep_mode=sleep_mode,
                        tags=tags,
                        webserver_replicas=webserver_replicas,
                    ),
                    PatchDagsterCrdRequestBody,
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
    ) -> builtins.list[DagsterResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters",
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
        return decode_response(response, list[DagsterResponse])

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        code_location_image: str | None | Unset = UNSET,
        compute_log_bucket: str | None | Unset = UNSET,
        description: str | None | Unset = UNSET,
        node_tier: NodeTier | NodeTierLiteral | None = None,
        postgres_ref: str | None | Unset = UNSET,
        sleep_mode: bool | None = None,
        tags: builtins.list[str] | None = None,
        webserver_replicas: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DagsterResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters/crd`.

        :param code_location_image: Image of the user-code (code location) gRPC server. When omitted, the operator-default image is used.
        :param compute_log_bucket: Name of an existing object-storage bucket for Dagster compute logs.
        :param description: Optional description (DB-only, not stored in the CRD).
        :param name: Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
        :param postgres_ref: Name of an existing `ManagedPostgreSQL` (in the Harbor namespace) to host Dagster's run/event/schedule storage. When omitted, the operator provisions a dedicated `ManagedPostgreSQL`.
        :param sleep_mode: Sleep mode: scale webserver + daemon to 0 (schedules stop firing).
        :param tags: User-defined tags (DB-only, not stored in the CRD).
        :param webserver_replicas: Number of Dagster webserver replicas (0-10)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/dagsters/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateDagsterCrdRequestBody(
                        code_location_image=code_location_image,
                        compute_log_bucket=compute_log_bucket,
                        description=description,
                        name=name,
                        node_tier=t.cast("NodeTier | None", node_tier),
                        postgres_ref=postgres_ref,
                        sleep_mode=sleep_mode,
                        tags=tags,
                        webserver_replicas=webserver_replicas,
                    ),
                    CreateDagsterCrdRequestBody,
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
        return decode_response(response, DagsterResponse)


class DagstersWithRawResponse:
    """The methods of :class:`Dagsters`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Dagsters) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = to_raw_response_wrapper(resource.update_crd)
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
