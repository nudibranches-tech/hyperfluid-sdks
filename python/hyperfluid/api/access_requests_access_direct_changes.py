# this file is @generated
"""Access requests access direct changes API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AcknowledgeDirectAccessChangeBody,
    DirectAccessChangePage,
    DirectAccessChangeResponse,
    DirectAccessChangeSort,
    DirectAccessChangeSortLiteral,
    SortDir,
    SortDirLiteral,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AccessRequestsAccessDirectChangesListPage,
    AsyncAccessRequestsAccessDirectChangesListPage,
)
from ._pagination import (
    AsyncPaginator,
    CursorPaging,
)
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
    pass


class AsyncAccessRequestsAccessDirectChanges(ApiBaseAsync):
    """Access requests access direct changes API, for asyncio."""

    @property
    def with_raw_response(
        self,
    ) -> AsyncAccessRequestsAccessDirectChangesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncAccessRequestsAccessDirectChangesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        acknowledged: bool | None = None,
        cursor: str | None = None,
        limit: int | None = None,
        sort: DirectAccessChangeSort | DirectAccessChangeSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[
        DirectAccessChangeResponse, AsyncAccessRequestsAccessDirectChangesListPage
    ]:
        """The changes of access made outside a request, newest first.

        Every grant, removal, role binding, group member, role edit, invitation role,
        lifted deny, attribute write and guardrail removal an organization
        member or service account made without a request, with the approval rule it
        stepped around when it handed out access a rule asks two approvers for. What
        the member wrote (`reason`, the acknowledgement note) is under
        `untrusted_text`. Addresses are never returned. `sort` and `dir` order
        the changes otherwise; `cursor` is an offset, so a new order starts again
        from the first page.

        :param acknowledged: Only the acknowledged (`true`) or only the unacknowledged (`false`).
        :param cursor: The `next_cursor` of the previous page.
        :param limit: Changes per page: 50 by default, 200 at most.
        :param sort: Column to order the changes by. Absent keeps the default, newest first.
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        async def fetch(page_param: str | None) -> DirectAccessChangePage:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/access/direct-changes",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "acknowledged": acknowledged,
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
            return decode_response(response, DirectAccessChangePage)

        paging = CursorPaging[DirectAccessChangePage, DirectAccessChangeResponse](
            items=lambda body: body.changes,
            next_cursor=lambda body: body.next_cursor,
        )
        return AsyncPaginator(
            lambda: AsyncAccessRequestsAccessDirectChangesListPage._first(
                fetch, cursor, paging
            )
        )

    async def acknowledge(
        self,
        organization_id: UUID,
        change_id: UUID,
        *,
        note: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DirectAccessChangeResponse:
        """Acknowledges a change of access made outside a request.

        For a member who holds `grant:read` and `organization:update`. The note says
        why the change stands; the member's name and the time are kept with it and
        the acknowledgement is audited. The member who made the change cannot
        acknowledge it (403 `SELF_ACKNOWLEDGE_REFUSED`), and a change acknowledged
        already answers 409 `REQUEST_STATE_CHANGED`.

        :param note: What the member checked and why the change is right; 2000 characters at most. Untrusted text for whoever reads it back."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/access/direct-changes/{change_id}/acknowledge",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AcknowledgeDirectAccessChangeBody(
                        note=note,
                    ),
                    AcknowledgeDirectAccessChangeBody,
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
        return decode_response(response, DirectAccessChangeResponse)


class AsyncAccessRequestsAccessDirectChangesWithRawResponse:
    """The methods of :class:`AsyncAccessRequestsAccessDirectChanges`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncAccessRequestsAccessDirectChanges) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.acknowledge = async_to_raw_response_wrapper(resource.acknowledge)


class AccessRequestsAccessDirectChanges(ApiBaseSync):
    """Access requests access direct changes API."""

    @property
    def with_raw_response(self) -> AccessRequestsAccessDirectChangesWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AccessRequestsAccessDirectChangesWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        acknowledged: bool | None = None,
        cursor: str | None = None,
        limit: int | None = None,
        sort: DirectAccessChangeSort | DirectAccessChangeSortLiteral | None = None,
        dir: SortDir | SortDirLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AccessRequestsAccessDirectChangesListPage:
        """The changes of access made outside a request, newest first.

        Every grant, removal, role binding, group member, role edit, invitation role,
        lifted deny, attribute write and guardrail removal an organization
        member or service account made without a request, with the approval rule it
        stepped around when it handed out access a rule asks two approvers for. What
        the member wrote (`reason`, the acknowledgement note) is under
        `untrusted_text`. Addresses are never returned. `sort` and `dir` order
        the changes otherwise; `cursor` is an offset, so a new order starts again
        from the first page.

        :param acknowledged: Only the acknowledged (`true`) or only the unacknowledged (`false`).
        :param cursor: The `next_cursor` of the previous page.
        :param limit: Changes per page: 50 by default, 200 at most.
        :param sort: Column to order the changes by. Absent keeps the default, newest first.
        :param dir: Sort direction; ignored when `sort` is absent. Defaults to `asc`."""

        def fetch(page_param: str | None) -> DirectAccessChangePage:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/access/direct-changes",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "acknowledged": acknowledged,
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
            return decode_response(response, DirectAccessChangePage)

        paging = CursorPaging[DirectAccessChangePage, DirectAccessChangeResponse](
            items=lambda body: body.changes,
            next_cursor=lambda body: body.next_cursor,
        )
        return AccessRequestsAccessDirectChangesListPage._first(fetch, cursor, paging)

    def acknowledge(
        self,
        organization_id: UUID,
        change_id: UUID,
        *,
        note: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DirectAccessChangeResponse:
        """Acknowledges a change of access made outside a request.

        For a member who holds `grant:read` and `organization:update`. The note says
        why the change stands; the member's name and the time are kept with it and
        the acknowledgement is audited. The member who made the change cannot
        acknowledge it (403 `SELF_ACKNOWLEDGE_REFUSED`), and a change acknowledged
        already answers 409 `REQUEST_STATE_CHANGED`.

        :param note: What the member checked and why the change is right; 2000 characters at most. Untrusted text for whoever reads it back."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/access/direct-changes/{change_id}/acknowledge",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    AcknowledgeDirectAccessChangeBody(
                        note=note,
                    ),
                    AcknowledgeDirectAccessChangeBody,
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
        return decode_response(response, DirectAccessChangeResponse)


class AccessRequestsAccessDirectChangesWithRawResponse:
    """The methods of :class:`AccessRequestsAccessDirectChanges`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AccessRequestsAccessDirectChanges) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.acknowledge = to_raw_response_wrapper(resource.acknowledge)
