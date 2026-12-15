# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PreviewFrameView(BaseModel):
    """What the Preview's app answers about being framed: the page frames it unless these refuse."""

    checked_at: datetime

    error: str | None = None
    """Why it could not be asked."""

    frame_ancestors: str | None = None
    """The `frame-ancestors` directive of its `Content-Security-Policy`, as sent."""

    status: int | None = None
    """The status `GET /` answered with; absent when it was not asked or not reached."""

    url: str | None = None
    """The Preview's address, when it runs."""

    x_frame_options: str | None = None
    """The `X-Frame-Options` header, as sent."""
