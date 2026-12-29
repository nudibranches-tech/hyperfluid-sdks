# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class PatchRegistryProxyRequestBody(BaseModel):
    """Edit a registry proxy: only its attached egress lists."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET


class PatchRegistryProxyRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchRegistryProxyRequestBody` as a dict, keyed by its JSON names: methods take either."""

    egress: WorkloadEgress | WorkloadEgressParam | None
