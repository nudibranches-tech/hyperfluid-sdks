# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .extension_ensure import ExtensionEnsure


@dataclasses.dataclass(kw_only=True)
class DeclaredExtension(BaseModel):
    """What the tenant declared for one extension."""

    ensure: ExtensionEnsure

    version: str | None = None
    """Pinned version; absent when the tenant takes the image's."""
