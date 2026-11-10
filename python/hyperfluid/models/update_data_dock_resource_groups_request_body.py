# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .trino_resource_groups import TrinoResourceGroups, TrinoResourceGroupsParam


@dataclasses.dataclass(kw_only=True)
class UpdateDataDockResourceGroupsRequestBody(BaseModel):
    """The `UpdateDataDockResourceGroupsRequestBody` object."""

    resource_groups: TrinoResourceGroups | TrinoResourceGroupsParam | None | Unset = (
        UNSET
    )


class UpdateDataDockResourceGroupsRequestBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateDataDockResourceGroupsRequestBody` as a dict, keyed by its JSON names: methods take either."""

    resource_groups: TrinoResourceGroups | TrinoResourceGroupsParam | None
