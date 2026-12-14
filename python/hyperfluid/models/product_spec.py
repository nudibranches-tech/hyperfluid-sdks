# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .journey import Journey
    from .spec_role import SpecRole
    from .term import Term


@dataclasses.dataclass(kw_only=True)
class ProductSpec(BaseModel):
    """The human-facing half of a product's Spec that is not a feature's: its Roles, Journeys and
    Vocabulary, and the languages it speaks."""

    journeys: list[Journey] | None = None

    languages: list[str] | None = None
    """The languages the product declares (`languages: [en, fr]` in `project.md`'s front matter)."""

    roles: list[SpecRole] | None = None

    terms: list[Term] | None = None
