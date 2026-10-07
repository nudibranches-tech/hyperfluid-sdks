# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AddServiceAccountAttributeRequest(BaseModel):
    """One attribute to add."""

    attribute: str
    """Attribute in `namespace::value` format, e.g. `region::occitanie`."""
