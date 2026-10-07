# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .atlas_entry import AtlasEntry


@dataclasses.dataclass(kw_only=True)
class AtlasWorkspace(BaseModel):
    """The `AtlasWorkspace` object."""

    caller_id: UUID
    """Database user id, distinct from the authentication provider's subject."""

    can_publish: bool

    entries: list[AtlasEntry]
