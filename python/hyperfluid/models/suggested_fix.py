# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .fix_target import FixTarget
    from .resource_ref import ResourceRef


@dataclasses.dataclass(kw_only=True)
class SuggestedFix(BaseModel):
    """The `SuggestedFix` object."""

    resource: ResourceRef

    target: FixTarget

    text: str
    """At most 200 characters."""
