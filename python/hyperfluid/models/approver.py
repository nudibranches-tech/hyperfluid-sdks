# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .approver_app_owner_variant import (
    ApproverAppOwnerVariant,
    ApproverAppOwnerVariantParam,
)
from .approver_catalog_admins_variant import (
    ApproverCatalogAdminsVariant,
    ApproverCatalogAdminsVariantParam,
)
from .approver_group_variant import ApproverGroupVariant, ApproverGroupVariantParam

Approver: t.TypeAlias = t.Annotated[
    ApproverGroupVariant
    | ApproverAppOwnerVariant
    | ApproverCatalogAdminsVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "group": ApproverGroupVariant,
            "app_owner": ApproverAppOwnerVariant,
            "catalog_admins": ApproverCatalogAdminsVariant,
        },
    ),
]
"""Who agrees when a rule fires.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

ApproverParam: t.TypeAlias = (
    ApproverGroupVariantParam
    | ApproverAppOwnerVariantParam
    | ApproverCatalogAdminsVariantParam
)
"""The JSON of a :data:`Approver` variant as a dict, its `type` naming it: methods take either."""
