# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CustomDomainTargetResponse(BaseModel):
    """The DNS record value tenants point custom domains at."""

    record_type: str
    """Always `"A"`."""

    value: str
    """IPv4 address of the cluster ingress."""
