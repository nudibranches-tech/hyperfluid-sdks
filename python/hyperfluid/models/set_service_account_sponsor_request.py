# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetServiceAccountSponsorRequest(BaseModel):
    """The `SetServiceAccountSponsorRequest` object."""

    user_id: UUID
    """`users.id` of the new sponsor."""


class SetServiceAccountSponsorRequestParam(t.TypedDict):
    """The JSON of :class:`SetServiceAccountSponsorRequest` as a dict, keyed by its JSON names: methods take either."""

    user_id: UUID
    """`users.id` of the new sponsor."""
