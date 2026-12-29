# this file is @generated
"""Tags API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    OrgTagsResponse,
    TaggedKind,
    TaggedResource,
    TaggedResourcesResponse,
    TagRewriteAction,
    TagRewriteActionLiteral,
    TagRewriteRequest,
    TagRewriteResponse,
)
from ..serialization import UNSET, Unset, to_json_value
from ._pages import (
    AsyncTagsListResourcesPage,
    TagsListResourcesPage,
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


class AsyncTags(ApiBaseAsync):
    """Tags API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncTagsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncTagsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        q: str | None = None,
        limit: int | None = None,
        kind: builtins.list[TaggedKind] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgTagsResponse:
        """Every tag of the organization's resources the caller may read, with how
        many resources of each kind carry it. Rows are those the environment and
        organization read gates let through, as on the kinds' own list pages; a
        tag found only on rows outside them is never listed, nor counted.

        :param q: Keep the tags containing this, case-insensitively.
        :param limit: How many tags at most, clamped to `[1, 1000]`. Absent defaults to 200.
        :param kind: Keep only these kinds. Repeat the parameter for several (`?kind=a&kind=b`). Absent: every kind."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/tags",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "q": q,
                        "limit": limit,
                        "kind": kind,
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
        return decode_response(response, OrgTagsResponse)

    def list_resources(
        self,
        organization_id: UUID,
        *,
        cursor: str | None = None,
        per_page: int | None = None,
        tags: builtins.list[str] | None = None,
        kind: builtins.list[TaggedKind] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> AsyncPaginator[TaggedResource, AsyncTagsListResourcesPage]:
        """The resources the caller may read that carry any of `tags`, across kinds.
        Each one is also checked at its own authorization path, so a deny on one
        resource hides it here as it does on its own page.

        A request examines a bounded number of matches. When it reaches the bound
        before the page is full, it returns what it found so far with a
        `next_cursor`: a short or an empty page with a `next_cursor` means "keep
        going", not "nothing matches". Only a `null` `next_cursor` is the end.

        :param cursor: The `next_cursor` of the previous page, unchanged, with the same tags and kinds. Absent: from the start.
        :param per_page: The most resources to return, clamped to `[1, 100]`. Absent defaults to 50.
        :param tags: Keep only the rows carrying at least one of these tags. Repeat the parameter for several (`?tags=a&tags=b`). Absent, or only empty values: no tag filter.
        :param kind: Keep only these kinds. Repeat the parameter for several (`?kind=a&kind=b`). Absent: every kind."""

        async def fetch(page_param: str | None) -> TaggedResourcesResponse:
            response = await self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/tags/resources",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "cursor": page_param,
                            "per_page": per_page,
                            "tags": tags,
                            "kind": kind,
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
            return decode_response(response, TaggedResourcesResponse)

        paging = CursorPaging[TaggedResourcesResponse, TaggedResource](
            items=lambda body: body.items,
            next_cursor=lambda body: body.next_cursor,
        )
        return AsyncPaginator(
            lambda: AsyncTagsListResourcesPage._first(fetch, cursor, paging)
        )

    async def rewrite(
        self,
        organization_id: UUID,
        *,
        action: TagRewriteAction | TagRewriteActionLiteral,
        from_: builtins.list[str],
        dry_run: bool | None = None,
        to: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TagRewriteResponse:
        """Renames, merges or deletes tags on every resource the caller may edit, in
        one transaction. No permission of its own: the environment and
        organization edit gates of each kind pick the candidates, then each row is
        checked at the path its own edit route resolves, so a deny on one resource
        holds here too. Rows the caller may read but not edit are left as they are
        and counted in `skipped`; rows they cannot read are neither touched nor
        counted, so a tag can end up split across environments. Platform secrets
        are never touched. `dry_run` counts without writing.

        :param dry_run: Count what would change without writing anything.
        :param from_: The tags to replace: one for a rename or a delete, 2 to 20 for a merge. Any stored tag, whatever the tag rule says of it.
        :param to: The tag put in their place: required for a rename (different from `from`) and a merge (it may be one of `from`), absent for a delete. It must pass the tag rule, reserved forms included."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/tags/rewrite",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TagRewriteRequest(
                        action=action,
                        dry_run=dry_run,
                        from_=from_,
                        to=to,
                    ),
                    TagRewriteRequest,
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
        return decode_response(response, TagRewriteResponse)


class AsyncTagsWithRawResponse:
    """The methods of :class:`AsyncTags`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncTags) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.list_resources = async_to_raw_response_wrapper(resource.list_resources)
        self.rewrite = async_to_raw_response_wrapper(resource.rewrite)


class Tags(ApiBaseSync):
    """Tags API."""

    @property
    def with_raw_response(self) -> TagsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return TagsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        q: str | None = None,
        limit: int | None = None,
        kind: builtins.list[TaggedKind] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrgTagsResponse:
        """Every tag of the organization's resources the caller may read, with how
        many resources of each kind carry it. Rows are those the environment and
        organization read gates let through, as on the kinds' own list pages; a
        tag found only on rows outside them is never listed, nor counted.

        :param q: Keep the tags containing this, case-insensitively.
        :param limit: How many tags at most, clamped to `[1, 1000]`. Absent defaults to 200.
        :param kind: Keep only these kinds. Repeat the parameter for several (`?kind=a&kind=b`). Absent: every kind."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/tags",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
                        "q": q,
                        "limit": limit,
                        "kind": kind,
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
        return decode_response(response, OrgTagsResponse)

    def list_resources(
        self,
        organization_id: UUID,
        *,
        cursor: str | None = None,
        per_page: int | None = None,
        tags: builtins.list[str] | None = None,
        kind: builtins.list[TaggedKind] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TagsListResourcesPage:
        """The resources the caller may read that carry any of `tags`, across kinds.
        Each one is also checked at its own authorization path, so a deny on one
        resource hides it here as it does on its own page.

        A request examines a bounded number of matches. When it reaches the bound
        before the page is full, it returns what it found so far with a
        `next_cursor`: a short or an empty page with a `next_cursor` means "keep
        going", not "nothing matches". Only a `null` `next_cursor` is the end.

        :param cursor: The `next_cursor` of the previous page, unchanged, with the same tags and kinds. Absent: from the start.
        :param per_page: The most resources to return, clamped to `[1, 100]`. Absent defaults to 50.
        :param tags: Keep only the rows carrying at least one of these tags. Repeat the parameter for several (`?tags=a&tags=b`). Absent, or only empty values: no tag filter.
        :param kind: Keep only these kinds. Repeat the parameter for several (`?kind=a&kind=b`). Absent: every kind."""

        def fetch(page_param: str | None) -> TaggedResourcesResponse:
            response = self._request(
                ApiRequest(
                    method="get",
                    path="/api/v1/organizations/{organization_id}/tags/resources",
                    path_params={
                        "organization_id": encode_path_param(
                            "organization_id", organization_id, "simple", False
                        ),
                    },
                    query_params=serialize_query_params(
                        {
                            "cursor": page_param,
                            "per_page": per_page,
                            "tags": tags,
                            "kind": kind,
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
            return decode_response(response, TaggedResourcesResponse)

        paging = CursorPaging[TaggedResourcesResponse, TaggedResource](
            items=lambda body: body.items,
            next_cursor=lambda body: body.next_cursor,
        )
        return TagsListResourcesPage._first(fetch, cursor, paging)

    def rewrite(
        self,
        organization_id: UUID,
        *,
        action: TagRewriteAction | TagRewriteActionLiteral,
        from_: builtins.list[str],
        dry_run: bool | None = None,
        to: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> TagRewriteResponse:
        """Renames, merges or deletes tags on every resource the caller may edit, in
        one transaction. No permission of its own: the environment and
        organization edit gates of each kind pick the candidates, then each row is
        checked at the path its own edit route resolves, so a deny on one resource
        holds here too. Rows the caller may read but not edit are left as they are
        and counted in `skipped`; rows they cannot read are neither touched nor
        counted, so a tag can end up split across environments. Platform secrets
        are never touched. `dry_run` counts without writing.

        :param dry_run: Count what would change without writing anything.
        :param from_: The tags to replace: one for a rename or a delete, 2 to 20 for a merge. Any stored tag, whatever the tag rule says of it.
        :param to: The tag put in their place: required for a rename (different from `from`) and a merge (it may be one of `from`), absent for a delete. It must pass the tag rule, reserved forms included."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/tags/rewrite",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    TagRewriteRequest(
                        action=action,
                        dry_run=dry_run,
                        from_=from_,
                        to=to,
                    ),
                    TagRewriteRequest,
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
        return decode_response(response, TagRewriteResponse)


class TagsWithRawResponse:
    """The methods of :class:`Tags`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Tags) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.list_resources = to_raw_response_wrapper(resource.list_resources)
        self.rewrite = to_raw_response_wrapper(resource.rewrite)
