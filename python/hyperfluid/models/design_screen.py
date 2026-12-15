# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .design_component import DesignComponent
    from .design_state import DesignState
    from .journey_step_ref import JourneyStepRef


@dataclasses.dataclass(kw_only=True)
class DesignScreen(BaseModel):
    """A Screen of the Spec with everything the Design tab says of it."""

    components: list[DesignComponent]

    failed: int
    """Renders that failed."""

    findings: int
    """Findings over every state and width."""

    id: str

    journeys: list[JourneyStepRef]

    key: str
    """The item key (`<product>/screen/s1`)."""

    purpose: str

    roles: list[str]
    """Role ids."""

    serves: list[str]
    """Need, Example, Access and Rule ids."""

    states: list[DesignState]

    title: str

    widths: list[int]

    feature: str | None = None
    """The feature it belongs to (the folder of `specs/`)."""

    look: str | None = None

    path: str | None = None
