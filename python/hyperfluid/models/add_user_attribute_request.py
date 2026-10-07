# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AddUserAttributeRequest(BaseModel):
    """Request to add a single attribute to a user."""

    attribute: str
    """Attribute in `namespace::value` format.
    Example: `"region::occitanie"`"""
