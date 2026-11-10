# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DecideSensitivity(BaseModel):
    """When a columns-mode scan raises the table's sensitivity.

    `PartialEq` only, like the `f64` it holds; the executor's step arguments
    write their `Eq` by hand, which holds because [`validate_decide_questions`]
    refuses a non-finite threshold."""

    level: str
    """`public`, `internal`, `confidential` or `restricted`."""

    question: str
    """Id of a `noul` question; a column passes when its `yes` probability
    reaches `min_probability`."""

    min_probability: float | None = None
    """Absent means 0.5."""


class _DecideSensitivityParamRequired(t.TypedDict):
    level: str
    """`public`, `internal`, `confidential` or `restricted`."""

    question: str
    """Id of a `noul` question; a column passes when its `yes` probability
    reaches `min_probability`."""


class DecideSensitivityParam(_DecideSensitivityParamRequired, total=False):
    """The JSON of :class:`DecideSensitivity` as a dict, keyed by its JSON names: methods take either."""

    min_probability: float | None
    """Absent means 0.5."""
