# this file is @generated
"""Hf key value caches API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateHfKeyValueCacheCrdRequestBody,
    HfKeyValueCacheCrdSpecResponse,
    HfKeyValueCacheResponse,
    PatchHfKeyValueCacheCrdRequestBody,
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


class AsyncHfKeyValueCaches(ApiBaseAsync):
    """Hf key value caches API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncHfKeyValueCachesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncHfKeyValueCachesWithRawResponse(self)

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
    ) -> builtins.list[HfKeyValueCacheResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches",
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
        return decode_response(response, list[HfKeyValueCacheResponse])

    async def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        image: str | None | Unset = UNSET,
        maxmemory: str | None | Unset = UNSET,
        maxmemory_policy: str | None | Unset = UNSET,
        port_forward: bool | None | Unset = UNSET,
        resources: ResourceRequirementsSpec
        | ResourceRequirementsSpecParam
        | None
        | Unset = UNSET,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfKeyValueCacheResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd`.

        :param description: Optional description.
        :param image: Valkey container image. Omit to use the platform's image, and to follow it when it changes.
        :param maxmemory: Valkey maxmemory setting (e.g. "256mb").
        :param maxmemory_policy: Valkey eviction policy.
        :param name: Must be a valid RFC 1035 label: lowercase, starts with a letter, ends with a letter or digit, only letters/digits/hyphens in between.
        :param port_forward: Port forwarding: `true` lets principals holding `hf_key_value_cache:port_forward` on this cache open tunnels to its port with `hfctl port-forward cache/<name> 6379`. Omit, or `false`, to keep it off (it is never defaulted). `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform administrator keeps the `key_value_caches_port_forward` rule off.
        :param tags: User-defined tags."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateHfKeyValueCacheCrdRequestBody(
                        description=description,
                        egress=egress,
                        image=image,
                        maxmemory=maxmemory,
                        maxmemory_policy=maxmemory_policy,
                        name=name,
                        port_forward=port_forward,
                        resources=resources,
                        tags=tags,
                    ),
                    CreateHfKeyValueCacheCrdRequestBody,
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
        return decode_response(response, HfKeyValueCacheResponse)

    async def retrieve(
        self,
        organization_id: UUID,
        cache_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfKeyValueCacheResponse:
        """`GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cache_id": encode_path_param(
                        "cache_id", cache_id, "simple", False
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
        return decode_response(response, HfKeyValueCacheResponse)

    async def retrieve_crd(
        self,
        organization_id: UUID,
        cache_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfKeyValueCacheCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cache_id": encode_path_param(
                        "cache_id", cache_id, "simple", False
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
        return decode_response(response, HfKeyValueCacheCrdSpecResponse)

    async def delete_crd(
        self,
        organization_id: UUID,
        cache_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cache_id": encode_path_param(
                        "cache_id", cache_id, "simple", False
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
        cache_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        image: str | None | Unset = UNSET,
        maxmemory: str | None | Unset = UNSET,
        maxmemory_policy: str | None | Unset = UNSET,
        port_forward: bool | None | Unset = UNSET,
        resources: ResourceRequirementsSpec
        | ResourceRequirementsSpecParam
        | None
        | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd`.

        :param description: Optional description.
        :param image: Valkey container image.
        :param maxmemory: Valkey maxmemory setting.
        :param maxmemory_policy: Valkey eviction policy.
        :param port_forward: Port forwarding. `v` sets `spec.portForward` to `v` (`false` is written, not dropped); absent leaves it as it is. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform administrator keeps the `key_value_caches_port_forward` rule off.
        :param tags: User-defined tags."""
        await self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cache_id": encode_path_param(
                        "cache_id", cache_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchHfKeyValueCacheCrdRequestBody(
                        description=description,
                        egress=egress,
                        image=image,
                        maxmemory=maxmemory,
                        maxmemory_policy=maxmemory_policy,
                        port_forward=port_forward,
                        resources=resources,
                        tags=tags,
                    ),
                    PatchHfKeyValueCacheCrdRequestBody,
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


class AsyncHfKeyValueCachesWithRawResponse:
    """The methods of :class:`AsyncHfKeyValueCaches`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncHfKeyValueCaches) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_crd = async_to_raw_response_wrapper(resource.create_crd)
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = async_to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = async_to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = async_to_raw_response_wrapper(resource.update_crd)


class HfKeyValueCaches(ApiBaseSync):
    """Hf key value caches API."""

    @property
    def with_raw_response(self) -> HfKeyValueCachesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return HfKeyValueCachesWithRawResponse(self)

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
    ) -> builtins.list[HfKeyValueCacheResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches`.

        :param slug: Keep only the resource with this exact slug (case-sensitive). Absent: no slug filter."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches",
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
        return decode_response(response, list[HfKeyValueCacheResponse])

    def create_crd(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        name: str,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        image: str | None | Unset = UNSET,
        maxmemory: str | None | Unset = UNSET,
        maxmemory_policy: str | None | Unset = UNSET,
        port_forward: bool | None | Unset = UNSET,
        resources: ResourceRequirementsSpec
        | ResourceRequirementsSpecParam
        | None
        | Unset = UNSET,
        tags: builtins.list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfKeyValueCacheResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd`.

        :param description: Optional description.
        :param image: Valkey container image. Omit to use the platform's image, and to follow it when it changes.
        :param maxmemory: Valkey maxmemory setting (e.g. "256mb").
        :param maxmemory_policy: Valkey eviction policy.
        :param name: Must be a valid RFC 1035 label: lowercase, starts with a letter, ends with a letter or digit, only letters/digits/hyphens in between.
        :param port_forward: Port forwarding: `true` lets principals holding `hf_key_value_cache:port_forward` on this cache open tunnels to its port with `hfctl port-forward cache/<name> 6379`. Omit, or `false`, to keep it off (it is never defaulted). `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform administrator keeps the `key_value_caches_port_forward` rule off.
        :param tags: User-defined tags."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/hf-key-value-caches/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateHfKeyValueCacheCrdRequestBody(
                        description=description,
                        egress=egress,
                        image=image,
                        maxmemory=maxmemory,
                        maxmemory_policy=maxmemory_policy,
                        name=name,
                        port_forward=port_forward,
                        resources=resources,
                        tags=tags,
                    ),
                    CreateHfKeyValueCacheCrdRequestBody,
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
        return decode_response(response, HfKeyValueCacheResponse)

    def retrieve(
        self,
        organization_id: UUID,
        cache_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfKeyValueCacheResponse:
        """`GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cache_id": encode_path_param(
                        "cache_id", cache_id, "simple", False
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
        return decode_response(response, HfKeyValueCacheResponse)

    def retrieve_crd(
        self,
        organization_id: UUID,
        cache_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HfKeyValueCacheCrdSpecResponse:
        """`GET /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cache_id": encode_path_param(
                        "cache_id", cache_id, "simple", False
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
        return decode_response(response, HfKeyValueCacheCrdSpecResponse)

    def delete_crd(
        self,
        organization_id: UUID,
        cache_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cache_id": encode_path_param(
                        "cache_id", cache_id, "simple", False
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
        cache_id: UUID,
        *,
        description: str | None | Unset = UNSET,
        egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET,
        image: str | None | Unset = UNSET,
        maxmemory: str | None | Unset = UNSET,
        maxmemory_policy: str | None | Unset = UNSET,
        port_forward: bool | None | Unset = UNSET,
        resources: ResourceRequirementsSpec
        | ResourceRequirementsSpecParam
        | None
        | Unset = UNSET,
        tags: builtins.list[str] | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`PATCH /api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd`.

        :param description: Optional description.
        :param image: Valkey container image.
        :param maxmemory: Valkey maxmemory setting.
        :param maxmemory_policy: Valkey eviction policy.
        :param port_forward: Port forwarding. `v` sets `spec.portForward` to `v` (`false` is written, not dropped); absent leaves it as it is. `true` is refused with 403 `PORT_FORWARD_DISABLED` while the platform administrator keeps the `key_value_caches_port_forward` rule off.
        :param tags: User-defined tags."""
        self._request(
            ApiRequest(
                method="patch",
                path="/api/v1/organizations/{organization_id}/hf-key-value-caches/{cache_id}/crd",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "cache_id": encode_path_param(
                        "cache_id", cache_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    PatchHfKeyValueCacheCrdRequestBody(
                        description=description,
                        egress=egress,
                        image=image,
                        maxmemory=maxmemory,
                        maxmemory_policy=maxmemory_policy,
                        port_forward=port_forward,
                        resources=resources,
                        tags=tags,
                    ),
                    PatchHfKeyValueCacheCrdRequestBody,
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


class HfKeyValueCachesWithRawResponse:
    """The methods of :class:`HfKeyValueCaches`, returning an :class:`APIResponse`."""

    def __init__(self, resource: HfKeyValueCaches) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create_crd = to_raw_response_wrapper(resource.create_crd)
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.retrieve_crd = to_raw_response_wrapper(resource.retrieve_crd)
        self.delete_crd = to_raw_response_wrapper(resource.delete_crd)
        self.update_crd = to_raw_response_wrapper(resource.update_crd)
