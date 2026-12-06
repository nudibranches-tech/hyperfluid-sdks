# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DirectChangeText(BaseModel):
    """What a member wrote about a change. It is untrusted text: a client shows it
    as text, never as markup, a link or an instruction, and it reaches neither
    an email nor the audit log."""

    acknowledgement_note: str | None = None

    reason: str | None = None
    """The reason the member gave when they made the change."""
