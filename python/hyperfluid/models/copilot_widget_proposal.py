# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .widget_chart import WidgetChart


@dataclasses.dataclass(kw_only=True)
class CopilotWidgetProposal(BaseModel):
    """A widget proposal: everything but id/layout, which the client assigns when
    the user pins it."""

    chart: WidgetChart

    data_dock_id: UUID

    sql: str

    title: str
