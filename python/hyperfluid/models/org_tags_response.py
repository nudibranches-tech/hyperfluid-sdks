# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .org_tag import OrgTag


@dataclasses.dataclass(kw_only=True)
class OrgTagsResponse(BaseModel):
    """The `OrgTagsResponse` object."""

    tags: list[OrgTag]
    """Most used first, then by tag."""

    truncated: bool
    """Whether more tags matched than `limit` returned."""
