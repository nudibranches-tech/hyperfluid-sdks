# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ScreenState(BaseModel):
    """How a Screen looks in one situation, and how that situation is reached."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "as_": "as",
    }

    state: str
    """`default`, `empty`, `loading`, `error`, `read_only` or a snake_case name."""

    as_: str | None = None
    """The Role id it is seen as (`read_only`)."""

    fail: str | None = None
    """The API path that fails in this state."""

    given: str | None = None
    """The data it is shown with."""


class _ScreenStateParamRequired(t.TypedDict):
    state: str


_ScreenStateParamOptional = t.TypedDict(
    "_ScreenStateParamOptional",
    {
        "as": "str | None",
        "fail": "str | None",
        "given": "str | None",
    },
    total=False,
)


class ScreenStateParam(_ScreenStateParamRequired, _ScreenStateParamOptional):
    """The JSON of :class:`ScreenState` as a dict, keyed by its JSON names: methods take either."""
