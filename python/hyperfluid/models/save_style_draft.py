# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .style_values import StyleValues, StyleValuesParam


@dataclasses.dataclass(kw_only=True)
class SaveStyleDraft(BaseModel):
    """Replaces the draft's values, as the caller saw it at `revision` (0: no row yet)."""

    revision: int

    values: StyleValues | StyleValuesParam


class SaveStyleDraftParam(t.TypedDict):
    """The JSON of :class:`SaveStyleDraft` as a dict, keyed by its JSON names: methods take either."""

    revision: int

    values: StyleValues | StyleValuesParam
