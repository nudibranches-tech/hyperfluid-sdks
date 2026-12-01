# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeEditQueuedMessageRequest(BaseModel):
    """The `CodeEditQueuedMessageRequest` object."""

    content: str
    """The new text; it replaces the old one whole."""


class CodeEditQueuedMessageRequestParam(t.TypedDict):
    """The JSON of :class:`CodeEditQueuedMessageRequest` as a dict, keyed by its JSON names: methods take either."""

    content: str
    """The new text; it replaces the old one whole."""
