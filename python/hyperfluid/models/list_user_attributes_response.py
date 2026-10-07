# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ListUserAttributesResponse(BaseModel):
    """Response containing a list of user attributes."""

    attributes: list[str]
    """List of attributes in `namespace::value` format."""
