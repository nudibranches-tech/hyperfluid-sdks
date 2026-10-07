# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CustomDomainDnsRecord(BaseModel):
    """The `CustomDomainDnsRecord` object."""

    name: str
    """Record name to create — the FQDN itself."""

    record_type: str
    """Always `"A"`."""

    value: str
    """Value to point it at: the platform ingress address."""
