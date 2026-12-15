# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .journey_step import JourneyStep, JourneyStepParam


@dataclasses.dataclass(kw_only=True)
class Journey(BaseModel):
    """The ordered steps a Role takes through Needs and Screens (`j<n>`, shown J-n)."""

    id: str

    role: str
    """The Role id that takes it."""

    title: str

    steps: list[JourneyStep] | None = None


class _JourneyParamRequired(t.TypedDict):
    id: str

    role: str
    """The Role id that takes it."""

    title: str


class JourneyParam(_JourneyParamRequired, total=False):
    """The JSON of :class:`Journey` as a dict, keyed by its JSON names: methods take either."""

    steps: t.Sequence[JourneyStep | JourneyStepParam]
