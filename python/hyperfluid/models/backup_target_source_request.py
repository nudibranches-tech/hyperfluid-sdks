# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .backup_target_source_request_external_variant import (
    BackupTargetSourceRequestExternalVariant,
    BackupTargetSourceRequestExternalVariantParam,
)
from .backup_target_source_request_internal_variant import (
    BackupTargetSourceRequestInternalVariant,
    BackupTargetSourceRequestInternalVariantParam,
)

BackupTargetSourceRequest: t.TypeAlias = t.Annotated[
    BackupTargetSourceRequestInternalVariant
    | BackupTargetSourceRequestExternalVariant
    | UnknownVariant,
    Discriminator(
        "mode",
        {
            "internal": BackupTargetSourceRequestInternalVariant,
            "external": BackupTargetSourceRequestExternalVariant,
        },
    ),
]
"""Where the backup target writes to.

Told apart by `mode`; a variant this SDK version does not know is an `UnknownVariant`."""

BackupTargetSourceRequestParam: t.TypeAlias = (
    BackupTargetSourceRequestInternalVariantParam
    | BackupTargetSourceRequestExternalVariantParam
)
"""The JSON of a :data:`BackupTargetSourceRequest` variant as a dict, its `mode` naming it: methods take either."""
