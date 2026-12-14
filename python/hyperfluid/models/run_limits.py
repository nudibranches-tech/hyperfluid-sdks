# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunLimits(BaseModel):
    """How long a Builder run may go on, in minutes. A field left absent takes its default when the
    run is judged, never at save: what the platform owns must be able to change."""

    ceiling_minutes: int | None = None
    """A run fails after this long whatever it does: the hard stop of a run that never ends."""

    idle_minutes: int | None = None
    """A run that did nothing for this long fails: no message, tool call or token in its session
    or in any subagent session it started."""


class RunLimitsParam(t.TypedDict, total=False):
    """The JSON of :class:`RunLimits` as a dict, keyed by its JSON names: methods take either."""

    ceiling_minutes: int | None
    """A run fails after this long whatever it does: the hard stop of a run that never ends."""

    idle_minutes: int | None
    """A run that did nothing for this long fails: no message, tool call or token in its session
    or in any subagent session it started."""
