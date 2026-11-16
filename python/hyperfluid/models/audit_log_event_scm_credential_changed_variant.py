# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scm_credential_changed_log import ScmCredentialChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventScmCredentialChangedVariant(BaseModel):
    """The git credential of a dev workstation was rotated, re-picked,
    refreshed or re-minted (ADR-0058 D10.10). Always recorded, workstation
    audit mode or not: a credential change is a tenant-level security
    event, unlike the workstation transcript events. Names secrets and
    logins, never a token."""

    data: ScmCredentialChangedLog

    type: t.Literal["scm_credential_changed"] = "scm_credential_changed"
