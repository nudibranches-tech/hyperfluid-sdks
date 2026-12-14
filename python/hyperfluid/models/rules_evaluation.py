# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .in_use_version import InUseVersion
    from .needed_approval import NeededApproval
    from .rule_ref import RuleRef
    from .version_facts import VersionFacts


@dataclasses.dataclass(kw_only=True)
class RulesEvaluation(BaseModel):
    """What a version needs before it is put in use, and the facts it was read from. `needed` empty:
    no approval needed."""

    facts: VersionFacts

    needed: list[NeededApproval]

    partial: bool
    """The organization's models could not be read: every model counts as outside, so the
    evaluation may ask more than it would."""

    rules: list[RuleRef]
    """The rules evaluated (the enabled ones), at their versions."""

    in_use: InUseVersion | None = None
