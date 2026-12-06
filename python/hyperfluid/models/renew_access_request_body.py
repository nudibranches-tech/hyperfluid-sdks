# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RenewAccessRequestBody(BaseModel):
    """The `RenewAccessRequestBody` object."""

    duration_hours: int
    """Hours the access lasts from the moment the renewal is applied, 1 to 720."""

    justification: str
    """Why the access is still needed, 1 to 2000 characters. Shown to the
    approvers in the console; never copied into an email or the audit log."""


class RenewAccessRequestBodyParam(t.TypedDict):
    """The JSON of :class:`RenewAccessRequestBody` as a dict, keyed by its JSON names: methods take either."""

    duration_hours: int
    """Hours the access lasts from the moment the renewal is applied, 1 to 720."""

    justification: str
    """Why the access is still needed, 1 to 2000 characters. Shown to the
    approvers in the console; never copied into an email or the audit log."""
