# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .contextual_restriction_response import ContextualRestrictionResponse


@dataclasses.dataclass(kw_only=True)
class ListContextualRestrictionsResponse(BaseModel):
    """Response for list of contextual restrictions."""

    restrictions: list[ContextualRestrictionResponse]
