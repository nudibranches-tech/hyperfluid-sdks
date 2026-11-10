# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateDomainVerificationRequestBody(BaseModel):
    """The `CreateDomainVerificationRequestBody` object."""

    apex: str
    """Apex domain to verify ownership of, e.g. `acme.com`. Must be a lowercase
    fully-qualified domain name; immutable after creation."""


class CreateDomainVerificationRequestBodyParam(t.TypedDict):
    """The JSON of :class:`CreateDomainVerificationRequestBody` as a dict, keyed by its JSON names: methods take either."""

    apex: str
    """Apex domain to verify ownership of, e.g. `acme.com`. Must be a lowercase
    fully-qualified domain name; immutable after creation."""
