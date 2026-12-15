# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class JourneyStep(BaseModel):
    """The `JourneyStep` object."""

    text: str

    action: str | None = None
    """`create`, `update` or a transition of the Screen's entity."""

    example: str | None = None
    """The Example that proves the step."""

    need: str | None = None

    screen: str | None = None


class _JourneyStepParamRequired(t.TypedDict):
    text: str


class JourneyStepParam(_JourneyStepParamRequired, total=False):
    """The JSON of :class:`JourneyStep` as a dict, keyed by its JSON names: methods take either."""

    action: str | None
    """`create`, `update` or a transition of the Screen's entity."""

    example: str | None
    """The Example that proves the step."""

    need: str | None

    screen: str | None
