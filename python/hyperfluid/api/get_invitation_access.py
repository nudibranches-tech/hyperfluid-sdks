# this file is @generated
"""Get invitation access API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    InvitationAccessView,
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


class AsyncGetInvitationAccess(ApiBaseAsync):
    """Get invitation access API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncGetInvitationAccessWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncGetInvitationAccessWithRawResponse(self)

    async def retrieve_organization_invitation_access(
        self,
        organization_id: UUID,
        invitation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InvitationAccessView:
        """What an invitation will give, whole: every environment of every role, with its id, name
        and slug, and every group. A legacy invitation shows its `role_id` as one
        organization-wide row."""
        response = await self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/invitations/{invitation_id}/access",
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
        return decode_response(response, InvitationAccessView)


class AsyncGetInvitationAccessWithRawResponse:
    """The methods of :class:`AsyncGetInvitationAccess`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncGetInvitationAccess) -> None:
        self.retrieve_organization_invitation_access = async_to_raw_response_wrapper(
            resource.retrieve_organization_invitation_access
        )


class GetInvitationAccess(ApiBaseSync):
    """Get invitation access API."""

    @property
    def with_raw_response(self) -> GetInvitationAccessWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return GetInvitationAccessWithRawResponse(self)

    def retrieve_organization_invitation_access(
        self,
        organization_id: UUID,
        invitation_id: UUID,
        *,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> InvitationAccessView:
        """What an invitation will give, whole: every environment of every role, with its id, name
        and slug, and every group. A legacy invitation shows its `role_id` as one
        organization-wide row."""
        response = self._request(
            ApiRequest(
                method="get",
                path="/api/v1/organizations/{organization_id}/invitations/{invitation_id}/access",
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
        return decode_response(response, InvitationAccessView)


class GetInvitationAccessWithRawResponse:
    """The methods of :class:`GetInvitationAccess`, returning an :class:`APIResponse`."""

    def __init__(self, resource: GetInvitationAccess) -> None:
        self.retrieve_organization_invitation_access = to_raw_response_wrapper(
            resource.retrieve_organization_invitation_access
        )
