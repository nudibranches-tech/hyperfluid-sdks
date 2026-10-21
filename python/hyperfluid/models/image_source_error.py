# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resolve_failure_reason import ResolveFailureReason


@dataclasses.dataclass(kw_only=True)
class ImageSourceError(BaseModel):
    """Why a check produced no image."""

    message: str

    reason: ResolveFailureReason
