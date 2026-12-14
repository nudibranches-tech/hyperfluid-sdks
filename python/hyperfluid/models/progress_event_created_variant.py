# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .node import Node


@dataclasses.dataclass(kw_only=True)
class ProgressEventCreatedVariant(BaseModel):
    """The app exists, with its first version drafted when it has one."""

    node: Node

    type: t.Literal["created"] = "created"

    first_draft_id: UUID | None = None
    """The draft Change of version 1, when the app was made from a drafted Spec."""
