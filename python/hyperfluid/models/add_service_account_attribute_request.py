# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AddServiceAccountAttributeRequest(BaseModel):
    """One attribute to add."""

    attribute: str
    """Attribute in `namespace::value` format, e.g. `region::occitanie`."""


class AddServiceAccountAttributeRequestParam(t.TypedDict):
    """The JSON of :class:`AddServiceAccountAttributeRequest` as a dict, keyed by its JSON names: methods take either."""

    attribute: str
    """Attribute in `namespace::value` format, e.g. `region::occitanie`."""
