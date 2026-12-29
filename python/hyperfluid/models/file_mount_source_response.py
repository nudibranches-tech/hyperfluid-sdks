# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .file_mount_source_response_inline_variant import (
    FileMountSourceResponseInlineVariant,
)
from .file_mount_source_response_secret_manager_variant import (
    FileMountSourceResponseSecretManagerVariant,
)

FileMountSourceResponse: t.TypeAlias = t.Annotated[
    FileMountSourceResponseInlineVariant
    | FileMountSourceResponseSecretManagerVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "Inline": FileMountSourceResponseInlineVariant,
            "SecretManager": FileMountSourceResponseSecretManagerVariant,
        },
    ),
]
"""Source for a file mount entry in the GET response.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
