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
    """`false` when Hubble metrics are absent (Cilium not installed, or the
    dev cluster's Hubble metrics aren't scraped) — the UI degrades to
    "not available" rather than showing an empty (and misleadingly
    reassuring) flow list."""

    flows: list[ObservedFlow]

    window: str
