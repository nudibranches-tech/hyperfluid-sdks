# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetServiceAccountAttributesRequest(BaseModel):
    """Replaces the account's whole attribute set."""

    attributes: list[str]
    """Attributes in `namespace::value` format.
    Example: `["region::occitanie", "department::sales"]`"""


class SetServiceAccountAttributesRequestParam(t.TypedDict):
    """The JSON of :class:`SetServiceAccountAttributesRequest` as a dict, keyed by its JSON names: methods take either."""

    attributes: list[str]
    """Attributes in `namespace::value` format.
    Example: `["region::occitanie", "department::sales"]`"""
