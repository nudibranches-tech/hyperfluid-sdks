# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .observed_flow import ObservedFlow


@dataclasses.dataclass(kw_only=True)
class ObservedFlows(BaseModel):
    """The `ObservedFlows` object."""

    available: bool
    """`false` when network flows are not collected on this platform: show "not available" rather
    than an empty flow list."""

    flows: list[ObservedFlow]

    window: str
