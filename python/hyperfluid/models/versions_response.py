# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .version_entry import VersionEntry


@dataclasses.dataclass(kw_only=True)
class VersionsResponse(BaseModel):
    """The `VersionsResponse` object."""

    versions: list[VersionEntry]
