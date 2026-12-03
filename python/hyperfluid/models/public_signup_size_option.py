# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PublicSignupSizeOption(BaseModel):
    """One size option as an anonymous visitor sees it: no plan information."""

    description: str

    key: str
    """Stored on the request as `requested_size`; shown uppercased as a badge."""

    title: str
