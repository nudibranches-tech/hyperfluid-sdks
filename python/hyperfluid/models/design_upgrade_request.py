# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .upgrade_target import UpgradeTarget, UpgradeTargetLiteral


@dataclasses.dataclass(kw_only=True)
class DesignUpgradeRequest(BaseModel):
    """The `DesignUpgradeRequest` object."""

    target: UpgradeTarget | UpgradeTargetLiteral


class DesignUpgradeRequestParam(t.TypedDict):
    """The JSON of :class:`DesignUpgradeRequest` as a dict, keyed by its JSON names: methods take either."""

    target: UpgradeTarget | UpgradeTargetLiteral
