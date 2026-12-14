# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateNodeRequest(BaseModel):
    """Absent fields stay as they are."""

    clear_steward: bool | None = None

    name: str | None | Unset = UNSET

    owner_group_id: UUID | None | Unset = UNSET

    parent_id: UUID | None | Unset = UNSET
    """Moves a group or a product under this group."""

    steward_group_id: UUID | None | Unset = UNSET

    to_root: bool | None = None
    """Moves a group or a product to the root."""


class UpdateNodeRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateNodeRequest` as a dict, keyed by its JSON names: methods take either."""

    clear_steward: bool

    name: str | None

    owner_group_id: UUID | None

    parent_id: UUID | None
    """Moves a group or a product under this group."""

    steward_group_id: UUID | None

    to_root: bool
    """Moves a group or a product to the root."""
