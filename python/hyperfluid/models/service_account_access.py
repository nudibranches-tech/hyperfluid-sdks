# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_line import AccessLine
    from .person_ref import PersonRef


@dataclasses.dataclass(kw_only=True)
class ServiceAccountAccess(BaseModel):
    """The access of a service account (ADR-0077 cycle 2, B14)."""

    can_act_as: list[PersonRef]
    """Members who can use the account's credentials or change it."""

    hidden_lines: int
    """Lines in environments the reader cannot read, counted and never listed."""

    lines: list[AccessLine]
