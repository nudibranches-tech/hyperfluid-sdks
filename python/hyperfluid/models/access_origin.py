# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .access_origin_direct_variant import AccessOriginDirectVariant
from .access_origin_invitation_variant import AccessOriginInvitationVariant
from .access_origin_request_variant import AccessOriginRequestVariant
from .access_origin_system_variant import AccessOriginSystemVariant
from .access_origin_unknown_variant import AccessOriginUnknownVariant

AccessOrigin: t.TypeAlias = t.Annotated[
    AccessOriginRequestVariant
    | AccessOriginDirectVariant
    | AccessOriginInvitationVariant
    | AccessOriginSystemVariant
    | AccessOriginUnknownVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "request": AccessOriginRequestVariant,
            "direct": AccessOriginDirectVariant,
            "invitation": AccessOriginInvitationVariant,
            "system": AccessOriginSystemVariant,
            "unknown": AccessOriginUnknownVariant,
        },
    ),
]
"""Who wrote the access, and how.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""
