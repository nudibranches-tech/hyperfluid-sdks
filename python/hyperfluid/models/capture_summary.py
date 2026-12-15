# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .capture_mode import CaptureMode
    from .capture_status import CaptureStatus


@dataclasses.dataclass(kw_only=True)
class CaptureSummary(BaseModel):
    """A Build's capture as the Build shows it (`BuildView.capture`): "Capture · 8 renders · 1
    finding", "Capture failed", or "Not captured · <why>"."""

    findings: int
    """Check findings over every render."""

    mode: CaptureMode

    not_captured: int
    """Screen-states not rendered (no sign-in, no fixture, not found), each with its reason."""

    renders: int
    """Renders taken."""

    requested_at: datetime

    screens: int
    """Screens rendered."""

    status: CaptureStatus

    captured_at: datetime | None = None
    """When the results were kept."""

    error: str | None = None
    """Why it failed or was not taken, in words."""

    report: str | None = None
    """What the job said of itself (the commit status `yggdrasil/capture`)."""
