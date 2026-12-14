# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_entry import AccessEntry
    from .example import Example
    from .need import Need
    from .purpose import Purpose
    from .screen import Screen
    from .ygg_rule import YggRule


@dataclasses.dataclass(kw_only=True)
class FunctionalSpec(BaseModel):
    """The `FunctionalSpec` object."""

    access: list[AccessEntry] | None = None

    examples: list[Example] | None = None

    needs: list[Need] | None = None

    purpose: Purpose | None = None

    rules: list[YggRule] | None = None

    screens: list[Screen] | None = None
