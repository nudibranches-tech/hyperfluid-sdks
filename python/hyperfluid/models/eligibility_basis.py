# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .eligibility_source import EligibilitySource


@dataclasses.dataclass(kw_only=True)
class EligibilityBasis(BaseModel):
    """Why the viewer may decide."""

    keys: list[str]
    """What the viewer must hold to decide this request."""

    permanent: bool
    """The viewer holds all of it with no end."""

    via: list[EligibilitySource]
