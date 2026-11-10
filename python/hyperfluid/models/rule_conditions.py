# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .finding_filter import FindingFilter, FindingFilterParam
    from .network_condition import NetworkCondition, NetworkConditionLiteral


@dataclasses.dataclass(kw_only=True)
class RuleConditions(BaseModel):
    """The `RuleConditions` object."""

    findings: FindingFilter | None = None

    min_matches: int | None = None
    """At least this many findings must count (default 1)."""

    network: NetworkCondition | None = None


class RuleConditionsParam(t.TypedDict, total=False):
    """The JSON of :class:`RuleConditions` as a dict, keyed by its JSON names: methods take either."""

    findings: FindingFilter | FindingFilterParam

    min_matches: int
    """At least this many findings must count (default 1)."""

    network: NetworkCondition | NetworkConditionLiteral | None
