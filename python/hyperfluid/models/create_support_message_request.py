# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateSupportMessageRequest(BaseModel):
    """A tenant reply. Deliberately just a body: there is no field a tenant could
    set that would make this message invisible to themselves."""

    body_markdown: str
