# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .trino_resource_group import TrinoResourceGroup
    from .trino_resource_group_selector import TrinoResourceGroupSelector


@dataclasses.dataclass(kw_only=True)
class TrinoResourceGroups(BaseModel):
    """Resource groups and the ordered selectors that assign queries to them."""

    groups: list[TrinoResourceGroup] | None = None
    """Groups, addressed by dotted path. A group whose name contains a dot
    declares its parent: `global.batch` is a sub-group of `global`."""

    selectors: list[TrinoResourceGroupSelector] | None = None
    """Selectors, in evaluation order. Trino takes the first that matches, so
    this order is the configuration and must be preserved verbatim."""
