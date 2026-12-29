# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TagCertificationRequirement(BaseModel):
    """What the platform tag vocabulary requires for one tag."""

    certifications: list[str]
    """Certifications a site needs to serve a request carrying the tag."""

    tag: str
