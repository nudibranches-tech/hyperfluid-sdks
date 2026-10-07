# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UserAttributesEntry(BaseModel):
    """Entry for a single user's attributes."""

    attributes: list[str]
    """List of attributes in `namespace::value` format."""

    user_id: UUID
    """User ID."""
