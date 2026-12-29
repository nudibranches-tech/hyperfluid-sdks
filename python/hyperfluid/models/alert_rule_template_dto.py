# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .comparator import Comparator
    from .resource_kind import ResourceKind


@dataclasses.dataclass(kw_only=True)
class AlertRuleTemplateDto(BaseModel):
    """The `AlertRuleTemplateDto` object."""

    comparator: Comparator

    default_for_seconds: int

    description: str

    id: str

    panel_id: str
    """The catalog panel the rule watches (`GET .../alerting/alertable-panels`)."""

    resource_kind: ResourceKind

    title: str

    default_critical: float | None = None

    default_warning: float | None = None
