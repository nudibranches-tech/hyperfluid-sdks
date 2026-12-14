# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .outcome import Outcome


@dataclasses.dataclass(kw_only=True)
class CheckStep(BaseModel):
    """One step of a check as it ran: the request the console sent and what the app answered."""

    method: str
    """`GET`, `POST` or `PATCH`."""

    outcome: Outcome

    path: str

    request: str | None = None
    """The JSON body sent, cut short; absent on a `GET`."""

    response: str | None = None
    """The body the app answered, cut short, or why there was no answer."""

    status: int | None = None
    """The HTTP status the app answered; absent when it did not answer."""
