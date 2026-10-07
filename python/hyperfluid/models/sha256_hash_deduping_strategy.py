# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Sha256HashDedupingStrategy(BaseModel):
    """The `Sha256HashDedupingStrategy` object."""

    flatten: bool
    """Whether to flatten directory structure (true) or preserve it (false)"""

    length: int
    """Number of characters from SHA256 hash to use as suffix"""
