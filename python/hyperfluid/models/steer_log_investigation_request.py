# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SteerLogInvestigationRequest(BaseModel):
    """A message to the agent while it works."""

    message: str
    """1 to 1000 characters; at most 10 per turn."""


class SteerLogInvestigationRequestParam(t.TypedDict):
    """The JSON of :class:`SteerLogInvestigationRequest` as a dict, keyed by its JSON names: methods take either."""

    message: str
    """1 to 1000 characters; at most 10 per turn."""
