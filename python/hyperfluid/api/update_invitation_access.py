# this file is @generated
"""Update invitation access API."""

from __future__ import annotations

import typing as t
from uuid import UUID

from .. import models as _models
from ..models import (
    InvitationAccessRequest,
    InvitationRoleAssignment,
    UpdatedInvitationAccess,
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
        InvitationRoleAssignmentParam,
    )


class AsyncUpdateInvitationAccess(ApiBaseAsync):
    """Update invitation access API, for asyncio."""

    @property
    def with_raw_response(self) -> AsyncUpdateInvitationAccessWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return AsyncUpdateInvitationAccessWithRawResponse(self)

    async def update_organization_invitation_access(
        self,
        organization_id: UUID,
        invitation_id: UUID,
        *,
        allow_empty: bool | None = None,
        assignments: t.Sequence[
            InvitationRoleAssignment | InvitationRoleAssignmentParam
        ]
        | None = None,
        group_ids: list[UUID] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UpdatedInvitationAccess:
        """Replaces the whole access of a pending invitation. Rows that stay keep their author;
        removing a row is always allowed, adding one needs the rights to give it. A legacy
        invitation becomes explicit: the list sent is all it will give from then on.

        Widening a `link` invitation (a row, an environment or a group added) replaces its token:
        the old link stops working, and `invite_url` carries the new one when the editor may hand
        out every row, otherwise it is `null` and `token_rotated` is true.

        :param allow_empty: Must be true to send no role and no group: an invitation that gives nothing is a member with no access.
        :param assignments: At most 20; a role appears at most once.
        :param group_ids: At most 20 groups of the organization."""
        response = await self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/invitations/{invitation_id}/access",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "invitation_id": encode_path_param(
                        "invitation_id", invitation_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    InvitationAccessRequest(
                        allow_empty=allow_empty,
                        assignments=assignments,
                        group_ids=group_ids,
                    ),
                    InvitationAccessRequest,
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
        return decode_response(response, UpdatedInvitationAccess)


class AsyncUpdateInvitationAccessWithRawResponse:
    """The methods of :class:`AsyncUpdateInvitationAccess`, returning an :class:`APIResponse`."""

    def __init__(self, resource: AsyncUpdateInvitationAccess) -> None:
        self.update_organization_invitation_access = async_to_raw_response_wrapper(
            resource.update_organization_invitation_access
        )


class UpdateInvitationAccess(ApiBaseSync):
    """Update invitation access API."""

    @property
    def with_raw_response(self) -> UpdateInvitationAccessWithRawResponse:
        """These methods, returning an :class:`APIResponse` with the status and headers."""
        return UpdateInvitationAccessWithRawResponse(self)

    def update_organization_invitation_access(
        self,
        organization_id: UUID,
        invitation_id: UUID,
        *,
        allow_empty: bool | None = None,
        assignments: t.Sequence[
            InvitationRoleAssignment | InvitationRoleAssignmentParam
        ]
        | None = None,
        group_ids: list[UUID] | None = None,
        extra_headers: t.Mapping[str, str] | None = None,
        extra_query: t.Mapping[str, object] | None = None,
        extra_body: t.Mapping[str, object] | None = None,
        timeout: Timeout | Unset = UNSET,
        max_retries: int | None = None,
    ) -> UpdatedInvitationAccess:
        """Replaces the whole access of a pending invitation. Rows that stay keep their author;
        removing a row is always allowed, adding one needs the rights to give it. A legacy
        invitation becomes explicit: the list sent is all it will give from then on.

        Widening a `link` invitation (a row, an environment or a group added) replaces its token:
        the old link stops working, and `invite_url` carries the new one when the editor may hand
        out every row, otherwise it is `null` and `token_rotated` is true.

        :param allow_empty: Must be true to send no role and no group: an invitation that gives nothing is a member with no access.
        :param assignments: At most 20; a role appears at most once.
        :param group_ids: At most 20 groups of the organization."""
        response = self._request(
            ApiRequest(
                method="put",
                path="/api/v1/organizations/{organization_id}/invitations/{invitation_id}/access",
                path_params={
                    "organization_id": encode_path_param(
                        "organization_id", organization_id, "simple", False
                    ),
                    "invitation_id": encode_path_param(
                        "invitation_id", invitation_id, "simple", False
                    ),
                },
                json_body=to_json_value(
                    InvitationAccessRequest(
                        allow_empty=allow_empty,
                        assignments=assignments,
                        group_ids=group_ids,
                    ),
                    InvitationAccessRequest,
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
        return decode_response(response, UpdatedInvitationAccess)


class UpdateInvitationAccessWithRawResponse:
    """The methods of :class:`UpdateInvitationAccess`, returning an :class:`APIResponse`."""

    def __init__(self, resource: UpdateInvitationAccess) -> None:
        self.update_organization_invitation_access = to_raw_response_wrapper(
            resource.update_organization_invitation_access
        )
