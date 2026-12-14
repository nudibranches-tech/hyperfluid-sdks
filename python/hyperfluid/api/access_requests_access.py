# this file is @generated
"""Access requests access API."""

from __future__ import annotations

import builtins
import functools
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AccessInventoryPage,
    AccessInventorySort,
    AccessInventorySortLiteral,
    AccessLine,
    InventoryFilter,
    InventoryFilterLiteral,
    SortDir,
    SortDirLiteral,
)
from ..serialization import UNSET, Unset
from ._pages import (
    AccessRequestsAccessListInventoryPage,
    AsyncAccessRequestsAccessListInventoryPage,
)
from ._pagination import (
    AsyncPaginator,
    CursorPaging,
)
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .access_requests_access_direct_changes import (
    AccessRequestsAccessDirectChanges,
    AccessRequestsAccessDirectChangesWithRawResponse,
    AsyncAccessRequestsAccessDirectChanges,
    AsyncAccessRequestsAccessDirectChangesWithRawResponse,
)
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
    encode_path_param,
    serialize_query_params,
)


class AsyncAccessRequestsAccess(ApiBaseAsync):
    """Access requests access API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncAccessRequestsAccessWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAccessRequestsAccessWithRawResponse(self)

    @functools.cached_property
    def direct_changes(self) -> AsyncAccessRequestsAccessDirectChanges:
        """The direct changes API."""
        return AsyncAccessRequestsAccessDirectChanges(self._cfg, self._httpx_client)

    def list_inventory(
        self,
        organization_id: UUID,
        *,
        filter: InventoryFilter | InventoryFilterLiteral | None = None,
        harbor_id: UUID | None = None,
        principal_type: str | None = None,
        principal_id: UUID | None = None,
        cursor: str | None = None,
        limit: int | None = None,
        sort: AccessInventorySort | AccessInventorySortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[AccessLine, AsyncAccessRequestsAccessListInventoryPage]:
        """The access of the whole organization, by person, with who wrote it.

        For a holder of `grant:read`: one line per source of access of each member
        and service account (the lines of `me/access`, for everyone), sorted by
        principal (or by `sort` and `dir`) and paged by `cursor`, an offset: a new
        order starts again from the first page. `filter` keeps the lines that
        answer one question; `harbor_id` keeps the access that reaches an environment;
        `principal_type` and `principal_id` keep one principal. `counts` says how
        many lines answer each question over the lines the environment and principal
        keep, so a screen can show its tiles without asking five times. A deny is not
        access and is not listed. Addresses are never returned.

        :param filter: Keep the lines that answer one question.
        :param harbor_id: Only the access that reaches this environment.
        :param principal_type: `user` or `service_account`; with `principal_id`, only that principal's access.
        :param cursor: The `next_cursor` of the previous page.
        :param limit: Lines per page: 50 by default, 200 at most.
        :param sort: Column to order the lines by, over every page. Absent keeps the default, by principal.
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        async def fetch(page_param: str | None) -> AccessInventoryPage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/access/inventory",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "filter": filter,
                            "harbor_id": harbor_id,
                            "principal_type": principal_type,
                            "principal_id": principal_id,
                            "cursor": page_param,
                            "limit": limit,
                            "sort": sort,
                            "dir": dir,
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
            return decode_response(response, AccessInventoryPage)

        paging = CursorPaging[AccessInventoryPage, AccessLine](
            items=lambda body: body.lines,
            next_cursor=lambda body: body.next_cursor,
        )
        return AsyncPaginator(
            lambda: AsyncAccessRequestsAccessListInventoryPage._first(
                fetch, cursor, paging
            )
        )

    async def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AccessLine]:
        """Every source of your own access, with who wrote it.

        One line per source: an organization role, a role bound on a scope, a
        permission granted to you, and what you hold through a group. Each line
        names the request that wrote it (and, where the organization allows, who
        decided it), or the member or service account that wrote it without a
        request, with the approval rule that write stepped around. `can_relinquish`
        and `can_renew` are true only on access a request wrote. A deny is not
        access and is not listed. Addresses are never returned."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/me/access",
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
        return decode_response(response, list[AccessLine])


class AsyncAccessRequestsAccessWithRawResponse:
    """The methods of :class:`AsyncAccessRequestsAccess`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAccessRequestsAccess) -> None:
        self._resource = resource
        self.list_inventory = async_to_raw_response_wrapper(resource.list_inventory)
        self.list = async_to_raw_response_wrapper(resource.list)

    @property
    def direct_changes(self) -> AsyncAccessRequestsAccessDirectChangesWithRawResponse:
        """The direct changes API."""
        return AsyncAccessRequestsAccessDirectChangesWithRawResponse(
            self._resource.direct_changes
        )


class AccessRequestsAccess(ApiBaseSync):
    """Access requests access API."""

    @property
    def with_raw_response(self) -> AccessRequestsAccessWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AccessRequestsAccessWithRawResponse(self)

    @functools.cached_property
    def direct_changes(self) -> AccessRequestsAccessDirectChanges:
        """The direct changes API."""
        return AccessRequestsAccessDirectChanges(self._cfg, self._httpx_client)

    def list_inventory(
        self,
        organization_id: UUID,
        *,
        filter: InventoryFilter | InventoryFilterLiteral | None = None,
        harbor_id: UUID | None = None,
        principal_type: str | None = None,
        principal_id: UUID | None = None,
        cursor: str | None = None,
        limit: int | None = None,
        sort: AccessInventorySort | AccessInventorySortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestsAccessListInventoryPage:
        """The access of the whole organization, by person, with who wrote it.

        For a holder of `grant:read`: one line per source of access of each member
        and service account (the lines of `me/access`, for everyone), sorted by
        principal (or by `sort` and `dir`) and paged by `cursor`, an offset: a new
        order starts again from the first page. `filter` keeps the lines that
        answer one question; `harbor_id` keeps the access that reaches an environment;
        `principal_type` and `principal_id` keep one principal. `counts` says how
        many lines answer each question over the lines the environment and principal
        keep, so a screen can show its tiles without asking five times. A deny is not
        access and is not listed. Addresses are never returned.

        :param filter: Keep the lines that answer one question.
        :param harbor_id: Only the access that reaches this environment.
        :param principal_type: `user` or `service_account`; with `principal_id`, only that principal's access.
        :param cursor: The `next_cursor` of the previous page.
        :param limit: Lines per page: 50 by default, 200 at most.
        :param sort: Column to order the lines by, over every page. Absent keeps the default, by principal.
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        def fetch(page_param: str | None) -> AccessInventoryPage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/access/inventory",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "filter": filter,
                            "harbor_id": harbor_id,
                            "principal_type": principal_type,
                            "principal_id": principal_id,
                            "cursor": page_param,
                            "limit": limit,
                            "sort": sort,
                            "dir": dir,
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
            return decode_response(response, AccessInventoryPage)

        paging = CursorPaging[AccessInventoryPage, AccessLine](
            items=lambda body: body.lines,
            next_cursor=lambda body: body.next_cursor,
        )
        return AccessRequestsAccessListInventoryPage._first(fetch, cursor, paging)

    def list(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[AccessLine]:
        """Every source of your own access, with who wrote it.

        One line per source: an organization role, a role bound on a scope, a
        permission granted to you, and what you hold through a group. Each line
        names the request that wrote it (and, where the organization allows, who
        decided it), or the member or service account that wrote it without a
        request, with the approval rule that write stepped around. `can_relinquish`
        and `can_renew` are true only on access a request wrote. A deny is not
        access and is not listed. Addresses are never returned."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/me/access",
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
        return decode_response(response, list[AccessLine])


class AccessRequestsAccessWithRawResponse:
    """The methods of :class:`AccessRequestsAccess`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AccessRequestsAccess) -> None:
        self._resource = resource
        self.list_inventory = to_raw_response_wrapper(resource.list_inventory)
        self.list = to_raw_response_wrapper(resource.list)

    @property
    def direct_changes(self) -> AccessRequestsAccessDirectChangesWithRawResponse:
        """The direct changes API."""
        return AccessRequestsAccessDirectChangesWithRawResponse(
            self._resource.direct_changes
        )
