# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AcceptEgressItemRequest(BaseModel):
    """The `AcceptEgressItemRequest` object."""

    as_reference: bool | None | Unset = UNSET
    """Write a reference to the platform rule that covers the item, instead
    of the item's own rule (the item's rule when none covers it whole)."""

    comment: str | None | Unset = UNSET

    expires_at: str | None | Unset = UNSET
    """RFC 3339, in the future."""


class AcceptEgressItemRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`AcceptEgressItemRequest` as a dict, keyed by its JSON names: methods take either."""

    as_reference: bool | None
    """Write a reference to the platform rule that covers the item, instead
    of the item's own rule (the item's rule when none covers it whole)."""

    comment: str | None

    expires_at: str | None
    """RFC 3339, in the future."""
