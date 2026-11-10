# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AddUserAttributeRequest(BaseModel):
    """Request to add a single attribute to a user."""

    attribute: str
    """Attribute in `namespace::value` format.
    Example: `"region::occitanie"`"""


class AddUserAttributeRequestParam(t.TypedDict):
    """The JSON of :class:`AddUserAttributeRequest` as a dict, keyed by its JSON names: methods take either."""

    attribute: str
    """Attribute in `namespace::value` format.
    Example: `"region::occitanie"`"""
