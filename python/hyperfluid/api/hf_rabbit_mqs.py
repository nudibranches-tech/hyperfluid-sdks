# this file is @generated
"""Hf rabbit mqs API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateHfRabbitMqCrdRequestBody,
    HfRabbitMqCrdSpecResponse,
    HfRabbitMqResponse,
    PatchHfRabbitMqCrdRequestBody,
    RabbitMqPlugin,
    RabbitMqPluginLiteral,
    ResourceRequirementsSpec,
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

if t.TYPE_CHECKING:
    from ..models import (
        ResourceRequirementsSpecParam,
        WorkloadEgressParam,
    )


class AsyncHfRabbitMqs(ApiBaseAsync):
    """Hf rabbit mqs API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncHfRabbitMqsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncHfRabbitMqsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        slug: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[HfRabbitMqResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs",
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
                        "slug": slug,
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
        return decode_response(response, list[HfRabbitMqResponse])

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        image: str | None | Unset = UNSET,
        plugins: t.Sequence[RabbitMqPlugin | RabbitMqPluginLiteral]
        | None
        | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        resources: ResourceRequirementsSpec
        | ResourceRequirementsSpecParam
        | None
        | Unset = UNSET,
        storage: str | None | Unset = UNSET,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfRabbitMqResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd`.

        :param description: Optional description.
        :param image: RabbitMQ container image. Omit to use the platform's image, and to follow it when it changes.
        :param name: Must be a valid RFC 1035 label: lowercase, starts with a letter, ends with a letter or digit, only letters/digits/hyphens in between.
        :param plugins: Optional plugins to enable, from the fixed allowlist.
        :param replicas: Number of broker nodes: 1, 3 or 5. Omit to use the platform default, and to follow it when it changes.
        :param storage: Volume size per node, a whole Kubernetes quantity such as "20Gi". Omit to track the platform default.
        :param tags: User-defined tags."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateHfRabbitMqCrdRequestBody(
                        description=description,
                        egress=egress,
                        image=image,
                        name=name,
                        plugins=plugins,
                        replicas=replicas,
                        resources=resources,
                        storage=storage,
                        tags=tags,
                    ),
                    CreateHfRabbitMqCrdRequestBody,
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
        return decode_response(response, HfRabbitMqResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        rabbitmq_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfRabbitMqResponse:
        """`GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rabbitmq_id": encode_path_param(
                        "rabbitmq_id", rabbitmq_id, "simple", False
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
        return decode_response(response, HfRabbitMqResponse)

    async def retrieve_crd(
        self,
        organization_id: UUID,
        rabbitmq_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfRabbitMqCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rabbitmq_id": encode_path_param(
                        "rabbitmq_id", rabbitmq_id, "simple", False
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
        return decode_response(response, HfRabbitMqCrdSpecResponse)

    async def delete_crd(
        self,
        organization_id: UUID,
        rabbitmq_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rabbitmq_id": encode_path_param(
                        "rabbitmq_id", rabbitmq_id, "simple", False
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
        rabbitmq_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        image: str | None | Unset = UNSET,
        plugins: t.Sequence[RabbitMqPlugin | RabbitMqPluginLiteral]
        | None
        | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        resources: ResourceRequirementsSpec
        | ResourceRequirementsSpecParam
        | None
        | Unset = UNSET,
        storage: str | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd`.

        :param description: Optional description.
        :param image: RabbitMQ container image.
        :param plugins: Plugins to enable, from the fixed allowlist. Replaces the current list.
        :param replicas: Number of broker nodes: 1, 3 or 5. Can only grow: a RabbitMQ cluster cannot be scaled down, and a lower value is rejected with a 400.
        :param storage: Volume size per node (e.g. "20Gi"). Can only grow: a smaller value is rejected with a 400.
        :param tags: User-defined tags."""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rabbitmq_id": encode_path_param(
                        "rabbitmq_id", rabbitmq_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchHfRabbitMqCrdRequestBody(
                        description=description,
                        egress=egress,
                        image=image,
                        plugins=plugins,
                        replicas=replicas,
                        resources=resources,
                        storage=storage,
                        tags=tags,
                    ),
                    PatchHfRabbitMqCrdRequestBody,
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

    async def rotate_credentials(
        self,
        organization_id: UUID,
        rabbitmq_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Rotate the broker's admin password.

        The request is asynchronous: the platform changes the password on the
        running broker, then updates the connection secrets in place. The broker
        stays available; clients holding the old password must reconnect with the
        new one."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/rotate-credentials",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rabbitmq_id": encode_path_param(
                        "rabbitmq_id", rabbitmq_id, "simple", False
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


class AsyncHfRabbitMqsWithRawResponse:
    """The methods of :class:`AsyncHfRabbitMqs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncHfRabbitMqs) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = async_to_raw_response_wrapper(resource.update_crd)
        self.rotate_credentials = async_to_raw_response_wrapper(
            resource.rotate_credentials
        )


class HfRabbitMqs(ApiBaseSync):
    """Hf rabbit mqs API."""

    @property
    def with_raw_response(self) -> HfRabbitMqsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return HfRabbitMqsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        slug: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[HfRabbitMqResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs",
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
                        "slug": slug,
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
        return decode_response(response, list[HfRabbitMqResponse])

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        image: str | None | Unset = UNSET,
        plugins: t.Sequence[RabbitMqPlugin | RabbitMqPluginLiteral]
        | None
        | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        resources: ResourceRequirementsSpec
        | ResourceRequirementsSpecParam
        | None
        | Unset = UNSET,
        storage: str | None | Unset = UNSET,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfRabbitMqResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd`.

        :param description: Optional description.
        :param image: RabbitMQ container image. Omit to use the platform's image, and to follow it when it changes.
        :param name: Must be a valid RFC 1035 label: lowercase, starts with a letter, ends with a letter or digit, only letters/digits/hyphens in between.
        :param plugins: Optional plugins to enable, from the fixed allowlist.
        :param replicas: Number of broker nodes: 1, 3 or 5. Omit to use the platform default, and to follow it when it changes.
        :param storage: Volume size per node, a whole Kubernetes quantity such as "20Gi". Omit to track the platform default.
        :param tags: User-defined tags."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-rabbitmqs/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateHfRabbitMqCrdRequestBody(
                        description=description,
                        egress=egress,
                        image=image,
                        name=name,
                        plugins=plugins,
                        replicas=replicas,
                        resources=resources,
                        storage=storage,
                        tags=tags,
                    ),
                    CreateHfRabbitMqCrdRequestBody,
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
        return decode_response(response, HfRabbitMqResponse)

    def retrieve(
        self,
        organization_id: UUID,
        rabbitmq_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfRabbitMqResponse:
        """`GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rabbitmq_id": encode_path_param(
                        "rabbitmq_id", rabbitmq_id, "simple", False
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
        return decode_response(response, HfRabbitMqResponse)

    def retrieve_crd(
        self,
        organization_id: UUID,
        rabbitmq_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfRabbitMqCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rabbitmq_id": encode_path_param(
                        "rabbitmq_id", rabbitmq_id, "simple", False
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
        return decode_response(response, HfRabbitMqCrdSpecResponse)

    def delete_crd(
        self,
        organization_id: UUID,
        rabbitmq_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rabbitmq_id": encode_path_param(
                        "rabbitmq_id", rabbitmq_id, "simple", False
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
        rabbitmq_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        image: str | None | Unset = UNSET,
        plugins: t.Sequence[RabbitMqPlugin | RabbitMqPluginLiteral]
        | None
        | Unset = UNSET,
        replicas: int | None | Unset = UNSET,
        resources: ResourceRequirementsSpec
        | ResourceRequirementsSpecParam
        | None
        | Unset = UNSET,
        storage: str | None | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd`.

        :param description: Optional description.
        :param image: RabbitMQ container image.
        :param plugins: Plugins to enable, from the fixed allowlist. Replaces the current list.
        :param replicas: Number of broker nodes: 1, 3 or 5. Can only grow: a RabbitMQ cluster cannot be scaled down, and a lower value is rejected with a 400.
        :param storage: Volume size per node (e.g. "20Gi"). Can only grow: a smaller value is rejected with a 400.
        :param tags: User-defined tags."""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rabbitmq_id": encode_path_param(
                        "rabbitmq_id", rabbitmq_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchHfRabbitMqCrdRequestBody(
                        description=description,
                        egress=egress,
                        image=image,
                        plugins=plugins,
                        replicas=replicas,
                        resources=resources,
                        storage=storage,
                        tags=tags,
                    ),
                    PatchHfRabbitMqCrdRequestBody,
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

    def rotate_credentials(
        self,
        organization_id: UUID,
        rabbitmq_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Rotate the broker's admin password.

        The request is asynchronous: the platform changes the password on the
        running broker, then updates the connection secrets in place. The broker
        stays available; clients holding the old password must reconnect with the
        new one."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/hf-rabbitmqs/{rabbitmq_id}/rotate-credentials",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "rabbitmq_id": encode_path_param(
                        "rabbitmq_id", rabbitmq_id, "simple", False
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


class HfRabbitMqsWithRawResponse:
    """The methods of :class:`HfRabbitMqs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: HfRabbitMqs) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = to_raw_response_wrapper(resource.update_crd)
        self.rotate_credentials = to_raw_response_wrapper(resource.rotate_credentials)
