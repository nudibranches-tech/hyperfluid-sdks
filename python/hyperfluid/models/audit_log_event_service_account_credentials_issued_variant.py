# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .service_account_credentials_issued_log import (
        ServiceAccountCredentialsIssuedLog,
    )


@dataclasses.dataclass(kw_only=True)
class AuditLogEventServiceAccountCredentialsIssuedVariant(BaseModel):
    """A service account's credentials left the console: downloaded, or a new
    secret was requested (ADR-0062 S1b). Joins a tunnel opened as that
    account to the principals who took its secret."""

    data: ServiceAccountCredentialsIssuedLog

    type: t.Literal["service_account_credentials_issued"] = (
        "service_account_credentials_issued"
    )
