# this file is @generated
"""Changelogs API."""

from __future__ import annotations

import typing as t

from .. import models as _models
from ..models import (
    ListChangelogsResponse,
)
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    decode_response,
)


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


class AsyncChangelogsWithRawResponse:
    """The methods of :class:`AsyncChangelogs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncChangelogs) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)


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


class ChangelogsWithRawResponse:
    """The methods of :class:`Changelogs`, returning an :class:`APIResponse`."""

    def __init__(self, resource: Changelogs) -> None:
        self.list = to_raw_response_wrapper(resource.list)
