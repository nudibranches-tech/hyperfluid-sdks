# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .opa_decision_log import OpaDecisionLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventDataDockOpaEvaluationVariant(BaseModel):
    """The `AuditLogEventDataDockOpaEvaluationVariant` object."""

    data: OpaDecisionLog

    type: t.Literal["data_dock_opa_evaluation"] = "data_dock_opa_evaluation"
