# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AcknowledgeDirectAccessChangeBody(BaseModel):
    """Why a change of access stands."""

    note: str
    """What the member checked and why the change is right; 2000 characters at
    most. Untrusted text for whoever reads it back."""


class AcknowledgeDirectAccessChangeBodyParam(t.TypedDict):
    """The JSON of :class:`AcknowledgeDirectAccessChangeBody` as a dict, keyed by its JSON names: methods take either."""

    note: str
    """What the member checked and why the change is right; 2000 characters at
    most. Untrusted text for whoever reads it back."""
