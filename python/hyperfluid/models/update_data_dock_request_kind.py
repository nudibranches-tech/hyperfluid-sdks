# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .update_data_dock_request_kind_trino_internal_variant import (
    UpdateDataDockRequestKindTrinoInternalVariant,
    UpdateDataDockRequestKindTrinoInternalVariantParam,
)

UpdateDataDockRequestKind: t.TypeAlias = t.Annotated[
    UpdateDataDockRequestKindTrinoInternalVariant | UnknownVariant,
    Discriminator(
        "type",
        {
            "TrinoInternal": UpdateDataDockRequestKindTrinoInternalVariant,
        },
    ),
]
"""Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

UpdateDataDockRequestKindParam: t.TypeAlias = (
    UpdateDataDockRequestKindTrinoInternalVariantParam
)
"""The JSON of a :data:`UpdateDataDockRequestKind` variant as a dict, its `type` naming it: methods take either."""
