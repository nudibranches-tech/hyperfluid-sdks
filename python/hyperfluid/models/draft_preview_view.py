# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .draft_preview import DraftPreview


@dataclasses.dataclass(kw_only=True)
class DraftPreviewView(BaseModel):
    """The live draft of a Change for the caller, when there is one."""

    draft_preview: DraftPreview | None = None
