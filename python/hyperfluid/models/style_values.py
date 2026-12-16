# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .style_font import StyleFont, StyleFontLiteral


@dataclasses.dataclass(kw_only=True)
class StyleValues(BaseModel):
    """What a designer sets. Every field is optional: absent means the Yggdrasil UI default."""

    colors: dict[str, str] | None = None

    density_pct: int | None = None
    """75 to 150, in steps of 5."""

    font: StyleFont | None = None

    radius_px: int | None = None
    """0 to 24 px."""


class StyleValuesParam(t.TypedDict, total=False):
    """The JSON of :class:`StyleValues` as a dict, keyed by its JSON names: methods take either."""

    colors: dict[str, str]

    density_pct: int | None
    """75 to 150, in steps of 5."""

    font: StyleFont | StyleFontLiteral | None

    radius_px: int | None
    """0 to 24 px."""
