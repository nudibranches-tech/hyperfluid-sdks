# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_kind import ResourceKind
    from .unit import Unit


@dataclasses.dataclass(kw_only=True)
class AlertablePanelDto(BaseModel):
    """One catalog panel offered as "alert on this panel" — everything the UI
    needs without also shipping the PromQL template it renders from."""

    panel_id: str

    resource_kind: ResourceKind

    title: str

    unit: Unit
