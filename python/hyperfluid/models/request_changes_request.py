# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RequestChangesRequest(BaseModel):
    """Request changes on a Change in review instead of giving an approval a rule asks of it, at the
    subject the reviewer read (as `can_approve` gives it): the Change goes back to its author as a
    draft."""

    body: str
    """What has to change, 1 to 4000 characters once trimmed."""

    rule_id: UUID
    """The rule whose approval the reviewer would give."""

    subject_hash: str
    """The subject the reviewer read: a request about anything else is 409 `approval_not_current`."""


class RequestChangesRequestParam(t.TypedDict):
    """The JSON of :class:`RequestChangesRequest` as a dict, keyed by its JSON names: methods take either."""

    body: str
    """What has to change, 1 to 4000 characters once trimmed."""

    rule_id: UUID
    """The rule whose approval the reviewer would give."""

    subject_hash: str
    """The subject the reviewer read: a request about anything else is 409 `approval_not_current`."""
