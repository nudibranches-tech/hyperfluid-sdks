# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessFacts(BaseModel):
    """Who may reach what the environment runs, against what the Spec's Access items ask."""

    sign_in: bool
    """A sign-in stands in front of the app. The only template has none: false until it does."""

    spec_access: int
    """The Access items of the Spec version the pinned release is made of: none is enforced while
    there is no sign-in."""
