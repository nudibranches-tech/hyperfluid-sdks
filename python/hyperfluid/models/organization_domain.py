# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OrganizationDomain(BaseModel):
    """The `OrganizationDomain` object."""

    name: str

    verification_record_name: str
    """DNS TXT record proving the domain: name and value to publish."""

    verification_record_value: str

    verified: bool
