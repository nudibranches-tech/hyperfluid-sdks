# this file is @generated
"""Revoke invitation API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..serialization import UNSET, Unset
from ._response import async_to_raw_response_wrapper, to_raw_response_wrapper
from .common import (
    ApiBaseAsync,
    ApiBaseSync,
    ApiRequest,
    Timeout,
    encode_path_param,
)


class AsyncRevokeInvitation(ApiBaseAsync):
    """Revoke invitation API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncRevokeInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncRevokeInvitationWithRawResponse(self)

    async def revoke_invitation(
        self,
        organization_id: UUID,
        invitation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/invitations/{invitation_id}`."""
        await self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/invitations/{invitation_id}",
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


class AsyncRevokeInvitationWithRawResponse:
    """The methods of :class:`AsyncRevokeInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncRevokeInvitation) -> None:
        self.revoke_invitation = async_to_raw_response_wrapper(
            resource.revoke_invitation
        )


class RevokeInvitation(ApiBaseSync):
    """Revoke invitation API."""

    @property
    def with_raw_response(self) -> RevokeInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return RevokeInvitationWithRawResponse(self)

    def revoke_invitation(
        self,
        organization_id: UUID,
        invitation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> None:
        """`DELETE /api/v1/organizations/{organization_id}/invitations/{invitation_id}`."""
        self._request(
            ApiRequest(
                method="delete",
                path="/api/v1/organizations/{organization_id}/invitations/{invitation_id}",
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


class RevokeInvitationWithRawResponse:
    """The methods of :class:`RevokeInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: RevokeInvitation) -> None:
        self.revoke_invitation = to_raw_response_wrapper(resource.revoke_invitation)
