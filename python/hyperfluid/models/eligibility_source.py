# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .eligibility_via import EligibilityVia


@dataclasses.dataclass(kw_only=True)
class EligibilitySource(BaseModel):
    """The `EligibilitySource` object."""

    name: str
    """The role or group name; the permission key for a direct grant."""

    via: EligibilityVia
