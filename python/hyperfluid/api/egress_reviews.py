# this file is @generated
"""Egress reviews API."""

from __future__ import annotations

import builtins
import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    AcceptEgressItemRequest,
    EgressItemDto,
    EgressReviewItemDto,
    EscalateEgressItemRequest,
    RefuseEgressItemRequest,
    ReviewStatusFilterDto,
    ReviewStatusFilterDtoLiteral,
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

if t.TYPE_CHECKING:
    pass


class AsyncEgressReviews(ApiBaseAsync):
    """Egress reviews API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncEgressReviewsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncEgressReviewsWithRawResponse(self)

    async def list(
        self,
        organization_id: UUID,
        *,
        status: ReviewStatusFilterDto | ReviewStatusFilterDtoLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[EgressReviewItemDto]:
        """The items of the organization's environments in a review state
        (`proposed` by default: waiting for the organization's reviewers).

        :param status: Default `proposed`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/egress/reviews",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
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
        return decode_response(response, list[EgressReviewItemDto])

    async def accept(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        item_key: str,
        *,
        as_reference: bool | None | Unset = UNSET,
        comment: str | None | Unset = UNSET,
        expires_at: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressItemDto:
        """Accept an item the platform offers: an entry is appended to the
        organization's list (the item's rule, or with `as_reference` the
        platform rule that covers it), and the decision recorded.

        :param as_reference: Write a reference to the platform rule that covers the item, instead of the item's own rule (the item's rule when none covers it whole).
        :param expires_at: RFC 3339, in the future."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/accept",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
                    "item_key": item_key,
                },
                json_body=to_json_value(
                    AcceptEgressItemRequest(
                        as_reference=as_reference,
                        comment=comment,
                        expires_at=expires_at,
                    ),
                    AcceptEgressItemRequest,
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
        return decode_response(response, EgressItemDto)

    async def escalate(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        item_key: str,
        *,
        comment: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressItemDto:
        """Escalate an item the platform does not offer to the cockpit."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/escalate",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
                    "item_key": item_key,
                },
                json_body=to_json_value(
                    EscalateEgressItemRequest(
                        comment=comment,
                    ),
                    EscalateEgressItemRequest,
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
        return decode_response(response, EgressItemDto)

    async def refuse(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        item_key: str,
        *,
        comment: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressItemDto:
        """Refuse an item, with a comment the list's managers read."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/refuse",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
                    "item_key": item_key,
                },
                json_body=to_json_value(
                    RefuseEgressItemRequest(
                        comment=comment,
                    ),
                    RefuseEgressItemRequest,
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
        return decode_response(response, EgressItemDto)


class AsyncEgressReviewsWithRawResponse:
    """The methods of :class:`AsyncEgressReviews`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncEgressReviews) -> None:
        self.list = async_to_raw_response_wrapper(resource.list)
        self.accept = async_to_raw_response_wrapper(resource.accept)
        self.escalate = async_to_raw_response_wrapper(resource.escalate)
        self.refuse = async_to_raw_response_wrapper(resource.refuse)


class EgressReviews(ApiBaseSync):
    """Egress reviews API."""

    @property
    def with_raw_response(self) -> EgressReviewsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return EgressReviewsWithRawResponse(self)

    def list(
        self,
        organization_id: UUID,
        *,
        status: ReviewStatusFilterDto | ReviewStatusFilterDtoLiteral | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> builtins.list[EgressReviewItemDto]:
        """The items of the organization's environments in a review state
        (`proposed` by default: waiting for the organization's reviewers).

        :param status: Default `proposed`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/egress/reviews",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                query_params=serialize_query_params(
                    {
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
        return decode_response(response, list[EgressReviewItemDto])

    def accept(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        item_key: str,
        *,
        as_reference: bool | None | Unset = UNSET,
        comment: str | None | Unset = UNSET,
        expires_at: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressItemDto:
        """Accept an item the platform offers: an entry is appended to the
        organization's list (the item's rule, or with `as_reference` the
        platform rule that covers it), and the decision recorded.

        :param as_reference: Write a reference to the platform rule that covers the item, instead of the item's own rule (the item's rule when none covers it whole).
        :param expires_at: RFC 3339, in the future."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/accept",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
                    "item_key": item_key,
                },
                json_body=to_json_value(
                    AcceptEgressItemRequest(
                        as_reference=as_reference,
                        comment=comment,
                        expires_at=expires_at,
                    ),
                    AcceptEgressItemRequest,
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
        return decode_response(response, EgressItemDto)

    def escalate(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        item_key: str,
        *,
        comment: str | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressItemDto:
        """Escalate an item the platform does not offer to the cockpit."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/escalate",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
                    "item_key": item_key,
                },
                json_body=to_json_value(
                    EscalateEgressItemRequest(
                        comment=comment,
                    ),
                    EscalateEgressItemRequest,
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
        return decode_response(response, EgressItemDto)

    def refuse(
        self,
        organization_id: UUID,
        harbor_id: UUID,
        list_name: str,
        item_key: str,
        *,
        comment: str,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> EgressItemDto:
        """Refuse an item, with a comment the list's managers read."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/egress/reviews/{harbor_id}/{list_name}/{item_key}/refuse",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "harbor_id": encode_path_param(
                        "harbor_id", harbor_id, "simple", False
                    ),
                    "list_name": list_name,
                    "item_key": item_key,
                },
                json_body=to_json_value(
                    RefuseEgressItemRequest(
                        comment=comment,
                    ),
                    RefuseEgressItemRequest,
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
        return decode_response(response, EgressItemDto)


class EgressReviewsWithRawResponse:
    """The methods of :class:`EgressReviews`, returning an :class:`APIResponse`."""

    def __init__(self, resource: EgressReviews) -> None:
        self.list = to_raw_response_wrapper(resource.list)
        self.accept = to_raw_response_wrapper(resource.accept)
        self.escalate = to_raw_response_wrapper(resource.escalate)
        self.refuse = to_raw_response_wrapper(resource.refuse)
