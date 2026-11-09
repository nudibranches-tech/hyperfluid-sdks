# this file is @generated
"""Create invitation link API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    InvitationLink,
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


class AsyncCreateInvitationLink(ApiBaseAsync):
    """Create invitation link API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCreateInvitationLinkWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCreateInvitationLinkWithRawResponse(self)

    async def create_invitation_link(
        self,
        organization_id: UUID,
        invitation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InvitationLink:
        """Mint a shareable link for an existing invitation, for an invitee who can't
        receive the email. Nothing is sent. The invitation gets a new token, so
        any link emailed or copied before stops working."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/invitations/{invitation_id}/link",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "invitation_id": encode_path_param(
                        "invitation_id", invitation_id, "simple", False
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
        return decode_response(response, InvitationLink)


class AsyncCreateInvitationLinkWithRawResponse:
    """The methods of :class:`AsyncCreateInvitationLink`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCreateInvitationLink) -> None:
        self.create_invitation_link = async_to_raw_response_wrapper(
            resource.create_invitation_link
        )


class CreateInvitationLink(ApiBaseSync):
    """Create invitation link API."""

    @property
    def with_raw_response(self) -> CreateInvitationLinkWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CreateInvitationLinkWithRawResponse(self)

    def create_invitation_link(
        self,
        organization_id: UUID,
        invitation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InvitationLink:
        """Mint a shareable link for an existing invitation, for an invitee who can't
        receive the email. Nothing is sent. The invitation gets a new token, so
        any link emailed or copied before stops working."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/invitations/{invitation_id}/link",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "invitation_id": encode_path_param(
                        "invitation_id", invitation_id, "simple", False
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
        return decode_response(response, InvitationLink)


class CreateInvitationLinkWithRawResponse:
    """The methods of :class:`CreateInvitationLink`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CreateInvitationLink) -> None:
        self.create_invitation_link = to_raw_response_wrapper(
            resource.create_invitation_link
        )
