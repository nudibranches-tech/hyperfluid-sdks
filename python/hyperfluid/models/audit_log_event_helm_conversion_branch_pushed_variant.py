# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_branch_pushed_log import HelmConversionBranchPushedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventHelmConversionBranchPushedVariant(BaseModel):
    """A conversion branch reached the forge, whatever came of the pull request."""

    data: HelmConversionBranchPushedLog

    type: t.Literal["helm_conversion_branch_pushed"] = "helm_conversion_branch_pushed"
