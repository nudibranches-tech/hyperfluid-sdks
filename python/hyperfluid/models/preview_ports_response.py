# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .preview_port import PreviewPort
    from .skipped_preview_port import SkippedPreviewPort


@dataclasses.dataclass(kw_only=True)
class PreviewPortsResponse(BaseModel):
    """Declared ports first, in their configured order, then detected-only ports
    ascending. The picker defaults to the first entry, so this ordering is part
    of the contract."""

    ports: list[PreviewPort]

    skipped: list[SkippedPreviewPort]
