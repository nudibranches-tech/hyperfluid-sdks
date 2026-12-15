# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Transition(BaseModel):
    """The `Transition` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    from_: list[str]

    id: str

    label: str

    to: str


_TransitionParamRequired = t.TypedDict(
    "_TransitionParamRequired",
    {
        "from": "list[str]",
        "id": "str",
        "label": "str",
        "to": "str",
    },
)


class _TransitionParamOptional(t.TypedDict, total=False):
    pass


class TransitionParam(_TransitionParamRequired, _TransitionParamOptional):
    """The JSON of :class:`Transition` as a dict, keyed by its JSON names: methods take either."""
