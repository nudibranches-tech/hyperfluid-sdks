# this file is @generated
"""Egress API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AcceptEgressOfferRequest,
    DroppedDestinationDto,
    EgressManagerDto,
    EgressModeResponse,
    EgressProtocolDto,
    EgressProtocolDtoLiteral,
    ExplainEgressResponse,
    HarborEgressEntryDto,
    HarborEgressResponse,
    OrganizationEgressEntryDto,
    OrganizationEgressResponse,
    SetHarborEgressRequest,
    SetOrganizationEgressRequest,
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
from .egress_lists import (
    AsyncEgressLists,
    AsyncEgressListsWithRawResponse,
    EgressLists,
    EgressListsWithRawResponse,
)
from .egress_reviews import (
    AsyncEgressReviews,
    AsyncEgressReviewsWithRawResponse,
    EgressReviews,
    EgressReviewsWithRawResponse,
)

if t.TYPE_CHECKING:
    from ..models import (
        HarborEgressEntryDtoParam,
        OrganizationEgressEntryDtoParam,
    )


class AsyncEgress(ApiBaseAsync):
    """Egress API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncEgressWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncEgressWithRawResponse(self)

    @functools.cached_property
    def lists(self) -> AsyncEgressLists:
        """The lists API."""
        return AsyncEgressLists(self._cfg, self._httpx_client)

    @functools.cached_property
    def reviews(self) -> AsyncEgressReviews:
        """The reviews API."""
        return AsyncEgressReviews(self._cfg, self._httpx_client)

    async def get_organization_egress(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationEgressResponse:
        """The organization's egress list: what it keeps of the platform's, the
        offers it does not hold yet, and what the platform opened for it alone."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/egress",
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
        return decode_response(response, OrganizationEgressResponse)

    async def set_organization_egress(
        self,
        organization_id: UUID,
        *,
        follows_platform: bool,
        entries: t.Sequence[
            OrganizationEgressEntryDto | OrganizationEgressEntryDtoParam
        ]
        | None
        | Unset = UNSET,
        resource_version: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationEgressResponse:
        """Follow the platform, or keep an own list within what the platform opens.

        :param resource_version: The version the organization's list was read at. When given and the list changed since, nothing is written: 409 `concurrent_write`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/egress",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetOrganizationEgressRequest(
                        entries=entries,
                        follows_platform=follows_platform,
                        resource_version=resource_version,
                    ),
                    SetOrganizationEgressRequest,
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
        return decode_response(response, OrganizationEgressResponse)

    async def retrieve_explain(
        self,
        organization_id: UUID,
        *,
        host: str | None = None,
        cidr: str | None = None,
        port: int | None = None,
        protocol: EgressProtocolDto | EgressProtocolDtoLiteral | None = None,
        harbor_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ExplainEgressResponse:
        """Would this destination be allowed? `allowed`, `not_in_environment` (the
        organization holds it, the environment's own list does not),
        `not_allowed_by_organization` (the platform offers it: a reviewer may
        accept it), or `not_offered_by_platform` (it needs the cockpit)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/egress/explain",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "host": host,
                        "cidr": cidr,
                        "port": port,
                        "protocol": protocol,
                        "harbor_id": harbor_id,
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
        return decode_response(response, ExplainEgressResponse)

    async def retrieve_mode(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressModeResponse:
        """The resolved tenant egress mode of the installation (set in the cockpit only)."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/egress/mode",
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
        return decode_response(response, EgressModeResponse)

    async def accept_offer(
        self,
        organization_id: UUID,
        platform_rule: str,
        *,
        comment: str | None | Unset = UNSET,
        expires_at: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationEgressResponse:
        """Enable an offered platform rule for the organization: a reference to it
        is appended to the organization's list.

        :param expires_at: RFC 3339, in the future."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/egress/offers/{platform_rule}/accept",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "platform_rule": platform_rule,
                },
                json_body=to_json_value(
                    AcceptEgressOfferRequest(
                        comment=comment,
                        expires_at=expires_at,
                    ),
                    AcceptEgressOfferRequest,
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
        return decode_response(response, OrganizationEgressResponse)

    async def get_harbor_egress(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborEgressResponse:
        """The environment's egress list and its egress lists."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress",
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
        return decode_response(response, HarborEgressResponse)

    async def set_harbor_egress(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        follows_organization: bool,
        entries: t.Sequence[HarborEgressEntryDto | HarborEgressEntryDtoParam]
        | None
        | Unset = UNSET,
        resource_version: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborEgressResponse:
        """Follow the organization, or keep an own list within the organization's.

        :param resource_version: The version the environment's list was read at. When given and the list changed since, nothing is written: 409 `concurrent_write`."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetHarborEgressRequest(
                        entries=entries,
                        follows_organization=follows_organization,
                        resource_version=resource_version,
                    ),
                    SetHarborEgressRequest,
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
        return decode_response(response, HarborEgressResponse)

    async def list_dropped(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        since_secs: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[DroppedDestinationDto]:
        """The destinations the environment's workloads were refused, from the
        network map. Like the network map, only the flows of resources the caller
        may read are listed; the pods no resource owns only to a caller who may
        read the environment's service links.

        :param since_secs: Default 86400 (one day), at most 30 days."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/dropped",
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
        return decode_response(response, list[DroppedDestinationDto])

    async def list_managers(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[EgressManagerDto]:
        """Who manages the environment's egress lists."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/managers",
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
        return decode_response(response, list[EgressManagerDto])


class AsyncEgressWithRawResponse:
    """The methods of :class:`AsyncEgress`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncEgress) -> None:
        self._resource = resource
        self.get_organization_egress = async_to_raw_response_wrapper(
            resource.get_organization_egress
        )
        self.set_organization_egress = async_to_raw_response_wrapper(
            resource.set_organization_egress
        )
        self.retrieve_explain = async_to_raw_response_wrapper(resource.retrieve_explain)
        self.retrieve_mode = async_to_raw_response_wrapper(resource.retrieve_mode)
        self.accept_offer = async_to_raw_response_wrapper(resource.accept_offer)
        self.get_harbor_egress = async_to_raw_response_wrapper(
            resource.get_harbor_egress
        )
        self.set_harbor_egress = async_to_raw_response_wrapper(
            resource.set_harbor_egress
        )
        self.list_dropped = async_to_raw_response_wrapper(resource.list_dropped)
        self.list_managers = async_to_raw_response_wrapper(resource.list_managers)

    @property
    def lists(self) -> AsyncEgressListsWithRawResponse:
        """The lists API."""
        return AsyncEgressListsWithRawResponse(self._resource.lists)

    @property
    def reviews(self) -> AsyncEgressReviewsWithRawResponse:
        """The reviews API."""
        return AsyncEgressReviewsWithRawResponse(self._resource.reviews)


class Egress(ApiBaseSync):
    """Egress API."""

    @property
    def with_raw_response(self) -> EgressWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return EgressWithRawResponse(self)

    @functools.cached_property
    def lists(self) -> EgressLists:
        """The lists API."""
        return EgressLists(self._cfg, self._httpx_client)

    @functools.cached_property
    def reviews(self) -> EgressReviews:
        """The reviews API."""
        return EgressReviews(self._cfg, self._httpx_client)

    def get_organization_egress(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationEgressResponse:
        """The organization's egress list: what it keeps of the platform's, the
        offers it does not hold yet, and what the platform opened for it alone."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/egress",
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
        return decode_response(response, OrganizationEgressResponse)

    def set_organization_egress(
        self,
        organization_id: UUID,
        *,
        follows_platform: bool,
        entries: t.Sequence[
            OrganizationEgressEntryDto | OrganizationEgressEntryDtoParam
        ]
        | None
        | Unset = UNSET,
        resource_version: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationEgressResponse:
        """Follow the platform, or keep an own list within what the platform opens.

        :param resource_version: The version the organization's list was read at. When given and the list changed since, nothing is written: 409 `concurrent_write`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/egress",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetOrganizationEgressRequest(
                        entries=entries,
                        follows_platform=follows_platform,
                        resource_version=resource_version,
                    ),
                    SetOrganizationEgressRequest,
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
        return decode_response(response, OrganizationEgressResponse)

    def retrieve_explain(
        self,
        organization_id: UUID,
        *,
        host: str | None = None,
        cidr: str | None = None,
        port: int | None = None,
        protocol: EgressProtocolDto | EgressProtocolDtoLiteral | None = None,
        harbor_id: str | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ExplainEgressResponse:
        """Would this destination be allowed? `allowed`, `not_in_environment` (the
        organization holds it, the environment's own list does not),
        `not_allowed_by_organization` (the platform offers it: a reviewer may
        accept it), or `not_offered_by_platform` (it needs the cockpit)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/egress/explain",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "host": host,
                        "cidr": cidr,
                        "port": port,
                        "protocol": protocol,
                        "harbor_id": harbor_id,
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
        return decode_response(response, ExplainEgressResponse)

    def retrieve_mode(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressModeResponse:
        """The resolved tenant egress mode of the installation (set in the cockpit only)."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/egress/mode",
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
        return decode_response(response, EgressModeResponse)

    def accept_offer(
        self,
        organization_id: UUID,
        platform_rule: str,
        *,
        comment: str | None | Unset = UNSET,
        expires_at: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationEgressResponse:
        """Enable an offered platform rule for the organization: a reference to it
        is appended to the organization's list.

        :param expires_at: RFC 3339, in the future."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/egress/offers/{platform_rule}/accept",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "platform_rule": platform_rule,
                },
                json_body=to_json_value(
                    AcceptEgressOfferRequest(
                        comment=comment,
                        expires_at=expires_at,
                    ),
                    AcceptEgressOfferRequest,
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
        return decode_response(response, OrganizationEgressResponse)

    def get_harbor_egress(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborEgressResponse:
        """The environment's egress list and its egress lists."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress",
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
        return decode_response(response, HarborEgressResponse)

    def set_harbor_egress(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        follows_organization: bool,
        entries: t.Sequence[HarborEgressEntryDto | HarborEgressEntryDtoParam]
        | None
        | Unset = UNSET,
        resource_version: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> HarborEgressResponse:
        """Follow the organization, or keep an own list within the organization's.

        :param resource_version: The version the environment's list was read at. When given and the list changed since, nothing is written: 409 `concurrent_write`."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetHarborEgressRequest(
                        entries=entries,
                        follows_organization=follows_organization,
                        resource_version=resource_version,
                    ),
                    SetHarborEgressRequest,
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
        return decode_response(response, HarborEgressResponse)

    def list_dropped(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        since_secs: int | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[DroppedDestinationDto]:
        """The destinations the environment's workloads were refused, from the
        network map. Like the network map, only the flows of resources the caller
        may read are listed; the pods no resource owns only to a caller who may
        read the environment's service links.

        :param since_secs: Default 86400 (one day), at most 30 days."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/dropped",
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
        return decode_response(response, list[DroppedDestinationDto])

    def list_managers(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[EgressManagerDto]:
        """Who manages the environment's egress lists."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/egress/managers",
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
        return decode_response(response, list[EgressManagerDto])


class EgressWithRawResponse:
    """The methods of :class:`Egress`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Egress) -> None:
        self._resource = resource
        self.get_organization_egress = to_raw_response_wrapper(
            resource.get_organization_egress
        )
        self.set_organization_egress = to_raw_response_wrapper(
            resource.set_organization_egress
        )
        self.retrieve_explain = to_raw_response_wrapper(resource.retrieve_explain)
        self.retrieve_mode = to_raw_response_wrapper(resource.retrieve_mode)
        self.accept_offer = to_raw_response_wrapper(resource.accept_offer)
        self.get_harbor_egress = to_raw_response_wrapper(resource.get_harbor_egress)
        self.set_harbor_egress = to_raw_response_wrapper(resource.set_harbor_egress)
        self.list_dropped = to_raw_response_wrapper(resource.list_dropped)
        self.list_managers = to_raw_response_wrapper(resource.list_managers)

    @property
    def lists(self) -> EgressListsWithRawResponse:
        """The lists API."""
        return EgressListsWithRawResponse(self._resource.lists)

    @property
    def reviews(self) -> EgressReviewsWithRawResponse:
        """The reviews API."""
        return EgressReviewsWithRawResponse(self._resource.reviews)
