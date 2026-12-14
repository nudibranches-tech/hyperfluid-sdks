# this file is @generated
"""Yggdrasil changes describe API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    DescribeView,
    DropDescribeRequest,
    EditedProposal,
    KeepDescribeRequest,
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
        EditedProposalParam,
    )


class AsyncYggdrasilChangesDescribe(ApiBaseAsync):
    """Yggdrasil changes describe API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncYggdrasilChangesDescribeWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncYggdrasilChangesDescribeWithRawResponse(self)

    async def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DescribeView:
        """The proposals of a describe Change, each with its origin and what became of it, the crawl and
        the Assistant at work. One database read."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/describe",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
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
        return decode_response(response, DescribeView)

    async def assistant(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DescribeView:
        """Ask the Assistant again, after it failed or stopped."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/describe/assistant",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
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
        return decode_response(response, DescribeView)

    async def drop(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        ids: list[str],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DescribeView:
        """Drop proposals: they stay out of the Spec."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/describe/drop",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DropDescribeRequest(
                        ids=ids,
                    ),
                    DropDescribeRequest,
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
        return decode_response(response, DescribeView)

    async def keep(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        edits: t.Sequence[EditedProposal | EditedProposalParam] | None = None,
        from_files: bool | None = None,
        ids: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DescribeView:
        """Keep proposals (as proposed, or with the person's words), or every proposal read from files:
        written to the branch as the caller.

        :param edits: Proposals kept with the person's words: the item's body, the Part, or `{content}` of an Interface file.
        :param from_files: Every proposal read from files and still proposed."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/describe/keep",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    KeepDescribeRequest(
                        edits=edits,
                        from_files=from_files,
                        ids=ids,
                    ),
                    KeepDescribeRequest,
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
        return decode_response(response, DescribeView)


class AsyncYggdrasilChangesDescribeWithRawResponse:
    """The methods of :class:`AsyncYggdrasilChangesDescribe`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncYggdrasilChangesDescribe) -> None:
        self.retrieve = async_to_raw_response_wrapper(resource.retrieve)
        self.assistant = async_to_raw_response_wrapper(resource.assistant)
        self.drop = async_to_raw_response_wrapper(resource.drop)
        self.keep = async_to_raw_response_wrapper(resource.keep)


class YggdrasilChangesDescribe(ApiBaseSync):
    """Yggdrasil changes describe API."""

    @property
    def with_raw_response(self) -> YggdrasilChangesDescribeWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return YggdrasilChangesDescribeWithRawResponse(self)

    def retrieve(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DescribeView:
        """The proposals of a describe Change, each with its origin and what became of it, the crawl and
        the Assistant at work. One database read."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/describe",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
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
        return decode_response(response, DescribeView)

    def assistant(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DescribeView:
        """Ask the Assistant again, after it failed or stopped."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/describe/assistant",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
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
        return decode_response(response, DescribeView)

    def drop(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        ids: list[str],
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DescribeView:
        """Drop proposals: they stay out of the Spec."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/describe/drop",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    DropDescribeRequest(
                        ids=ids,
                    ),
                    DropDescribeRequest,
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
        return decode_response(response, DescribeView)

    def keep(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        change_id: UUID,
        *,
        edits: t.Sequence[EditedProposal | EditedProposalParam] | None = None,
        from_files: bool | None = None,
        ids: list[str] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> DescribeView:
        """Keep proposals (as proposed, or with the person's words), or every proposal read from files:
        written to the branch as the caller.

        :param edits: Proposals kept with the person's words: the item's body, the Part, or `{content}` of an Interface file.
        :param from_files: Every proposal read from files and still proposed."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/harbors/{harbor_id}/yggdrasil/changes/{change_id}/describe/keep",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "change_id": encode_path_param(
                        "change_id", change_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    KeepDescribeRequest(
                        edits=edits,
                        from_files=from_files,
                        ids=ids,
                    ),
                    KeepDescribeRequest,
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
        return decode_response(response, DescribeView)


class YggdrasilChangesDescribeWithRawResponse:
    """The methods of :class:`YggdrasilChangesDescribe`, returning an :class:`APIResponse`."""

    def __init__(self, resource: YggdrasilChangesDescribe) -> None:
        self.retrieve = to_raw_response_wrapper(resource.retrieve)
        self.assistant = to_raw_response_wrapper(resource.assistant)
        self.drop = to_raw_response_wrapper(resource.drop)
        self.keep = to_raw_response_wrapper(resource.keep)
