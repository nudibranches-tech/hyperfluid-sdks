# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ChooseRequest(BaseModel):
    """The choice the person picks on a question of the Builder's."""

    choice: int
    """The choice, 0-based, as the question lists them."""


class ChooseRequestParam(t.TypedDict):
    """The JSON of :class:`ChooseRequest` as a dict, keyed by its JSON names: methods take either."""

    choice: int
    """The choice, 0-based, as the question lists them."""
