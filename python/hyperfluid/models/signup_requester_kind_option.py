# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SignupRequesterKindOption(BaseModel):
    """One choice of "You are signing up as". Stored, offered publicly and read by
    the cockpit in this one shape."""

    asks_org_name: bool
    """Whether picking this option makes the organization name required."""

    key: str
    """Stored on the request as `requester_kind`; stable across renames."""

    label: str
    """1 to 60 characters."""
