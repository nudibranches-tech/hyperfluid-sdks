# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .trino_resource_groups import TrinoResourceGroups


@dataclasses.dataclass(kw_only=True)
class DataDockResourceGroupsResponse(BaseModel):
    """The `DataDockResourceGroupsResponse` object."""

    catch_all_group: str
    """Name of the platform-owned group that catches every query no user
    selector matched."""

    resource_groups: TrinoResourceGroups | None = None
