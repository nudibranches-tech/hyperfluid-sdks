# this file is @generated
"""Create invitation API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateInvitationRequest,
    InvitationDelivery,
    InvitationDeliveryLiteral,
    IssuedInvitation,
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
    pass


class AsyncCreateInvitation(ApiBaseAsync):
    """Create invitation API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncCreateInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncCreateInvitationWithRawResponse(self)

    async def create_organization_invitation(
        self,
        organization_id: UUID,
        *,
        email: str,
        delivery: InvitationDelivery | InvitationDeliveryLiteral | None = None,
        role_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IssuedInvitation:
        """`POST /api/v1/organizations/{organization_id}/invitations`."""
        response = await self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/invitations",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateInvitationRequest(
                        delivery=delivery,
                        email=email,
                        role_id=role_id,
                    ),
                    CreateInvitationRequest,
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
        return decode_response(response, IssuedInvitation)


class AsyncCreateInvitationWithRawResponse:
    """The methods of :class:`AsyncCreateInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncCreateInvitation) -> None:
        self.create_organization_invitation = async_to_raw_response_wrapper(
            resource.create_organization_invitation
        )


class CreateInvitation(ApiBaseSync):
    """Create invitation API."""

    @property
    def with_raw_response(self) -> CreateInvitationWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return CreateInvitationWithRawResponse(self)

    def create_organization_invitation(
        self,
        organization_id: UUID,
        *,
        email: str,
        delivery: InvitationDelivery | InvitationDeliveryLiteral | None = None,
        role_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IssuedInvitation:
        """`POST /api/v1/organizations/{organization_id}/invitations`."""
        response = self._request(
            ApiRequest(
                method="post",
                path="/api/v1/organizations/{organization_id}/invitations",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    CreateInvitationRequest(
                        delivery=delivery,
                        email=email,
                        role_id=role_id,
                    ),
                    CreateInvitationRequest,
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
        return decode_response(response, IssuedInvitation)


class CreateInvitationWithRawResponse:
    """The methods of :class:`CreateInvitation`, returning an :class:`APIResponse`."""

    def __init__(self, resource: CreateInvitation) -> None:
        self.create_organization_invitation = to_raw_response_wrapper(
            resource.create_organization_invitation
        )
