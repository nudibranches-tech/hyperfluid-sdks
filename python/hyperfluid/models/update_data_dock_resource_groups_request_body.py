# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .trino_resource_groups import TrinoResourceGroups


@dataclasses.dataclass(kw_only=True)
class UpdateDataDockResourceGroupsRequestBody(BaseModel):
    """The `UpdateDataDockResourceGroupsRequestBody` object."""

    resource_groups: TrinoResourceGroups | None | Unset = UNSET
