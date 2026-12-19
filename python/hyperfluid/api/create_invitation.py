# this file is @generated
"""Create invitation API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    CreateInvitationRequest,
    InvitationAccessRequest,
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
    from ..models import (
        InvitationAccessRequestParam,
    )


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
        access: InvitationAccessRequest
        | InvitationAccessRequestParam
        | None
        | Unset = UNSET,
        delivery: InvitationDelivery | InvitationDeliveryLiteral | None = None,
        role_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IssuedInvitation:
        """`POST /api/v1/organizations/{organization_id}/invitations`.

        :param role_id: Deprecated, sent only when `access` is absent: the one organization-wide role of the previous format, or the default role when empty. With `access` it is a 422."""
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
                        access=access,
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
        access: InvitationAccessRequest
        | InvitationAccessRequestParam
        | None
        | Unset = UNSET,
        delivery: InvitationDelivery | InvitationDeliveryLiteral | None = None,
        role_id: UUID | None | Unset = UNSET,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> IssuedInvitation:
        """`POST /api/v1/organizations/{organization_id}/invitations`.

        :param role_id: Deprecated, sent only when `access` is absent: the one organization-wide role of the previous format, or the default role when empty. With `access` it is a 422."""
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
                        access=access,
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
