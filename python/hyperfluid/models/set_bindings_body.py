# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetBindingsBody(BaseModel):
    """The `SetBindingsBody` object."""

    channel_ids: list[UUID]
    """Channels that receive this signal. Empty = every enabled channel. An
    alert rule that names its own channels ignores these."""


class SetBindingsBodyParam(t.TypedDict):
    """The JSON of :class:`SetBindingsBody` as a dict, keyed by its JSON names: methods take either."""

    channel_ids: list[UUID]
    """Channels that receive this signal. Empty = every enabled channel. An
    alert rule that names its own channels ignores these."""
