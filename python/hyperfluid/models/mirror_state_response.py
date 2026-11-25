# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mirror_image_body import MirrorImageBody
    from .mirror_run_response import MirrorRunResponse


@dataclasses.dataclass(kw_only=True)
class MirrorStateResponse(BaseModel):
    """The `MirrorStateResponse` object."""

    images: list[MirrorImageBody]

    last_run: MirrorRunResponse | None = None

    schedule: str | None = None
