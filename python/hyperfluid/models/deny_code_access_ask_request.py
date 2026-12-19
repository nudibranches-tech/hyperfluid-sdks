# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class DenyCodeAccessAskRequest(BaseModel):
    """The `DenyCodeAccessAskRequest` object."""

    note: str | None | Unset = UNSET
    """Told to the agent."""


class DenyCodeAccessAskRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`DenyCodeAccessAskRequest` as a dict, keyed by its JSON names: methods take either."""

    note: str | None
    """Told to the agent."""
