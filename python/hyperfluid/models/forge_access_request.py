# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class ForgeAccessRequest(BaseModel):
    """What "Open in forge" opens."""

    change_id: UUID | None | Unset = UNSET
    """A Change of the product: its request to merge, or its branch while it has none. The
    repository when absent."""


class ForgeAccessRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`ForgeAccessRequest` as a dict, keyed by its JSON names: methods take either."""

    change_id: UUID | None
    """A Change of the product: its request to merge, or its branch while it has none. The
    repository when absent."""
