# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .trino_resource_group import TrinoResourceGroup, TrinoResourceGroupParam
    from .trino_resource_group_selector import (
        TrinoResourceGroupSelector,
        TrinoResourceGroupSelectorParam,
    )


@dataclasses.dataclass(kw_only=True)
class TrinoResourceGroups(BaseModel):
    """Resource groups and the ordered selectors that assign queries to them."""

    groups: list[TrinoResourceGroup] | None = None
    """Groups, addressed by dotted path. A group whose name contains a dot
    declares its parent: `global.batch` is a sub-group of `global`."""

    selectors: list[TrinoResourceGroupSelector] | None = None
    """Selectors, in evaluation order. Trino takes the first that matches, so
    this order is the configuration and must be preserved verbatim."""


class TrinoResourceGroupsParam(t.TypedDict, total=False):
    """The JSON of :class:`TrinoResourceGroups` as a dict, keyed by its JSON names: methods take either."""

    groups: t.Sequence[TrinoResourceGroup | TrinoResourceGroupParam]
    """Groups, addressed by dotted path. A group whose name contains a dot
    declares its parent: `global.batch` is a sub-group of `global`."""

    selectors: t.Sequence[TrinoResourceGroupSelector | TrinoResourceGroupSelectorParam]
    """Selectors, in evaluation order. Trino takes the first that matches, so
    this order is the configuration and must be preserved verbatim."""
