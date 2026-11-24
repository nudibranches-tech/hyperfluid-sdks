# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .lifecycle_rule_input import LifecycleRuleInput, LifecycleRuleInputParam


@dataclasses.dataclass(kw_only=True)
class SetBucketLifecycleRequest(BaseModel):
    """The `SetBucketLifecycleRequest` object."""

    rules: t.Sequence[LifecycleRuleInput | LifecycleRuleInputParam]
    """The whole new set of rules (S3 semantics: it replaces the old one)."""


class SetBucketLifecycleRequestParam(t.TypedDict):
    """The JSON of :class:`SetBucketLifecycleRequest` as a dict, keyed by its JSON names: methods take either."""

    rules: t.Sequence[LifecycleRuleInput | LifecycleRuleInputParam]
    """The whole new set of rules (S3 semantics: it replaces the old one)."""
