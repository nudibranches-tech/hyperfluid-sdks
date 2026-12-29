# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .condition_view import ConditionView


@dataclasses.dataclass(kw_only=True)
class HarborStorageBindingView(BaseModel):
    """The `HarborStorageBindingView` object."""

    harbor_slug: str

    name: str

    namespace: str

    owner_user_ensured: bool

    quota_gb: int

    ready: bool

    tenant: str

    tenant_ensured: bool

    zone_id: str
    """Storage zone this tenant lives in (`"default"` for the primary)."""

    conditions: list[ConditionView] | None = None
    """Conditions of the environment's storage, one per part of it (OrgStorageReady, TenantEnsured,
    OwnerUserEnsured, StsRoleReady, OwnerIamCapsRevoked)."""

    last_message: str | None = None

    last_transition_time: datetime | None = None

    owner_credentials_secret_ref: str | None = None

    rgw_user: str | None = None

    sts_role_arn: str | None = None
    """ARN of the environment's STS role, the one to pass to `AssumeRoleWithWebIdentity`. Absent
    until the role is ready."""
