# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateDomainVerificationRequestBody(BaseModel):
    """The `CreateDomainVerificationRequestBody` object."""

    apex: str
    """Apex domain to verify ownership of, e.g. `acme.com`. Must be a lowercase
    fully-qualified domain name; immutable after creation."""
