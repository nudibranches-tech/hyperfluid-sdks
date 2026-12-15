# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PlannedStep(BaseModel):
    """One step of a written check, as the console will send it: a record an earlier step made is
    named in the path between braces."""

    expect_status: int

    method: str
    """`GET`, `POST` or `PATCH`."""

    path: str

    expect_fields: str | None = None
    """The fields the answer must hold, as JSON."""

    expect_rule: str | None = None
    """The Rule that must refuse the call."""

    request: str | None = None
    """The JSON body sent; absent on a `GET`."""
