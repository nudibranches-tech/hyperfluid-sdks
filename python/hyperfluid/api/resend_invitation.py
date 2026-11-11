# this file is @generated
"""Resend invitation API."""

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


class AsyncResendInvitation(ApiBaseAsync):
    """Resend invitation API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncResendInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncResendInvitationWithRawResponse(self)

    async def resend_organization_invitation(
        self,
        organization_id: UUID,
        invitation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationInvitation:
        """`POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend",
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
        return decode_response(response, OrganizationInvitation)


class AsyncResendInvitationWithRawResponse:
    """The methods of :class:`AsyncResendInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncResendInvitation) -> None:
        self.resend_organization_invitation = async_to_raw_response_wrapper(
            resource.resend_organization_invitation
        )


class ResendInvitation(ApiBaseSync):
    """Resend invitation API."""

    @property
    def with_raw_response(self) -> ResendInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return ResendInvitationWithRawResponse(self)

    def resend_organization_invitation(
        self,
        organization_id: UUID,
        invitation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> OrganizationInvitation:
        """`POST /api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/invitations/{invitation_id}/resend",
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
        return decode_response(response, OrganizationInvitation)


class ResendInvitationWithRawResponse:
    """The methods of :class:`ResendInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: ResendInvitation) -> None:
        self.resend_organization_invitation = to_raw_response_wrapper(
            resource.resend_organization_invitation
        )
