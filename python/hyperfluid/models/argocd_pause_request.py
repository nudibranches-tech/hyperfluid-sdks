# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdPauseRequest(BaseModel):
    """The `ArgocdPauseRequest` object."""

    reason: str
    """Why auto-sync is being paused, 1 to 200 characters; shown to everyone
    who looks at the application."""


class ArgocdPauseRequestParam(t.TypedDict):
    """The JSON of :class:`ArgocdPauseRequest` as a dict, keyed by its JSON names: methods take either."""

    reason: str
    """Why auto-sync is being paused, 1 to 200 characters; shown to everyone
    who looks at the application."""
