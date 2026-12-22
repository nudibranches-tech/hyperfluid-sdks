# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetLlmAsyncRetentionBody(BaseModel):
    """The organization's new retention."""

    hours: int
    """Whole hours, within the rule's bounds (1 to 720)."""


class SetLlmAsyncRetentionBodyParam(t.TypedDict):
    """The JSON of :class:`SetLlmAsyncRetentionBody` as a dict, keyed by its JSON names: methods take either."""

    hours: int
    """Whole hours, within the rule's bounds (1 to 720)."""
