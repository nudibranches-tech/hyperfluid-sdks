# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .config_key_view import ConfigKeyView
    from .removal import Removal
    from .ygg_resource_kind import YggResourceKind


@dataclasses.dataclass(kw_only=True)
class ResourceKindView(BaseModel):
    """One kind of the registry, as a person adding a resource reads it."""

    attachable: bool
    """An existing organization resource may be attached instead of having one made."""

    config: list[ConfigKeyView]

    kind: YggResourceKind

    offered: bool
    """The organization has what the kind needs: a resource of it may be added."""

    removal: Removal

    summary: str

    feature: str | None = None
    """The organization feature it needs, by its name, when one does."""
