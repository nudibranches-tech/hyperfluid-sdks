# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class StyleDefaults(BaseModel):
    """What the Yggdrasil UI ships, parsed from its `tokens.css` ([`values::StyleDefaults::shipped`])."""

    colors: dict[str, str]

    density_pct: int

    font_stack: str

    radius_px: int
