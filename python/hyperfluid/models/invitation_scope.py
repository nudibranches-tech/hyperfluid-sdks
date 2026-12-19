# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .invitation_scope_environments_variant import (
    InvitationScopeEnvironmentsVariant,
    InvitationScopeEnvironmentsVariantParam,
)
from .invitation_scope_organization_variant import (
    InvitationScopeOrganizationVariant,
    InvitationScopeOrganizationVariantParam,
)

InvitationScope: t.TypeAlias = t.Annotated[
    InvitationScopeOrganizationVariant
    | InvitationScopeEnvironmentsVariant
    | UnknownVariant,
    Discriminator(
        "type",
        {
            "organization": InvitationScopeOrganizationVariant,
            "environments": InvitationScopeEnvironmentsVariant,
        },
    ),
]
"""Where a role applies. The client names environments by id only: the server reads the
slug it binds to from the environment itself.

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""

InvitationScopeParam: t.TypeAlias = (
    InvitationScopeOrganizationVariantParam | InvitationScopeEnvironmentsVariantParam
)
"""The JSON of a :data:`InvitationScope` variant as a dict, its `type` naming it: methods take either."""
