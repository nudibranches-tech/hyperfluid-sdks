# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .user_attributes_entry import UserAttributesEntry


@dataclasses.dataclass(kw_only=True)
class OrgUserAttributesResponse(BaseModel):
    """Response for organization-wide user attributes (grouped by user)."""

    users: list[UserAttributesEntry]
    """Map of user_id to their attributes."""
