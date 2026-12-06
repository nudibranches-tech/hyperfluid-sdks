# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .widen_window_request import WidenWindowRequest, WidenWindowRequestParam


@dataclasses.dataclass(kw_only=True)
class FollowUpLogInvestigationRequest(BaseModel):
    """A question after the result, or the resume of a paused run (no message)."""

    message: str | None = None
    """1 to 2000 characters. Empty on a paused run resumes it."""

    widen_window: WidenWindowRequest | WidenWindowRequestParam | None | Unset = UNSET


class FollowUpLogInvestigationRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`FollowUpLogInvestigationRequest` as a dict, keyed by its JSON names: methods take either."""

    message: str
    """1 to 2000 characters. Empty on a paused run resumes it."""

    widen_window: WidenWindowRequest | WidenWindowRequestParam | None
