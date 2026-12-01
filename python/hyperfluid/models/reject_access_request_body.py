# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RejectAccessRequestBody(BaseModel):
    """The `RejectAccessRequestBody` object."""

    reason: str
    """Why it is rejected, 1 to 2000 characters. Shown to the requester."""


class RejectAccessRequestBodyParam(t.TypedDict):
    """The JSON of :class:`RejectAccessRequestBody` as a dict, keyed by its JSON names: methods take either."""

    reason: str
    """Why it is rejected, 1 to 2000 characters. Shown to the requester."""
