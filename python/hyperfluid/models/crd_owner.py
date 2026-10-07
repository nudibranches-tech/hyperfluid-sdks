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
"""Who "owns" a CRD from the console's point of view — derived purely
from metadata markers, never from the CRD's spec. Useful to explain to
the user what will happen when they delete it.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""
