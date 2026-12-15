# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .resolved_approver_catalog_admins_variant import (
    ResolvedApproverCatalogAdminsVariant,
)
from .resolved_approver_nobody_variant import ResolvedApproverNobodyVariant
from .resolved_approver_team_variant import ResolvedApproverTeamVariant

ResolvedApprover: t.TypeAlias = t.Annotated[
    ResolvedApproverTeamVariant
    | ResolvedApproverCatalogAdminsVariant
    | ResolvedApproverNobodyVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "team": ResolvedApproverTeamVariant,
            "catalog_admins": ResolvedApproverCatalogAdminsVariant,
            "nobody": ResolvedApproverNobodyVariant,
        },
    ),
]
"""Who may give an approval, concretely.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
