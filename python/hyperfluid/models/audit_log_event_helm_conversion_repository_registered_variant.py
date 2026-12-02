# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .helm_conversion_repository_registered_log import (
        HelmConversionRepositoryRegisteredLog,
    )


@dataclasses.dataclass(kw_only=True)
class AuditLogEventHelmConversionRepositoryRegisteredVariant(BaseModel):
    """A repository was registered for Helm Conversion (ADR-0072), with the registrant's attestation. Ids, the default ref and the token-scope verdict only."""

    data: HelmConversionRepositoryRegisteredLog

    type: t.Literal["helm_conversion_repository_registered"] = (
        "helm_conversion_repository_registered"
    )
