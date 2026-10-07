# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .custom_domain_dns_record import CustomDomainDnsRecord
    from .custom_domain_holder import CustomDomainHolder


@dataclasses.dataclass(kw_only=True)
class CustomDomainAvailabilityResponse(BaseModel):
    """The `CustomDomainAvailabilityResponse` object."""

    available: bool
    """True when the FQDN is well-formed, unclaimed, and covered by a verified domain —
    i.e. assigning it now would succeed."""

    fqdn: str
    """The normalised FQDN the rest of the response describes."""

    ownership_verified: bool
    """True when a `Verified` domain in this organization covers the FQDN."""

    dns_record: CustomDomainDnsRecord | None = None

    holder: CustomDomainHolder | None = None

    reason: str | None = None
    """Why the FQDN cannot be used, when `available` is false."""

    required_apex: str | None = None
    """Domain the organization needs to verify to use this FQDN, when it has not."""

    verified_by_apex: str | None = None
    """The verified domain covering the FQDN, when there is one."""
