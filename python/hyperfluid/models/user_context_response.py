# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UserContextResponse(BaseModel):
    """Response for user context."""

    attribute_sources: dict[str, str]
    """Maps attribute names to the provider name that supplied them."""

    attributes: t.Any

    user_id: str
