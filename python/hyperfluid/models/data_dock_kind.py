# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .data_dock_kind_trino_internal_variant import DataDockKindTrinoInternalVariant

DataDockKind: t.TypeAlias = t.Annotated[
    DataDockKindTrinoInternalVariant | UnknownVariant,
    Discriminator(
        "type",
        {
            "TrinoInternal": DataDockKindTrinoInternalVariant,
        },
    ),
]
"""Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
