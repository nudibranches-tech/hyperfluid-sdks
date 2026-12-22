# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SecurityRuleChangedLog(BaseModel):
    """Audit payload for a change of one of the organization's own security rules. Values are
    written as text (`24`, `true`…) so the event enum keeps its `Eq` derive."""

    previous: str
    """The value that applied before the change (the organization's, the platform default or
    the built-in one)."""

    rule: str
    """The rule's key, for example `llm_async_retention_hours`."""

    value: str
    """The organization's own value after the change."""
