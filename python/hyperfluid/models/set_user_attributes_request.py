# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetUserAttributesRequest(BaseModel):
    """Request to set all attributes for a user (replaces existing)."""

    attributes: list[str]
    """List of attributes in `namespace::value` format.
    Example: `["region::occitanie", "department::sales"]`"""


class SetUserAttributesRequestParam(t.TypedDict):
    """The JSON of :class:`SetUserAttributesRequest` as a dict, keyed by its JSON names: methods take either."""

    attributes: list[str]
    """List of attributes in `namespace::value` format.
    Example: `["region::occitanie", "department::sales"]`"""
