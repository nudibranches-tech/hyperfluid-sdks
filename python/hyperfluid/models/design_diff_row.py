# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .design_render import DesignRender
    from .diff_status import DiffStatus
    from .render_finding import RenderFinding


@dataclasses.dataclass(kw_only=True)
class DesignDiffRow(BaseModel):
    """One row of Change › Design."""

    changed: bool

    findings_fixed: list[RenderFinding]

    findings_new: list[RenderFinding]

    screen_id: str

    screen_key: str

    state: str

    status: DiffStatus

    width: int

    after: DesignRender | None = None

    before: DesignRender | None = None
