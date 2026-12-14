# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Example(BaseModel):
    """The `Example` object."""

    given: str

    id: str

    need: str
    """The need this example shows."""

    rules: list[str]
    """The rules it exercises."""

    then: str

    when: str


class ExampleParam(t.TypedDict):
    """The JSON of :class:`Example` as a dict, keyed by its JSON names: methods take either."""

    given: str

    id: str

    need: str
    """The need this example shows."""

    rules: list[str]
    """The rules it exercises."""

    then: str

    when: str
