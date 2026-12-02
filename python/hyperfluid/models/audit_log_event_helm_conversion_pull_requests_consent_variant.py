# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_pull_requests_consent_log import (
        HelmConversionPullRequestsConsentLog,
    )


@dataclasses.dataclass(kw_only=True)
class AuditLogEventHelmConversionPullRequestsConsentVariant(BaseModel):
    """A repository's consent to pull requests was given or withdrawn, by a holder of `organization:update`."""

    data: HelmConversionPullRequestsConsentLog

    type: t.Literal["helm_conversion_pull_requests_consent"] = (
        "helm_conversion_pull_requests_consent"
    )
