# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AcknowledgeChangelogsRequest(BaseModel):
    """Ids of the entries the caller has just read (the dialog's content)."""

    entry_ids: list[UUID]
    """1 to 100 entry ids. Ids that are not published entries are ignored."""


class AcknowledgeChangelogsRequestParam(t.TypedDict):
    """The JSON of :class:`AcknowledgeChangelogsRequest` as a dict, keyed by its JSON names: methods take either."""

    entry_ids: list[UUID]
    """1 to 100 entry ids. Ids that are not published entries are ignored."""
