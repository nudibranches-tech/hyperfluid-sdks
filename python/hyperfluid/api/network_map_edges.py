# this file is @generated
"""Network map edges API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    EdgeActionBody,
    EdgeActionResponse,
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

if t.TYPE_CHECKING:
    pass


class AsyncNetworkMapEdges(ApiBaseAsync):
    """Network map edges API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncNetworkMapEdgesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncNetworkMapEdgesWithRawResponse(self)

    async def cut(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        edge_id: UUID,
        *,
        reason: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EdgeActionResponse:
        """Cut an edge: revoke the access it represents.

        Writes the cut on the Hyperfluid object that declares the access (a
        `ContainerApp`'s public ingress or internet egress, a `ServiceLink`); the
        operator reconciles it. Needs the write permission on that resource."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map/edges/{edge_id}/cut",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "edge_id": encode_path_param("edge_id", edge_id, "simple", False),
                },
                json_body=to_json_value(
                    EdgeActionBody(
                        reason=reason,
                    ),
                    EdgeActionBody,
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
        return decode_response(response, EdgeActionResponse)

    async def restore(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        edge_id: UUID,
        *,
        reason: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EdgeActionResponse:
        """Restore a cut edge: bring the access back.

        A cut a platform administrator made cannot be restored by the organization."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map/edges/{edge_id}/restore",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "edge_id": encode_path_param("edge_id", edge_id, "simple", False),
                },
                json_body=to_json_value(
                    EdgeActionBody(
                        reason=reason,
                    ),
                    EdgeActionBody,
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
        return decode_response(response, EdgeActionResponse)


class AsyncNetworkMapEdgesWithRawResponse:
    """The methods of :class:`AsyncNetworkMapEdges`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncNetworkMapEdges) -> None:
        self.cut = async_to_raw_response_wrapper(resource.cut)
        self.restore = async_to_raw_response_wrapper(resource.restore)


class NetworkMapEdges(ApiBaseSync):
    """Network map edges API."""

    @property
    def with_raw_response(self) -> NetworkMapEdgesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return NetworkMapEdgesWithRawResponse(self)

    def cut(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        edge_id: UUID,
        *,
        reason: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EdgeActionResponse:
        """Cut an edge: revoke the access it represents.

        Writes the cut on the Hyperfluid object that declares the access (a
        `ContainerApp`'s public ingress or internet egress, a `ServiceLink`); the
        operator reconciles it. Needs the write permission on that resource."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map/edges/{edge_id}/cut",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "edge_id": encode_path_param("edge_id", edge_id, "simple", False),
                },
                json_body=to_json_value(
                    EdgeActionBody(
                        reason=reason,
                    ),
                    EdgeActionBody,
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
        return decode_response(response, EdgeActionResponse)

    def restore(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        edge_id: UUID,
        *,
        reason: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EdgeActionResponse:
        """Restore a cut edge: bring the access back.

        A cut a platform administrator made cannot be restored by the organization."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/network-map/edges/{edge_id}/restore",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "edge_id": encode_path_param("edge_id", edge_id, "simple", False),
                },
                json_body=to_json_value(
                    EdgeActionBody(
                        reason=reason,
                    ),
                    EdgeActionBody,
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
        return decode_response(response, EdgeActionResponse)


class NetworkMapEdgesWithRawResponse:
    """The methods of :class:`NetworkMapEdges`, returning an :class:`APIResponse`."""

    def __init__(self, resource: NetworkMapEdges) -> None:
        self.cut = to_raw_response_wrapper(resource.cut)
        self.restore = to_raw_response_wrapper(resource.restore)
