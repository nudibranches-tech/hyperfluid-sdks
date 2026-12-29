# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PublicSignupPageCopy(BaseModel):
    """The public read: overrides already shaped as i18next resource bundles,
    keyed by console namespace (`signup`, `invite`, `system`) and nested exactly
    like the shipped locale files, so the SPA merges them in without mapping
    anything itself."""

    bundles: dict[str, t.Any]
    """`{ "signup": { "brand": { "tagline": "…" } } }`"""

    locale: str
