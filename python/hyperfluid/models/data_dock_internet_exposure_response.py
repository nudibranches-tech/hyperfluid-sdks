# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .internet_exposure_state import InternetExposureState


@dataclasses.dataclass(kw_only=True)
class DataDockInternetExposureResponse(BaseModel):
    """The `DataDockInternetExposureResponse` object."""

    desired_exposed: bool
    """What the operator resolves that to — the REQUESTED state. An unset toggle
    resolves to `true`, so every Data Dock created before the toggle existed
    stays public. Never render a security claim off this alone: it says what
    was asked for, not what exists."""

    state: InternetExposureState

    enforced_exposed: bool | None = None
    """`DataDockStatus.exposed_to_internet`: what the operator's last successful
    reconcile actually left in place. `null` on a dock that has not
    reconciled since the field was introduced."""

    expose_to_internet: bool | None = None
    """The spec value as written: `null` when the toggle was never set.
    Distinguishing "never set" from "set to true" is what lets the operator
    keep a resolved default out of the spec."""
