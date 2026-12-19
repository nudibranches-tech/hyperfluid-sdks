# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .member_role_scope_environment_variant import MemberRoleScopeEnvironmentVariant
from .member_role_scope_organization_variant import MemberRoleScopeOrganizationVariant
from .member_role_scope_other_variant import MemberRoleScopeOtherVariant

MemberRoleScope: t.TypeAlias = t.Annotated[
    MemberRoleScopeOrganizationVariant
    | MemberRoleScopeEnvironmentVariant
    | MemberRoleScopeOtherVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "organization": MemberRoleScopeOrganizationVariant,
            "environment": MemberRoleScopeEnvironmentVariant,
            "other": MemberRoleScopeOtherVariant,
        },
    ),
]
"""Where a role binding of a member applies.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
