# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetServiceAccountAttributesRequest(BaseModel):
    """Replaces the account's whole attribute set."""

    attributes: list[str]
    """Attributes in `namespace::value` format.
    Example: `["region::occitanie", "department::sales"]`"""
