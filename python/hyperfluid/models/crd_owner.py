# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .crd_owner_gitops_variant import CrdOwnerGitopsVariant
from .crd_owner_pipeline_variant import CrdOwnerPipelineVariant
from .crd_owner_ui_variant import CrdOwnerUiVariant
from .crd_owner_unknown_variant import CrdOwnerUnknownVariant

CrdOwner: t.TypeAlias = t.Annotated[
    CrdOwnerUiVariant
    | CrdOwnerPipelineVariant
    | CrdOwnerGitopsVariant
    | CrdOwnerUnknownVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "ui": CrdOwnerUiVariant,
            "pipeline": CrdOwnerPipelineVariant,
            "gitops": CrdOwnerGitopsVariant,
            "unknown": CrdOwnerUnknownVariant,
        },
    ),
]
"""Where the declaration of a table or a schema comes from, as far as the console can tell. It
explains what deleting it will do.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""
