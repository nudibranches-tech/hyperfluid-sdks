# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VettedBaseResponse(BaseModel):
    """A single base image the picker may offer: vetted and not retired."""

    image: str
    """Fully-qualified image reference."""
