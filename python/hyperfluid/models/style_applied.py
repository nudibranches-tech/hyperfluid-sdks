# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .change_ref import ChangeRef


@dataclasses.dataclass(kw_only=True)
class StyleApplied(BaseModel):
    """What `POST …/style/apply` answers: the Change that carries the Style (201), or the open one
    of the same version (200, `created: false`)."""

    change: ChangeRef

    created: bool

    ui_upgraded: bool
    """The product was on Yggdrasil UI 1.0 and moves to 1.1 in the same Change."""

    version: int

    build_id: UUID | None = None
    """The Build queued for the Change's head; `None` for an open Change that already had one."""
