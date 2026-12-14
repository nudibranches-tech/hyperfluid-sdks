# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .component_origin import ComponentOrigin


@dataclasses.dataclass(kw_only=True)
class DesignComponent(BaseModel):
    """A component observed in the renders (`data-ygg-component`): a fact, never written by a person."""

    marker: str
    """As the marker says it (`data-table@1.0`, `product/activity-gauge`)."""

    name: str

    origin: ComponentOrigin

    version: str | None = None
