# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_pull_request_opened_log import (
        HelmConversionPullRequestOpenedLog,
    )


@dataclasses.dataclass(kw_only=True)
class AuditLogEventHelmConversionPullRequestOpenedVariant(BaseModel):
    """A pull request was opened on the registered host."""

    data: HelmConversionPullRequestOpenedLog

    type: t.Literal["helm_conversion_pull_request_opened"] = (
        "helm_conversion_pull_request_opened"
    )
