# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class ApproveCodeAccessAskRequest(BaseModel):
    """The `ApproveCodeAccessAskRequest` object."""

    note: str | None | Unset = UNSET

    scopes: list[str] | None | Unset = UNSET
    """Narrower scopes than the one asked for, one grant each; absent keeps
    the scope asked for."""


class ApproveCodeAccessAskRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`ApproveCodeAccessAskRequest` as a dict, keyed by its JSON names: methods take either."""

    note: str | None

    scopes: list[str] | None
    """Narrower scopes than the one asked for, one grant each; absent keeps
    the scope asked for."""
