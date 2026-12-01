# this file is @generated
"""Network map API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    NetworkDirection,
    NetworkDirectionLiteral,
    NetworkMapResponse,
    NetworkVerdict,
    NetworkVerdictLiteral,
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
from .network_map_edges import (
    AsyncNetworkMapEdges,
    AsyncNetworkMapEdgesWithRawResponse,
    NetworkMapEdges,
    NetworkMapEdgesWithRawResponse,
)


class AsyncNetworkMap(ApiBaseAsync):
    """Network map API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncNetworkMapWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncNetworkMapWithRawResponse(self)

    @functools.cached_property
    def edges(self) -> AsyncNetworkMapEdges:
        """The edges API."""
        return AsyncNetworkMapEdges(self._cfg, self._httpx_client)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        since_secs: int | None = None,
        direction: NetworkDirection | NetworkDirectionLiteral | None = None,
        verdict: NetworkVerdict | NetworkVerdictLiteral | None = None,
        external_only: bool | None = None,
        resource_kind: str | None = None,
        resource_name: str | None = None,
        include_declared: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NetworkMapResponse:
        """The network map of an environment: what talks to what, in both directions,
        forwarded and dropped, with the external network at the edge of it.

        With `resource_kind` and `resource_name`, only the edges of that resource.
        `collector` says whether the map can be trusted to be complete: an empty map
        with an `unavailable` or `disabled` collector is an unobserved network, not
        a quiet one.

        :param since_secs: Edges seen within this many seconds. Default 30 days; from 60 seconds to the retention (90 days), anything else is a 400.
        :param external_only: Only the edges with an external peer at one end.
        :param resource_kind: Only the edges of this resource (with `resource_name`): its kind, as the nodes name it (`ContainerApp`, `ManagedPostgreSQL`, `HfVirtualMachine`…).
        :param include_declared: Adds the declared links that no observed edge matches, as edges with `observed: false`. Default `false`. Honoured only for a caller who holds `ServiceLinkRead` on the environment, and only without `verdict` or `external_only`, and with `direction` unset or `internal`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map",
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
                        "since_secs": since_secs,
                        "direction": direction,
                        "verdict": verdict,
                        "external_only": external_only,
                        "resource_kind": resource_kind,
                        "resource_name": resource_name,
                        "include_declared": include_declared,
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
        return decode_response(response, NetworkMapResponse)


class AsyncNetworkMapWithRawResponse:
    """The methods of :class:`AsyncNetworkMap`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncNetworkMap) -> None:
        self._resource = resource
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)

    @property
    def edges(self) -> AsyncNetworkMapEdgesWithRawResponse:
        """The edges API."""
        return AsyncNetworkMapEdgesWithRawResponse(self._resource.edges)


class NetworkMap(ApiBaseSync):
    """Network map API."""

    @property
    def with_raw_response(self) -> NetworkMapWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return NetworkMapWithRawResponse(self)

    @functools.cached_property
    def edges(self) -> NetworkMapEdges:
        """The edges API."""
        return NetworkMapEdges(self._cfg, self._httpx_client)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        since_secs: int | None = None,
        direction: NetworkDirection | NetworkDirectionLiteral | None = None,
        verdict: NetworkVerdict | NetworkVerdictLiteral | None = None,
        external_only: bool | None = None,
        resource_kind: str | None = None,
        resource_name: str | None = None,
        include_declared: bool | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> NetworkMapResponse:
        """The network map of an environment: what talks to what, in both directions,
        forwarded and dropped, with the external network at the edge of it.

        With `resource_kind` and `resource_name`, only the edges of that resource.
        `collector` says whether the map can be trusted to be complete: an empty map
        with an `unavailable` or `disabled` collector is an unobserved network, not
        a quiet one.

        :param since_secs: Edges seen within this many seconds. Default 30 days; from 60 seconds to the retention (90 days), anything else is a 400.
        :param external_only: Only the edges with an external peer at one end.
        :param resource_kind: Only the edges of this resource (with `resource_name`): its kind, as the nodes name it (`ContainerApp`, `ManagedPostgreSQL`, `HfVirtualMachine`…).
        :param include_declared: Adds the declared links that no observed edge matches, as edges with `observed: false`. Default `false`. Honoured only for a caller who holds `ServiceLinkRead` on the environment, and only without `verdict` or `external_only`, and with `direction` unset or `internal`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map",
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
                        "since_secs": since_secs,
                        "direction": direction,
                        "verdict": verdict,
                        "external_only": external_only,
                        "resource_kind": resource_kind,
                        "resource_name": resource_name,
                        "include_declared": include_declared,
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
        return decode_response(response, NetworkMapResponse)


class NetworkMapWithRawResponse:
    """The methods of :class:`NetworkMap`, returning an :class:`APIResponse`."""

    def __init__(self, resource: NetworkMap) -> None:
        self._resource = resource
        self.retrieve = to_raw_response_wrapper(resource.retrieve)

    @property
    def edges(self) -> NetworkMapEdgesWithRawResponse:
        """The edges API."""
        return NetworkMapEdgesWithRawResponse(self._resource.edges)
