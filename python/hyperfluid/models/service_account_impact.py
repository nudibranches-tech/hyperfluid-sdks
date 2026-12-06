# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .person_name import PersonName


@dataclasses.dataclass(kw_only=True)
class ServiceAccountImpact(BaseModel):
    """The service account a `service_account_access` request is for."""

    can_act_as: int
    """Members who can use the account's credentials or change it."""

    id: UUID

    name: str

    within_sponsor_access: bool
    """Today's allows of the sponsor cover everything the request asks, for
    as long as it asks."""

    sponsor: PersonName | None = None
