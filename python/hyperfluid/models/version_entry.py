# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .platform import Platform


@dataclasses.dataclass(kw_only=True)
class VersionEntry(BaseModel):
    """The `VersionEntry` object."""

    platforms: list[Platform]

    protocols: list[str]

    version: str
