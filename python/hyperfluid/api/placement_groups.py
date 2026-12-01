# this file is @generated
"""Placement groups API."""

from __future__ import annotations

import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    PlacementGroupListing,
    PlacementProduct,
    PlacementProductLiteral,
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
from .placement_groups_defaults import (
    AsyncPlacementGroupsDefaults,
    AsyncPlacementGroupsDefaultsWithRawResponse,
    PlacementGroupsDefaults,
    PlacementGroupsDefaultsWithRawResponse,
)


class AsyncPlacementGroups(ApiBaseAsync):
    """Placement groups API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncPlacementGroupsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncPlacementGroupsWithRawResponse(self)

    @functools.cached_property
    def defaults(self) -> AsyncPlacementGroupsDefaults:
        """The defaults API."""
        return AsyncPlacementGroupsDefaults(self._cfg, self._httpx_client)

    async def list(
        self,
        organization_id: UUID,
        *,
        harbor: UUID | None = None,
        product: PlacementProduct | PlacementProductLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PlacementGroupListing:
        """The placements the organization may choose.

        The shared pool is always first. Each option carries its machine and zone
        counts, never a machine name. A create or an edit naming any other group
        is refused with 422 `PLACEMENT_GROUP_NOT_USABLE`.

        :param harbor: Harbor id: its harbor-level defaults apply. Absent: the organization's (a grant is never narrowed per harbor).
        :param product: Report this product's default and whether it takes a tenant choice."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/placement-groups",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "harbor": harbor,
                        "product": product,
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
        return decode_response(response, PlacementGroupListing)


class AsyncPlacementGroupsWithRawResponse:
    """The methods of :class:`AsyncPlacementGroups`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncPlacementGroups) -> None:
        self._resource = resource
        self.list = async_to_raw_response_wrapper(resource.list)

    @property
    def defaults(self) -> AsyncPlacementGroupsDefaultsWithRawResponse:
        """The defaults API."""
        return AsyncPlacementGroupsDefaultsWithRawResponse(self._resource.defaults)


class PlacementGroups(ApiBaseSync):
    """Placement groups API."""

    @property
    def with_raw_response(self) -> PlacementGroupsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return PlacementGroupsWithRawResponse(self)

    @functools.cached_property
    def defaults(self) -> PlacementGroupsDefaults:
        """The defaults API."""
        return PlacementGroupsDefaults(self._cfg, self._httpx_client)

    def list(
        self,
        organization_id: UUID,
        *,
        harbor: UUID | None = None,
        product: PlacementProduct | PlacementProductLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PlacementGroupListing:
        """The placements the organization may choose.

        The shared pool is always first. Each option carries its machine and zone
        counts, never a machine name. A create or an edit naming any other group
        is refused with 422 `PLACEMENT_GROUP_NOT_USABLE`.

        :param harbor: Harbor id: its harbor-level defaults apply. Absent: the organization's (a grant is never narrowed per harbor).
        :param product: Report this product's default and whether it takes a tenant choice."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/placement-groups",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "harbor": harbor,
                        "product": product,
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
        return decode_response(response, PlacementGroupListing)


class PlacementGroupsWithRawResponse:
    """The methods of :class:`PlacementGroups`, returning an :class:`APIResponse`."""

    def __init__(self, resource: PlacementGroups) -> None:
        self._resource = resource
        self.list = to_raw_response_wrapper(resource.list)

    @property
    def defaults(self) -> PlacementGroupsDefaultsWithRawResponse:
        """The defaults API."""
        return PlacementGroupsDefaultsWithRawResponse(self._resource.defaults)
