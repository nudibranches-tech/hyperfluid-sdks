# this file is @generated
"""List invitations API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    OrganizationInvitation,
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
)


class AsyncListInvitations(ApiBaseAsync):
    """List invitations API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncListInvitationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncListInvitationsWithRawResponse(self)

    async def list_organization_invitations(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[OrganizationInvitation]:
        """`GET /api/v1/organizations/{organization_id}/invitations`."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/invitations",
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
        return decode_response(response, list[OrganizationInvitation])


class AsyncListInvitationsWithRawResponse:
    """The methods of :class:`AsyncListInvitations`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncListInvitations) -> None:
        self.list_organization_invitations = async_to_raw_response_wrapper(
            resource.list_organization_invitations
        )


class ListInvitations(ApiBaseSync):
    """List invitations API."""

    @property
    def with_raw_response(self) -> ListInvitationsWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ListInvitationsWithRawResponse(self)

    def list_organization_invitations(
        self,
        organization_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> list[OrganizationInvitation]:
        """`GET /api/v1/organizations/{organization_id}/invitations`."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/invitations",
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
        return decode_response(response, list[OrganizationInvitation])


class ListInvitationsWithRawResponse:
    """The methods of :class:`ListInvitations`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ListInvitations) -> None:
        self.list_organization_invitations = to_raw_response_wrapper(
            resource.list_organization_invitations
        )
