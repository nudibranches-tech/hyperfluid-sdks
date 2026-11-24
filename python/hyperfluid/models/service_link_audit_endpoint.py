# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ServiceLinkAuditEndpoint(BaseModel):
    """One end of an audited service link: the kind as its wire string, the name,
    and the UID of the live object the console authorised (`None` for the kinds
    whose objects the console does not pin)."""

    kind: str

    name: str

    uid: str | None = None
