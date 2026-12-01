# this file is @generated
"""Placement groups defaults API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    PlacementDefaults,
    PlacementProduct,
    PlacementProductLiteral,
    SetPlacementDefaultRequest,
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


class AsyncPlacementGroupsDefaults(ApiBaseAsync):
    """Placement groups defaults API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncPlacementGroupsDefaultsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncPlacementGroupsDefaultsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PlacementDefaults:
        """The defaults the organization has set itself, per product, at
        organization level and per harbor."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/placement-groups/defaults",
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
        return decode_response(response, PlacementDefaults)

    async def update(
        self,
        organization_id: UUID,
        *,
        product: PlacementProduct | PlacementProductLiteral,
        group: str | None | Unset = UNSET,
        harbor: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Set, or clear, the organization's default placement for one product at
        organization level or in one harbor.

        The group must already be usable by the organization: a default never
        gives access. The default applies to the next workload created without a
        choice; nothing running moves or restarts.

        :param group: The group, or `shared-pool`. Null clears the default: the next level (organization, then platform) applies.
        :param harbor: Harbor id: a harbor-level default. Absent: organization level."""
        await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/placement-groups/defaults",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetPlacementDefaultRequest(
                        group=group,
                        harbor=harbor,
                        product=product,
                    ),
                    SetPlacementDefaultRequest,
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


class AsyncPlacementGroupsDefaultsWithRawResponse:
    """The methods of :class:`AsyncPlacementGroupsDefaults`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncPlacementGroupsDefaults) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.update = async_to_raw_response_wrapper(resource.update)


class PlacementGroupsDefaults(ApiBaseSync):
    """Placement groups defaults API."""

    @property
    def with_raw_response(self) -> PlacementGroupsDefaultsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return PlacementGroupsDefaultsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> PlacementDefaults:
        """The defaults the organization has set itself, per product, at
        organization level and per harbor."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/placement-groups/defaults",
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
        return decode_response(response, PlacementDefaults)

    def update(
        self,
        organization_id: UUID,
        *,
        product: PlacementProduct | PlacementProductLiteral,
        group: str | None | Unset = UNSET,
        harbor: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Set, or clear, the organization's default placement for one product at
        organization level or in one harbor.

        The group must already be usable by the organization: a default never
        gives access. The default applies to the next workload created without a
        choice; nothing running moves or restarts.

        :param group: The group, or `shared-pool`. Null clears the default: the next level (organization, then platform) applies.
        :param harbor: Harbor id: a harbor-level default. Absent: organization level."""
        self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/placement-groups/defaults",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    SetPlacementDefaultRequest(
                        group=group,
                        harbor=harbor,
                        product=product,
                    ),
                    SetPlacementDefaultRequest,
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


class PlacementGroupsDefaultsWithRawResponse:
    """The methods of :class:`PlacementGroupsDefaults`, returning an :class:`APIResponse`."""

    def __init__(self, resource: PlacementGroupsDefaults) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.update = to_raw_response_wrapper(resource.update)
