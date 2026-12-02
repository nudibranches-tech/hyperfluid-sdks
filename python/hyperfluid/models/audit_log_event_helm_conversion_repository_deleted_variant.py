# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_repository_deleted_log import (
        HelmConversionRepositoryDeletedLog,
    )


@dataclasses.dataclass(kw_only=True)
class AuditLogEventHelmConversionRepositoryDeletedVariant(BaseModel):
    """A Helm Conversion repository was deleted; its active runs were cancelled first."""

    data: HelmConversionRepositoryDeletedLog

    type: t.Literal["helm_conversion_repository_deleted"] = (
        "helm_conversion_repository_deleted"
    )
