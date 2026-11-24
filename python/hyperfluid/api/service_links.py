# this file is @generated
"""Service links API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateServiceLinkRequestBody,
    EnvironmentMapResponse,
    ServiceLinkPort,
    ServiceLinkResponse,
    ServiceRef,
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
    from ..models import (
        ServiceLinkPortParam,
        ServiceRefParam,
    )


class AsyncServiceLinks(ApiBaseAsync):
    """Service links API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncServiceLinksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncServiceLinksWithRawResponse(self)

    async def retrieve_organization_harbor_environment_map(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentMapResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/environment-map`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/environment-map",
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
        return decode_response(response, EnvironmentMapResponse)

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
    ) -> builtins.list[ServiceLinkResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links",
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
        return decode_response(response, list[ServiceLinkResponse])

    async def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        consumer: ServiceRef | ServiceRefParam,
        target: ServiceRef | ServiceRefParam,
        target_port_names: builtins.list[str] | None = None,
        target_ports: t.Sequence[ServiceLinkPort | ServiceLinkPortParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceLinkResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links`.

        :param target_port_names: The ports of a virtual machine target this link opens, by the names the VM declares them under. A virtual machine target needs this or a non-empty `target_ports`: a link opens the explicit list it was created with, never every declared port and never one declared later.
        :param target_ports: Specific target ports to open. Empty ⇒ the operator resolves the default (a ContainerApp's primary port, or a fixed-port kind's known port)."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateServiceLinkRequestBody(
                        consumer=consumer,
                        target=target,
                        target_port_names=target_port_names,
                        target_ports=target_ports,
                    ),
                    CreateServiceLinkRequestBody,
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
        return decode_response(response, ServiceLinkResponse)

    async def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links/{name}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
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


class AsyncServiceLinksWithRawResponse:
    """The methods of :class:`AsyncServiceLinks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncServiceLinks) -> None:
        self.retrieve_organization_harbor_environment_map = (
            async_to_raw_response_wrapper(
                resource.retrieve_organization_harbor_environment_map
            )
        )
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create = async_to_raw_response_wrapper(resource.create)
        self.delete = async_to_raw_response_wrapper(resource.delete)


class ServiceLinks(ApiBaseSync):
    """Service links API."""

    @property
    def with_raw_response(self) -> ServiceLinksWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ServiceLinksWithRawResponse(self)

    def retrieve_organization_harbor_environment_map(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EnvironmentMapResponse:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/environment-map`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/environment-map",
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
        return decode_response(response, EnvironmentMapResponse)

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
    ) -> builtins.list[ServiceLinkResponse]:
        """`GET /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links",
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
        return decode_response(response, list[ServiceLinkResponse])

    def create(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        consumer: ServiceRef | ServiceRefParam,
        target: ServiceRef | ServiceRefParam,
        target_port_names: builtins.list[str] | None = None,
        target_ports: t.Sequence[ServiceLinkPort | ServiceLinkPortParam] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ServiceLinkResponse:
        """`POST /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links`.

        :param target_port_names: The ports of a virtual machine target this link opens, by the names the VM declares them under. A virtual machine target needs this or a non-empty `target_ports`: a link opens the explicit list it was created with, never every declared port and never one declared later.
        :param target_ports: Specific target ports to open. Empty ⇒ the operator resolves the default (a ContainerApp's primary port, or a fixed-port kind's known port)."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateServiceLinkRequestBody(
                        consumer=consumer,
                        target=target,
                        target_port_names=target_port_names,
                        target_ports=target_ports,
                    ),
                    CreateServiceLinkRequestBody,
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
        return decode_response(response, ServiceLinkResponse)

    def delete(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        name: str,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links/{name}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/service-links/{name}",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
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


class ServiceLinksWithRawResponse:
    """The methods of :class:`ServiceLinks`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ServiceLinks) -> None:
        self.retrieve_organization_harbor_environment_map = to_raw_response_wrapper(
            resource.retrieve_organization_harbor_environment_map
        )
        self.list = to_raw_response_wrapper(resource.list)
        self.create = to_raw_response_wrapper(resource.create)
        self.delete = to_raw_response_wrapper(resource.delete)
