# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .fact_origin import FactOrigin


@dataclasses.dataclass(kw_only=True)
class ArchVolume(BaseModel):
    """A disk attached to a part."""

    backed_up: bool
    """Whether anything backs it up. Nothing does today: "Backups: none"."""

    declared_in: FactOrigin

    mount_path: str

    name: str

    part: str

    size: str | None = None

    size_from: FactOrigin | None = None
