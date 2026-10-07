# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .flow_direction import FlowDirection
    from .flow_verdict import FlowVerdict


@dataclasses.dataclass(kw_only=True)
class ObservedFlow(BaseModel):
    """The `ObservedFlow` object."""

    count: int

    declared: bool
    """`true` when this flow matches a `ServiceLink` pair or is intra-
    namespace traffic — i.e. it was expected, not just observed."""

    direction: FlowDirection

    peer_namespace: str

    peer_workload: str

    verdict: FlowVerdict
