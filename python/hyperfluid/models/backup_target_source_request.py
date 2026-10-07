# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .backup_target_source_request_external_variant import (
    BackupTargetSourceRequestExternalVariant,
)
from .backup_target_source_request_internal_variant import (
    BackupTargetSourceRequestInternalVariant,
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
