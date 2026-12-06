# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LogInvestigationFeedbackRequest(BaseModel):
    """The `LogInvestigationFeedbackRequest` object."""

    useful: bool


class LogInvestigationFeedbackRequestParam(t.TypedDict):
    """The JSON of :class:`LogInvestigationFeedbackRequest` as a dict, keyed by its JSON names: methods take either."""

    useful: bool
