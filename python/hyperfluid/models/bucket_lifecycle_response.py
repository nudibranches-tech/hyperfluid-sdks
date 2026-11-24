# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_option_unavailable import BucketOptionUnavailable
    from .lifecycle_rule_input import LifecycleRuleInput


@dataclasses.dataclass(kw_only=True)
class BucketLifecycleResponse(BaseModel):
    """A bucket's lifecycle rules, the platform's own abort rule hidden."""

    available: bool
    """Whether the rules can be changed on this bucket."""

    pending: bool
    """The backend does not hold `rules` yet: they are being applied, or
    the storage refused them."""

    platform_abort_incomplete_multipart_days: int
    """Hyperfluid aborts unfinished uploads after this many days on every
    bucket; a user rule cannot ask for longer."""

    rules: list[LifecycleRuleInput]
    """The rules asked for, when Hyperfluid manages the bucket's lifecycle:
    held by the backend, still being applied, or refused (`pending` says
    whether the backend holds them; the bucket's `config_applied` tells a
    refusal). On a bucket whose rules were set outside Hyperfluid, the
    rules the backend holds."""

    transition_classes: list[str]
    """The storage classes a transition may name on the bucket's zone.
    Empty: the zone offers no transition."""

    transition_minimum_object_size: str
    """The minimum object size a transition applies to, fixed by the
    platform."""

    unavailable_reason: BucketOptionUnavailable | None = None
