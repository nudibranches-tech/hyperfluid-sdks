# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class PatchDataDockCatalogRequest(BaseModel):
    """Body of `PATCH /api/v1/data-docks/{data_dock_id}/catalogs/{catalog_name}`:
    only the catalog's attached egress lists are editable."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET


class PatchDataDockCatalogRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`PatchDataDockCatalogRequest` as a dict, keyed by its JSON names: methods take either."""

    egress: WorkloadEgress | WorkloadEgressParam | None
