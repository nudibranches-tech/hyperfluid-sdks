# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .build_test_state import BuildTestState


@dataclasses.dataclass(kw_only=True)
class ItemTestState(BaseModel):
    """What the tests of a Build say about one Spec item."""

    key: str
    """`<node>/<kind>/<id>`."""

    state: BuildTestState | None = None

    test: str | None = None
    """The first test that says so."""
