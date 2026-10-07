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
    selector matched.

    Surfaced so the console can render it as a fixed, non-removable last
    row. A query matching no selector is REFUSED by Trino, not left
    ungrouped, so a UI that hides this is a UI in which a user can build a
    configuration that rejects traffic without ever seeing why."""

    resource_groups: TrinoResourceGroups | None = None
