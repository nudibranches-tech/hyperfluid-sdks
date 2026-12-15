# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetDraftRequest(BaseModel):
    """Makes the caller's draft another Change of theirs."""

    change_id: UUID


class SetDraftRequestParam(t.TypedDict):
    """The JSON of :class:`SetDraftRequest` as a dict, keyed by its JSON names: methods take either."""

    change_id: UUID
