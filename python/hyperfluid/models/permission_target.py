# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .permission_target_permission_variant import (
    PermissionTargetPermissionVariant,
    PermissionTargetPermissionVariantParam,
)
from .permission_target_role_variant import (
    PermissionTargetRoleVariant,
    PermissionTargetRoleVariantParam,
)

PermissionTarget: t.TypeAlias = t.Annotated[
    PermissionTargetPermissionVariant | PermissionTargetRoleVariant | UnknownVariant,
    Discriminator(
        "type",
        {
            "permission": PermissionTargetPermissionVariant,
            "role": PermissionTargetRoleVariant,
        },
    ),
]
"""What a permission request asks for.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

PermissionTargetParam: t.TypeAlias = (
    PermissionTargetPermissionVariantParam | PermissionTargetRoleVariantParam
)
"""The JSON of a :data:`PermissionTarget` variant as a dict, its `type` naming it: methods take either."""
