# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .observation_state import ObservationState
    from .running_app import RunningApp


@dataclasses.dataclass(kw_only=True)
class Observation(BaseModel):
    """What the live app says about the pinned release."""

    foreign: list[str]
    """What the app carries beyond the release (an init container, a secret
    mount, another env var or port)."""

    ready: bool
    """The app reports Ready with an updated replica ready."""

    state: ObservationState

    app: RunningApp | None = None

    observed_hash: str | None = None
