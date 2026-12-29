# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .file_mount_source_input_inline_variant import (
    FileMountSourceInputInlineVariant,
    FileMountSourceInputInlineVariantParam,
)
from .file_mount_source_input_secret_manager_variant import (
    FileMountSourceInputSecretManagerVariant,
    FileMountSourceInputSecretManagerVariantParam,
)

FileMountSourceInput: t.TypeAlias = t.Annotated[
    FileMountSourceInputInlineVariant
    | FileMountSourceInputSecretManagerVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "Inline": FileMountSourceInputInlineVariant,
            "SecretManager": FileMountSourceInputSecretManagerVariant,
        },
    ),
]
"""Source for a file mount, as accepted by the public API. Discriminated by
`type`.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

FileMountSourceInputParam: t.TypeAlias = (
    FileMountSourceInputInlineVariantParam
    | FileMountSourceInputSecretManagerVariantParam
)
"""The JSON of a :data:`FileMountSourceInput` variant as a dict, its `type` naming it: methods take either."""
