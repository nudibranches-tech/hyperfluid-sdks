# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .draft_version import DraftVersion


@dataclasses.dataclass(kw_only=True)
class DraftEventVersionVariant(BaseModel):
    """A version of the app the draft is sliced into (version 1 is the one to try first). A
    version written again replaces the one of its number."""

    type: t.Literal["version"] = "version"

    version: DraftVersion
