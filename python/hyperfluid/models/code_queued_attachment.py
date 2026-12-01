# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeQueuedAttachment(BaseModel):
    """An attachment of a queued message: its type and name, never its bytes."""

    mime: str

    filename: str | None = None
