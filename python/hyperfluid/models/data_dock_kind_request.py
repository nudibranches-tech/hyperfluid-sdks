# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .data_dock_kind_request_trino_internal_variant import (
    DataDockKindRequestTrinoInternalVariant,
)

DataDockKindRequest: t.TypeAlias = t.Annotated[
    DataDockKindRequestTrinoInternalVariant | UnknownVariant,
    Discriminator(
        "type",
        {
            "TrinoInternal": DataDockKindRequestTrinoInternalVariant,
        },
    ),
]
"""Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
