# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .decision_runner import DecisionRunner, DecisionRunnerLiteral
    from .decision_surface import DecisionSurface, DecisionSurfaceLiteral


@dataclasses.dataclass(kw_only=True)
class DecisionServingConfig(BaseModel):
    """Decision-specific serving options. Every field is an explicit override:
    absent means "the platform resolves it at reconcile"."""

    runner: DecisionRunner | None = None

    surfaces: list[DecisionSurface] | None = None
    """Pins the surfaces this serving exposes (e.g. `[chat-logprobs]` for a
    guard model); absent means derived from the runtime and runner."""


class DecisionServingConfigParam(t.TypedDict, total=False):
    """The JSON of :class:`DecisionServingConfig` as a dict, keyed by its JSON names: methods take either."""

    runner: DecisionRunner | DecisionRunnerLiteral | None

    surfaces: t.Sequence[DecisionSurface | DecisionSurfaceLiteral] | None
    """Pins the surfaces this serving exposes (e.g. `[chat-logprobs]` for a
    guard model); absent means derived from the runtime and runner."""
