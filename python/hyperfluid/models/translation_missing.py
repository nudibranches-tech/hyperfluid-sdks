# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TranslationMissing(BaseModel):
    """A locale key a declared language lacks, or a Term that does not say a declared language."""

    language: str

    screens: list[str]
    """The Screens whose renders show the key's text, when known."""

    key: str | None = None
    """The locale key; absent for a Term."""

    term: str | None = None
    """The Term id; absent for a locale key."""
