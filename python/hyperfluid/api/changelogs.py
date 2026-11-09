# this file is @generated
"""Changelogs API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AcknowledgeChangelogsRequest,
    ListChangelogsResponse,
)
from ..serialization import UNSET, Unset, to_json_value
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
)

if t.TYPE_CHECKING:
    pass


class AsyncChangelogs(ApiBaseAsync):
    """Changelogs API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncChangelogsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncChangelogsWithRawResponse(self)

    async def list(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListChangelogsResponse:
        """Published release notes, newest first.

        Platform-wide, so there is no organization in the path and no membership to
        check: every authenticated user of the deployment sees the same list.
        Drafts never appear — the repository selects on `published` server-side."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/changelogs",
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
        return decode_response(response, ListChangelogsResponse)

    async def create_acknowledgement(
        self,
        *,
        entry_ids: builtins.list[UUID],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Marks release notes as read for the calling user.

        Idempotent. Ids that are not published entries (drafts, deleted rows,
        invented ids) are ignored rather than rejected, so a stale console cannot
        make the call fail.

        :param entry_ids: 1 to 100 entry ids. Ids that are not published entries are ignored."""
        await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/changelogs/acknowledgements",
                json_body=to_json_value(
                    AcknowledgeChangelogsRequest(
                        entry_ids=entry_ids,
                    ),
                    AcknowledgeChangelogsRequest,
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


class AsyncChangelogsWithRawResponse:
    """The methods of :class:`AsyncChangelogs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncChangelogs) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.create_acknowledgement = async_to_raw_response_wrapper(
            resource.create_acknowledgement
        )


class Changelogs(ApiBaseSync):
    """Changelogs API."""

    @property
    def with_raw_response(self) -> ChangelogsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ChangelogsWithRawResponse(self)

    def list(
        self,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> ListChangelogsResponse:
        """Published release notes, newest first.

        Platform-wide, so there is no organization in the path and no membership to
        check: every authenticated user of the deployment sees the same list.
        Drafts never appear — the repository selects on `published` server-side."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/changelogs",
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
        return decode_response(response, ListChangelogsResponse)

    def create_acknowledgement(
        self,
        *,
        entry_ids: builtins.list[UUID],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """Marks release notes as read for the calling user.

        Idempotent. Ids that are not published entries (drafts, deleted rows,
        invented ids) are ignored rather than rejected, so a stale console cannot
        make the call fail.

        :param entry_ids: 1 to 100 entry ids. Ids that are not published entries are ignored."""
        self._request(
            ApiRequest(
                method="post",
                path="/api/v1/changelogs/acknowledgements",
                json_body=to_json_value(
                    AcknowledgeChangelogsRequest(
                        entry_ids=entry_ids,
                    ),
                    AcknowledgeChangelogsRequest,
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


class ChangelogsWithRawResponse:
    """The methods of :class:`Changelogs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Changelogs) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.create_acknowledgement = to_raw_response_wrapper(
            resource.create_acknowledgement
        )
