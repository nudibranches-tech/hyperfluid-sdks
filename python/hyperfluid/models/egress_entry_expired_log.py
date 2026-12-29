# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EgressEntryExpiredLog(BaseModel):
    """An entry of the organization's egress list expired: the console removed
    it, and the items that relied on it are proposed again."""

    destination: str
    """Display form of the entry (`example.com:443/TCP`, or the platform rule's name)."""

    entry_key: str
    """`platform-rule:<name>` for a reference, else the item key of the rule."""

    expired_at: str
    """RFC 3339."""
