# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class UpdateDevWorkstationNetworkRequest(BaseModel):
    """Update of a workstation's egress settings: the egress lists of its
    environment attached to it. `egress` absent leaves them
    unchanged; present replaces them (an empty list detaches every list)."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET


class UpdateDevWorkstationNetworkRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateDevWorkstationNetworkRequest` as a dict, keyed by its JSON names: methods take either."""

    egress: WorkloadEgress | WorkloadEgressParam | None
