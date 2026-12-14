# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ApproveChangeRequest(BaseModel):
    """The `ApproveChangeRequest` object."""

    rule_id: UUID
    """The rule whose approval is given, at the version `can_approve` gives."""

    rule_version: int

    subject_hash: str
    """The subject the caller saw: an approval of anything else is 409 `approval_not_current`."""


class ApproveChangeRequestParam(t.TypedDict):
    """The JSON of :class:`ApproveChangeRequest` as a dict, keyed by its JSON names: methods take either."""

    rule_id: UUID
    """The rule whose approval is given, at the version `can_approve` gives."""

    rule_version: int

    subject_hash: str
    """The subject the caller saw: an approval of anything else is 409 `approval_not_current`."""
