# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .git_ref_branch_variant import GitRefBranchVariant
from .git_ref_tag_variant import GitRefTagVariant

GitRef: t.TypeAlias = t.Annotated[
    GitRefBranchVariant | GitRefTagVariant | UnknownVariant,
    Discriminator(
        "type",
        {
            "Branch": GitRefBranchVariant,
            "Tag": GitRefTagVariant,
        },
    ),
]
"""Which revision of the repository the file is read at.

Serialized with a `type` discriminator (`{type: Branch, name}` /
`{type: Tag, pattern}`). Its CRD schema is written by hand: the one schemars
derives for a multi-variant tagged enum is a `oneOf` that kube cannot make
structural.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
