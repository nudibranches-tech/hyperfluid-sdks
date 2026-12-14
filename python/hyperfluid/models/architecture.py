# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .arch_deployment import ArchDeployment
    from .architecture_facts import ArchitectureFacts
    from .change_ref import ChangeRef
    from .invariant_result import InvariantResult


@dataclasses.dataclass(kw_only=True)
class Architecture(BaseModel):
    """What `GET …/products/{id}/architecture` answers."""

    deployments: list[ArchDeployment]

    facts: ArchitectureFacts

    guardrails: list[InvariantResult]
    """The Guardrails of the Plan of the Change that made this version, or of the Change asked."""

    before: ArchitectureFacts | None = None

    change: ChangeRef | None = None

    guardrails_from: ChangeRef | None = None

    version: int | None = None
    """The Spec version read; absent for a Change."""
