# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BrandingSpec(BaseModel):
    """The `BrandingSpec` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "accent_color": "accentColor",
    }

    accent_color: str | None = None
    """`#rrggbb`. Absent = platform default."""


class BrandingSpecParam(t.TypedDict, total=False):
    """The JSON of :class:`BrandingSpec` as a dict, keyed by its JSON names: methods take either."""

    accentColor: str | None
    """`#rrggbb`. Absent = platform default."""
