# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SignOffView(BaseModel):
    """The release sign-off (ADR-0060 D13.5, "Validation" on the canvas): an approval of layer
    `release` on its `content_hash`, given while it runs on Staging. It may accept known failures."""

    accepted_failing: list[str]
    """The failing Examples the sign-off accepts ("1 failing: E-12, fix in C-215")."""

    at: datetime

    by: UUID

    content_hash: str

    no_second_person: bool
    """Given under Solo: no second person was asked for."""

    accepted_unchecked: list[str] | None = None
    """The Examples no Staging check ran, accepted explicitly by the person who signed off
    (decision D9 of the UX revision)."""

    checked: int | None = None

    examples: int | None = None
    """The Examples of the release, and how many a Staging check ran, when the sign-off was given."""
