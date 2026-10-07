# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .data_dock_kind_external_response_trino_internal_variant import (
    DataDockKindExternalResponseTrinoInternalVariant,
)

DataDockKindExternalResponse: t.TypeAlias = t.Annotated[
    DataDockKindExternalResponseTrinoInternalVariant | UnknownVariant,
    Discriminator(
        "type",
        {
            "TrinoInternal": DataDockKindExternalResponseTrinoInternalVariant,
        },
    ),
]
"""Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
