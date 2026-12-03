# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SignupIntendedUseOption(BaseModel):
    """One choice of "How do you plan to use the trial?". Stored, offered publicly
    and read by the cockpit in this one shape."""

    key: str
    """Stored on the request as `intended_use`; stable across renames."""

    label: str
    """1 to 60 characters."""
