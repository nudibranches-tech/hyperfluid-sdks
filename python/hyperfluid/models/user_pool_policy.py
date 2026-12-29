# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class UserPoolPolicy(BaseModel):
    """The `UserPoolPolicy` object."""

    enabled: bool
    """Whether user pools are available to the organization."""

    open_sign_up: bool

    organization_connections: bool

    social_connections: bool

    without_mfa: bool
