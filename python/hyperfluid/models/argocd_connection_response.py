# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .argocd_error_code import ArgocdErrorCode
    from .argocd_open_record import ArgocdOpenRecord
    from .argocd_project_warning import ArgocdProjectWarning
    from .argocd_version_warning import ArgocdVersionWarning


@dataclasses.dataclass(kw_only=True)
class ArgocdConnectionResponse(BaseModel):
    """The `ArgocdConnectionResponse` object."""

    open_records: list[ArgocdOpenRecord]

    project: str

    project_warnings: list[ArgocdProjectWarning]

    token_last4: str

    updated_at: datetime

    url: str

    argo_version: str | None = None

    ca_sha256: str | None = None
    """SHA-256 of the CA the connection trusts; the CA itself is never returned."""

    destination_server: str | None = None

    last_check_at: datetime | None = None

    last_check_error: ArgocdErrorCode | None = None

    project_checked_at: datetime | None = None

    token_expires_at: datetime | None = None

    version_warning: ArgocdVersionWarning | None = None
