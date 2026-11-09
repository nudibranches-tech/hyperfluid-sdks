# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LiftAgentVerdictBody(BaseModel):
    """The `LiftAgentVerdictBody` object."""

    reason: str
    """Why the restriction is no longer needed; kept on the verdict."""


class LiftAgentVerdictBodyParam(t.TypedDict):
    """The JSON of :class:`LiftAgentVerdictBody` as a dict, keyed by its JSON names: methods take either."""

    reason: str
    """Why the restriction is no longer needed; kept on the verdict."""
