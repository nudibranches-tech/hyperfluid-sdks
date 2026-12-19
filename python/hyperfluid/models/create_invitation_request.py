# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .invitation_access_request import (
        InvitationAccessRequest,
        InvitationAccessRequestParam,
    )
    from .invitation_delivery import InvitationDelivery, InvitationDeliveryLiteral


@dataclasses.dataclass(kw_only=True)
class CreateInvitationRequest(BaseModel):
    """The `CreateInvitationRequest` object."""

    email: str

    access: InvitationAccessRequest | InvitationAccessRequestParam | None | Unset = (
        UNSET
    )

    delivery: InvitationDelivery | InvitationDeliveryLiteral | None = None

    role_id: UUID | None | Unset = UNSET
    """Deprecated, sent only when `access` is absent: the one organization-wide role of the
    previous format, or the default role when empty. With `access` it is a 422."""


class _CreateInvitationRequestParamRequired(t.TypedDict):
    email: str


class CreateInvitationRequestParam(_CreateInvitationRequestParamRequired, total=False):
    """The JSON of :class:`CreateInvitationRequest` as a dict, keyed by its JSON names: methods take either."""

    access: InvitationAccessRequest | InvitationAccessRequestParam | None

    delivery: InvitationDelivery | InvitationDeliveryLiteral

    role_id: UUID | None
    """Deprecated, sent only when `access` is absent: the one organization-wide role of the
    previous format, or the default role when empty. With `access` it is a 422."""
