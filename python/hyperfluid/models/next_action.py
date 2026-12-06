# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .next_action_keep_digging_variant import NextActionKeepDiggingVariant
from .next_action_widen_window_variant import NextActionWidenWindowVariant

NextAction: t.TypeAlias = t.Annotated[
    NextActionWidenWindowVariant | NextActionKeepDiggingVariant | UnknownVariant,
    Discriminator(
        "kind",
        {
            "widen_window": NextActionWidenWindowVariant,
            "keep_digging": NextActionKeepDiggingVariant,
        },
    ),
]
"""Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""
