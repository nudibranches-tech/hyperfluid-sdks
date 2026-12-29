# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class WorkloadEgress(BaseModel):
    """The egress lists attached to a workload."""

    allowlists: list[str] | None = None
    """Names of `EgressAllowlist` objects of the workload's environment."""


class WorkloadEgressParam(t.TypedDict, total=False):
    """The JSON of :class:`WorkloadEgress` as a dict, keyed by its JSON names: methods take either."""

    allowlists: list[str]
    """Names of `EgressAllowlist` objects of the workload's environment."""
