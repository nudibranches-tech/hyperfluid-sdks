# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .invitation_delivery import InvitationDelivery, InvitationDeliveryLiteral


@dataclasses.dataclass(kw_only=True)
class CreateInvitationRequest(BaseModel):
    """The `CreateInvitationRequest` object."""

    email: str

    delivery: InvitationDelivery | InvitationDeliveryLiteral | None = None

    role_id: UUID | None | Unset = UNSET


class _CreateInvitationRequestParamRequired(t.TypedDict):
    email: str


class CreateInvitationRequestParam(_CreateInvitationRequestParamRequired, total=False):
    """The JSON of :class:`CreateInvitationRequest` as a dict, keyed by its JSON names: methods take either."""

    delivery: InvitationDelivery | InvitationDeliveryLiteral

    role_id: UUID | None
