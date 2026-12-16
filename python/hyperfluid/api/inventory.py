# this file is @generated
"""Inventory API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    InventoryKind,
    InventoryStatus,
    OrgHomeResponse,
    OrgResourcesResponse,
    ResourceSort,
    ResourceSortLiteral,
    SortDir,
    SortDirLiteral,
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


class AsyncInventory(ApiBaseAsync):
    """Inventory API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncInventoryWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncInventoryWithRawResponse(self)

    async def retrieve_organization_overview(
        self,
        organization_id: UUID,
        *,
        environment_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgHomeResponse:
        """What the caller has deployed in the organization: counts per kind and
        environment, what needs attention and what was created lately. Read from the
        database only, and limited to what the caller's own list pages would show.

        :param environment_id: Only what needs attention, what is recent and the weekly count of this environment. The counts stay organization-wide."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/overview",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "environment_id": environment_id,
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
        return decode_response(response, OrgHomeResponse)

    async def list_organization_resources(
        self,
        organization_id: UUID,
        *,
        mine: bool | None = None,
        q: str | None = None,
        page: int | None = None,
        per_page: int | None = None,
        sort: ResourceSort | ResourceSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        kind: list[InventoryKind] | None = None,
        environment_id: list[UUID] | None = None,
        status: list[InventoryStatus] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgResourcesResponse:
        """The resources the caller may see, with the filters of the home page.

        :param mine: Only resources the caller owns.
        :param q: Case-insensitive substring of the name.
        :param page: Zero-based page index. Absent defaults to the first page.
        :param per_page: Page size, clamped to `[1, 100]`. Absent defaults to 50.
        :param sort: Column to order by. Absent keeps the default, name ascending.
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`.
        :param kind: Keep only resources of any of these kinds. Repeat the parameter for several (`?kind=a&kind=b`). Absent: every kind.
        :param environment_id: Keep only resources of any of these environments. Repeat the parameter for several. Absent: every environment.
        :param status: Keep only resources in any of these statuses. Repeat the parameter for several. Absent: every status."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/resources",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "mine": mine,
                        "q": q,
                        "page": page,
                        "per_page": per_page,
                        "sort": sort,
                        "dir": dir,
                        "kind": kind,
                        "environment_id": environment_id,
                        "status": status,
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
        return decode_response(response, OrgResourcesResponse)


class AsyncInventoryWithRawResponse:
    """The methods of :class:`AsyncInventory`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncInventory) -> None:
        self.retrieve_organization_overview = async_to_raw_response_wrapper(
            resource.retrieve_organization_overview
        )
        self.list_organization_resources = async_to_raw_response_wrapper(
            resource.list_organization_resources
        )


class Inventory(ApiBaseSync):
    """Inventory API."""

    @property
    def with_raw_response(self) -> InventoryWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return InventoryWithRawResponse(self)

    def retrieve_organization_overview(
        self,
        organization_id: UUID,
        *,
        environment_id: UUID | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgHomeResponse:
        """What the caller has deployed in the organization: counts per kind and
        environment, what needs attention and what was created lately. Read from the
        database only, and limited to what the caller's own list pages would show.

        :param environment_id: Only what needs attention, what is recent and the weekly count of this environment. The counts stay organization-wide."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/overview",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "environment_id": environment_id,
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
        return decode_response(response, OrgHomeResponse)

    def list_organization_resources(
        self,
        organization_id: UUID,
        *,
        mine: bool | None = None,
        q: str | None = None,
        page: int | None = None,
        per_page: int | None = None,
        sort: ResourceSort | ResourceSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        kind: list[InventoryKind] | None = None,
        environment_id: list[UUID] | None = None,
        status: list[InventoryStatus] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgResourcesResponse:
        """The resources the caller may see, with the filters of the home page.

        :param mine: Only resources the caller owns.
        :param q: Case-insensitive substring of the name.
        :param page: Zero-based page index. Absent defaults to the first page.
        :param per_page: Page size, clamped to `[1, 100]`. Absent defaults to 50.
        :param sort: Column to order by. Absent keeps the default, name ascending.
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`.
        :param kind: Keep only resources of any of these kinds. Repeat the parameter for several (`?kind=a&kind=b`). Absent: every kind.
        :param environment_id: Keep only resources of any of these environments. Repeat the parameter for several. Absent: every environment.
        :param status: Keep only resources in any of these statuses. Repeat the parameter for several. Absent: every status."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/resources",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "mine": mine,
                        "q": q,
                        "page": page,
                        "per_page": per_page,
                        "sort": sort,
                        "dir": dir,
                        "kind": kind,
                        "environment_id": environment_id,
                        "status": status,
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
        return decode_response(response, OrgResourcesResponse)


class InventoryWithRawResponse:
    """The methods of :class:`Inventory`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Inventory) -> None:
        self.retrieve_organization_overview = to_raw_response_wrapper(
            resource.retrieve_organization_overview
        )
        self.list_organization_resources = to_raw_response_wrapper(
            resource.list_organization_resources
        )
