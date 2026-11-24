# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ValidationPlan(BaseModel):
    """The `ValidationPlan` object."""

    deployment: str | None = None

    local: str | None = None
